/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】酷我音源适配
 * 【原始类名】com.liuli.music.data.source.KuwoSource
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import com.liuli.music.data.Http
import com.liuli.music.data.ImportedPlaylist
import com.liuli.music.data.LyricText
import com.liuli.music.data.OriginTag
import com.liuli.music.data.Quality
import com.liuli.music.data.ResolvedUrl
import com.liuli.music.data.SearchPage
import com.liuli.music.data.Song
import com.liuli.music.data.Source
import com.liuli.music.data.a
import com.liuli.music.data.i
import com.liuli.music.data.l
import com.liuli.music.data.parseJson
import com.liuli.music.data.path
import com.liuli.music.data.s
import java.util.concurrent.ConcurrentHashMap
import kotlin.Triple
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement

/**
 * 酷我音源（原 `KuwoSource`，实现 [MusicSource]）。
 *
 * 由 `KuwoSource$search$1` / `$resolveUrl$1` / `$lyric$1` / `$playlist$1` /
 * `$cover$1` / `$songInfoAndLrc$1` 状态机内联还原：
 * 搜索走 `search.kuwo.cn/r.s`，歌单走 `nplserver.kuwo.cn/pl.svc`，
 * 播放地址走 `antiserver.kuwo.cn/anti.s?type=convert_url3`（按音质候选 br 降级），
 * 歌词走 `openapi/v1/www/lyric/getlyric` 并回退 `newh5/singles/songinfoandlrc`。
 *
 * 混淆库类型 `b4.m/b4.e` 为 kotlinx.serialization.json 重打包形态，按原 FQN 保留；
 * `o3.p` 为混淆三参配对（br/format/quality），`o3.j` 为混淆两参配对（疑似 kotlin.Pair），
 * 字段 `f13154n/f13155o/f13156p` 为原字节码访问名；`e4.l.x()/q()` 集合构建已还原为 mutableListOf（见 resolveUrl）。
 */
class KuwoSource(private val http: Http) : MusicSource {

    companion object {
        /** 原 `private static final String UA`。 */
        private const val UA =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"
    }

    private val coverCache = ConcurrentHashMap<String, String>()
    override val source: Source = Source.KUWO

    override fun owns(url: String): Boolean = url.contains("kuwo.cn")

    override fun extractPlaylistId(url: String, html: String): String? =
        Text.firstRegex(url, "playlist/([0-9]+)", "pid=([0-9]+)")
            ?: Text.firstRegex(html, "playlist/([0-9]+)", "pid=([0-9]+)")

    /** 封面地址归一化（原 `albumCover`）：去掉 `^\d+/` 前缀并补 300 尺寸 CDN 前缀。 */
    private fun albumCover(str: String?): String? {
        if (str == null) return null
        val trimmed = str.replaceFirst(Regex("^\\d+/"), "")
        return "https://img4.kuwo.cn/star/albumcover/300/$trimmed"
    }

    /** 解析搜索/歌单列表中的单曲（原 `parseSearchItem` / `parseListItem`，二者逻辑一致）。 */
    private fun parseSongItem(item: JsonElement): Song? {
        val id = s(item, "rid") ?: s(item, "musicrid") ?: return null
        val title = Text.clean(s(item, "name") ?: "")
        if (title.isEmpty()) return null
        val artist = Text.clean(s(item, "artist") ?: "")
        val album = Text.clean(s(item, "album") ?: "")
        var durationMs = l(item, "duration") ?: 0L
        if (durationMs <= 100000L) durationMs *= 1000L
        val cover = albumCover(s(item, "pic") ?: s(item, "albumpic"))
        val vip = s(item, "pay")?.startsWith("16515324") == true ||
            s(item, "tpay") == "1"
        return Song(
            source = Source.KUWO,
            id = id,
            title = title,
            artist = artist,
            album = album,
            durationMs = durationMs,
            coverUrl = cover,
            extra = emptyMap(),
            origin = OriginTag.guess(title),
            vip = vip,
        )
    }

    /**
     * 取歌曲信息与歌词（原 `songInfoAndLrc`，私有 suspend）。
     * 走 `newh5/singles/songinfoandlrc?musicId=...&httpsStatus=1`，失败返回 null。
     */
    private suspend fun songInfoAndLrc(musicId: String): JsonElement? = try {
        http.getJson(
            "http://m.kuwo.cn/newh5/singles/songinfoandlrc?musicId=$musicId&httpsStatus=1",
            mapOf("User-Agent" to UA),
        )
    } catch (t: Throwable) {
        null
    }

    override suspend fun cover(song: Song): String? {
        if (song.coverUrl != null) return song.coverUrl
        coverCache[song.id]?.let { return it }
        val info = songInfoAndLrc(song.id)
        val pic = info?.let { path(it, "data", "songinfo") }?.let { s(it, "pic") } ?: return null
        coverCache[song.id] = pic
        return pic
    }

    override suspend fun lyric(song: Song): LyricText? {
        // 优先 openapi 歌词接口；失败或无 lrclist 时回退 songInfoAndLrc。
        var lrclist: JsonArray? = try {
            val json = http.getJson(
                "https://www.kuwo.cn/openapi/v1/www/lyric/getlyric?musicId=${song.id}",
                mapOf("Referer" to "https://www.kuwo.cn/"),
            )
            path(json, "data")?.let { a(it, "lrclist") }
        } catch (t: Throwable) {
            null
        }
        if (lrclist == null || lrclist.isEmpty()) {
            val info = songInfoAndLrc(song.id)
            lrclist = info?.let { path(it, "data") }?.let { a(it, "lrclist") } ?: return null
        }
        val sb = StringBuilder()
        for (item in lrclist) {
            val sec = K3.u.X(s(item, "time")) ?: continue
            val ms = (sec * 1000.0).toLong()
            sb.append(String.format("[%02d:%02d.%02d]", ms / 60000, (ms / 1000) % 60, (ms % 1000) / 10))
            sb.append(Text.clean(s(item, "lineLyric") ?: ""))
            sb.append('\n')
        }
        if (sb.isEmpty()) return null
        return LyricText(sb.toString(), null)
    }

    override suspend fun playlist(url: String): ImportedPlaylist {
        val pid = url
        var name = "酷我歌单"
        var pic: String? = null
        val songs = mutableListOf<Song>()
        // 原状态机最多翻 10 页，每页 rn=100；pn 从 0 开始。
        for (page in 0 until 10) {
            val pageUrl =
                "http://nplserver.kuwo.cn/pl.svc?op=getlistinfo&pid=$pid&pn=$page&rn=100" +
                    "&encode=utf8&keyset=pl2012&identity=kuwo&pcmp4=1&vipver=MUSIC_9.0.5.0_W1&newver=1"
            val json = http.getJson(pageUrl, mapOf("User-Agent" to UA))
            s(json, "title")?.takeIf { it.isNotEmpty() }?.let { name = Text.clean(it) }
            s(json, "pic")?.takeIf { it.isNotEmpty() }?.let { pic = it }
            val musiclist = a(json, "musiclist") ?: emptyList()
            val parsed = musiclist.mapNotNull { parseSongItem(it) }
            songs.addAll(parsed)
            val total = i(json, "total") ?: 0
            if (parsed.isEmpty() || songs.size >= total) break
        }
        if (songs.isEmpty()) throw IllegalStateException("酷我歌单为空或无法访问")
        return ImportedPlaylist(name, pic, songs, Source.KUWO)
    }

    /**
     * 解析酷我播放地址（原 `resolveUrl`）：先按候选音质请求 convert_url3，全部失败后用 convert_url 兜底。
     * 依据：_smali/com/liuli/music/data/source/KuwoSource.smali:L1690-L2348；
     * convert_url 兜底见 L2211-L2348（trim→startsWith("http") 校验→extOf 缺省 mp3→
     * ResolvedUrl(raw, ext, STANDARD, KUWO, trial=false, extra=null)）。
     */
    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        // 候选音质列表：原 e4.l.x()=new q3.b(10)（_smali/e4/l.smali:L14378-L14388），元素为 o3.p(br,format,quality)（Kotlin 用 Triple）。
        // e4.l.q(candidates) 为原地只读冻结（_smali/e4/l.smali:L14188-L14208：q3.b.i() 可变检查 + 置 p=true，
        // 非空返回同一实例、空返回共享空表 q3.b.q；不排序、不去重、不复制）。候选构建后仅经 listIterator(0) 顺序遍历、不再修改，
        // 故直接用 mutableListOf 构建并 listIterator(0) 遍历，与原冻结后只读遍历等价（依据：KuwoSource.smali:L1816 x、L1895 q）。
        val candidates = mutableListOf<Triple<String, String, Quality>>()
        if (quality.rank >= Quality.LOSSLESS.rank) {
            candidates.add(Triple("2000kflac", "flac", Quality.LOSSLESS))
        }
        if (quality.rank >= Quality.EXHIGH.rank) {
            candidates.add(Triple("320kmp3", "mp3", Quality.EXHIGH))
        }
        if (quality.rank >= Quality.HIGH.rank) {
            candidates.add(Triple("192kmp3", "mp3", Quality.HIGH))
        }
        candidates.add(Triple("128kmp3", "mp3", Quality.STANDARD))

        val iterator = candidates.listIterator(0)
        while (iterator.hasNext()) {
            val cand = iterator.next() as Triple
            val br = cand.first as String
            val ext = cand.second as String
            val candQuality = cand.third as Quality
            val playUrl =
                "http://antiserver.kuwo.cn/anti.s?type=convert_url3&rid=${song.id}" +
                    "&format=$ext&response=url&br=$br"
            val raw = try {
                http.get(playUrl)?.trim()
            } catch (t: Throwable) {
                null
            } ?: continue
            val url = when {
                raw.startsWith("{") -> s(parseJson(raw), "url")
                raw.startsWith("http") -> raw
                else -> null
            }
            if (!url.isNullOrBlank()) {
                val fileExt = Text.extOf(url).ifEmpty { ext }
                return ResolvedUrl(url, fileExt, candQuality, Source.KUWO)
            }
        }

        // 全部候选失败后的兜底接口（convert_url，rid=MUSIC_<id>，format=mp3）。
        val fallbackUrl =
            "http://antiserver.kuwo.cn/anti.s?type=convert_url&rid=MUSIC_${song.id}&format=mp3&response=url"
        val fallbackRaw = try {
            http.get(fallbackUrl)?.trim()
        } catch (t: Throwable) {
            null
        }
        // convert_url 兜底：响应为纯 URL 文本，trim 后必须以 http 开头；ext 取 extOf，缺省 "mp3"，音质 STANDARD。
        // 依据：KuwoSource.smali:L2297（K3.v.g0(false, raw, "http")=startsWith）、L2305（Text.extOf）、
        // L2341（ResolvedUrl 构造，trial=false、extra=null、mask=0x30）。
        if (fallbackRaw == null || !fallbackRaw.startsWith("http")) return null
        val fallbackExt = Text.extOf(fallbackRaw).ifEmpty { "mp3" }
        return ResolvedUrl(fallbackRaw, fallbackExt, Quality.STANDARD, Source.KUWO)
    }

    /**
     * 搜索酷我音乐（原 `search`）。
     * 依据：_smali/com/liuli/music/data/source/KuwoSource.smali:L2351-L2634；
     * total 解析 L2594（K3.v.i0=TOTAL→toIntOrNull，空则 songs.size）；
     * hasMore 比较链 L2614-L2632（pageSize*page>=total 或 songs 为空均置 false，故为 `<` 且非空）。
     */
    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        val enc = Text.enc(keyword)
        val url =
            "http://search.kuwo.cn/r.s?client=kt&all=$enc&pn=${page - 1}&rn=$pageSize" +
                "&uid=794762570&ver=kwplayer_ar_9.2.2.1&vipver=1&show_copyright_off=1&newver=1" +
                "&ft=music&cluster=0&strategy=2012&encoding=utf8&rformat=json&vermerge=1&mobi=1&issubtitle=1"
        val raw = http.get(url)
        var json = parseJson(raw)
        // 原实现：若首包命中异常标记 o3.m.a(...) != null，则把响应体单引号替换为双引号后重新解析。
        if (o3.m.a(json) != null) {
            json = parseJson(K3.v.d0(raw ?: "", '\'', '"'))
        }
        val abslist = a(json, "abslist") ?: emptyList()
        val songs = abslist.mapNotNull { parseSongItem(it) }
        // K3.v.i0 = h0(10, str)，即字符串转 Int（toIntOrNull）；TOTAL 缺失/非法时兜底 songs.size。
        // 依据：KuwoSource.smali:L2594；libs/K3/v.java:i0→h0(10, ...)。
        val total = s(json, "TOTAL")?.let { K3.v.i0(it) } ?: songs.size
        // hasMore：smali L2614-L2632 中 pageSize*page>=total 跳转置 false，songs 为空亦置 false，
        // 故正确表达式为 pageSize*page < total && songs.isNotEmpty()（上一轮误写为 >=，已按 smali 修正）。
        val hasMore = pageSize * page < total && songs.isNotEmpty()
        return SearchPage(songs, total, page, hasMore)
    }
}
