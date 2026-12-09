/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】千千音源适配
 * 【原始类名】com.liuli.music.data.source.QianqianSource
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
import com.liuli.music.data.o
import com.liuli.music.data.path
import com.liuli.music.data.s
import java.util.TreeMap
import kotlin.Pair
import kotlinx.serialization.json.JsonElement

/**
 * 千千音乐（91q / 太合）音源（原 `QianqianSource`，实现 [MusicSource]）。
 *
 * 由 `QianqianSource$search$1` / `$resolveUrl$1` / `$lyric$1` / `$playlist$1` 状态机内联还原：
 * 搜索走 `music.91q.com/v1/search`，歌单走 `v1/tracklist/info`，播放走 `v1/song/tracklink`
 * （按 rate=3000/320/128/64 候选降级，含 trail_audio_info 试听兜底），歌词走 `v1/song/info`。
 * 所有请求经 [signedQuery] 加 appid/timestamp/sign（md5(原始 k=v 拼接 + SECRET)）并对 value 做 enc 编码。
 *
 * 混淆库类型 `b4.m/b4.e` 为 kotlinx.serialization.json 重打包形态，按原 FQN 保留；
 * `o3.j` 为混淆两参配对（疑似 kotlin.Pair），字段 `f13145n/f13146o` 为原字节码访问名；
 * `m4.d.q` 已消解为 `Int.coerceIn`（依据 `_smali/m4/d.smali:L4981-5026`），此处沿用 `coerceIn(1, 20)`；`e4.l.x()/q()` 集合构建已还原为 mutableListOf（见 resolveUrl）。
 */
class QianqianSource(private val http: Http) : MusicSource {

    companion object {
        /** 原 `@Deprecated public static final String APP_ID`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val APP_ID: String = "16073360"

        /** 原 `@Deprecated public static final String REFERER`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val REFERER: String = "https://music.91q.com/player"

        /** 原 `@Deprecated public static final String SECRET`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val SECRET: String = "0b50b02fd0d73a9c4c8c3a781c30845f"
    }

    private val headers: Map<String, String> = mapOf("Referer" to REFERER)
    override val source: Source = Source.QIANQIAN

    override fun owns(url: String): Boolean =
        url.contains("music.91q.com") || url.contains("music.taihe.com")

    override fun extractPlaylistId(url: String, html: String): String? =
        Text.firstRegex(url, "songlist/(\\d+)", "[?&]id=(\\d+)")

    /**
     * 拼接歌手名（原私有 `joinArtists`）：优先取 artist 数组中 artistType==38 的名称，
     * 为空时回退全部 artist 名称，最终以 `/` 连接。
     */
    private fun joinArtists(item: JsonElement): String {
        val artists = a(item, "artist") ?: return ""
        val primary = mutableListOf<String>()
        for (artist in artists) {
            val type = i(artist, "artistType") ?: 0
            if (type == 38) {
                s(artist, "name")?.trim()?.takeIf { it.isNotEmpty() }?.let { primary.add(it) }
            }
        }
        val names = if (primary.isNotEmpty()) {
            primary
        } else {
            artists.mapNotNull { artist ->
                s(artist, "name")?.trim()?.takeIf { it.isNotEmpty() }
            }
        }
        return names.joinToString("/")
    }

    /**
     * 生成签名查询串（原私有 `signedQuery`）。
     * 先按 TreeMap 排序并入 appid/timestamp，用「未编码 k=v 以 & 拼接 + SECRET」做 md5 得 sign；
     * 再把含 sign 的全部条目按 `k=enc(v)` 编码后以 `&` 拼接返回。
     */
    private fun signedQuery(params: Map<String, String>): String {
        val tree = TreeMap(params)
        tree["appid"] = APP_ID
        tree["timestamp"] = (System.currentTimeMillis() / 1000L).toString()
        val rawForSign = tree.entries.joinToString("&") { "${it.key}=${it.value}" }
        tree["sign"] = Text.md5(rawForSign + SECRET)
        return tree.entries.joinToString("&") { "${it.key}=${Text.enc(it.value)}" }
    }

    override suspend fun cover(song: Song): String? = song.coverUrl

    override suspend fun lyric(song: Song): LyricText? {
        val tsid = song.extra["tsid"]?.takeIf { it.isNotEmpty() } ?: song.id
        val query = signedQuery(mapOf("TSID" to tsid))
        val json = http.getJson("https://music.91q.com/v1/song/info?$query", headers)
        val dataArray = a(json, "data")
        val first = dataArray?.let { p3.AbstractC1306n.n0(it) as? JsonElement }
        val lyricUrl = first?.let { s(it, "lyric") }
        // lyric 字段为 http 链接时再抓正文，否则直接作为 LRC 文本。
        val lrc = if (lyricUrl != null && lyricUrl.startsWith("http")) {
            http.get(lyricUrl, headers)
        } else {
            lyricUrl
        }
        return lrc?.takeIf { it.isNotBlank() }?.let { LyricText(it, null) }
    }

    override suspend fun playlist(id: String): ImportedPlaylist {
        val query = signedQuery(
            mapOf("id" to id, "pageNo" to "1", "pageSize" to "200"),
        )
        val json = http.getJson("https://music.91q.com/v1/tracklist/info?$query", headers)
        val data = o(json, "data") ?: throw IllegalStateException("未找到千千歌单")
        var name = s(data, "title") ?: "千千歌单"
        name = Text.clean(name)
        var playlistCover = s(data, "pic")
        if (playlistCover == null || !playlistCover.startsWith("http")) playlistCover = null
        val trackList = a(data, "trackList") ?: emptyList()
        val songs = trackList.mapNotNull { item ->
            val tsid = s(item, "TSID") ?: s(item, "assetId") ?: return@mapNotNull null
            val title = Text.clean(s(item, "title") ?: "")
            val artist = joinArtists(item)
            val album = Text.clean(s(item, "albumTitle") ?: "")
            val durationMs = (l(item, "duration") ?: 0L) * 1000L
            var itemCover = s(item, "pic")
            if (itemCover == null || !itemCover.startsWith("http")) itemCover = null
            Song(
                source = Source.QIANQIAN,
                id = tsid,
                title = title,
                artist = artist,
                album = album,
                durationMs = durationMs,
                coverUrl = itemCover ?: playlistCover,
                extra = mapOf("tsid" to tsid),
                origin = OriginTag.guess(title),
                vip = false,
            )
        }
        return ImportedPlaylist(name, playlistCover, songs, Source.QIANQIAN)
    }

    /**
     * 解析千千音乐播放地址（原 `resolveUrl`）。
     * 依据：_smali/com/liuli/music/data/source/QianqianSource.smali:L1321-L1896；
     * 候选集合 L1462（e4.l.x()→q3.b 可变列表）、L1526（e4.l.q 只读冻结）、L1532（listIterator(0)），
     * 候选元素为 o3.j(rate, Quality)，追加顺序 3000/LOSSLESS、320/EXHIGH、128/STANDARD、64/STANDARD
     * （L1462-L1520）。q3.C1362b 为 jadx 占位名（字节码 q3.b，libs/q3/C1362b.java）；本轮已将 e4.l.x()/q() 替换为
     * mutableListOf + 直接 listIterator 遍历（q 为原地冻结、不复制，见 _smali/e4/l.smali:L14188-L14208）。
     */
    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        val tsid = song.extra["tsid"]?.takeIf { it.isNotEmpty() } ?: song.id
        // 候选集合：原 e4.l.x()=new q3.b(10)（_smali/e4/l.smali:L14378-L14388），add(o3.j(rate,quality))（Kotlin 用 Pair）；
        // e4.l.q() 为原地只读冻结（_smali/e4/l.smali:L14188-L14208：i() 检查 + p=true，非空返回同一实例、空返回共享空表，
        // 不排序、不去重、不复制）。构建后仅 listIterator(0) 顺序遍历、不再修改，故直接用 mutableListOf 遍历即等价
        // （依据：QianqianSource.smali:L1462 x、L1526 q、L1532 listIterator）。
        val candidates = mutableListOf<Pair<String, Quality>>()
        if (quality.rank >= Quality.LOSSLESS.rank) {
            candidates.add(Pair("3000", Quality.LOSSLESS))
        }
        if (quality.rank >= Quality.EXHIGH.rank) {
            candidates.add(Pair("320", Quality.EXHIGH))
        }
        candidates.add(Pair("128", Quality.STANDARD))
        candidates.add(Pair("64", Quality.STANDARD))

        val iterator = candidates.listIterator(0)
        var resolved: ResolvedUrl? = null
        while (iterator.hasNext()) {
            val cand = iterator.next() as Pair
            val rate = cand.first as String
            val candQuality = cand.second as Quality
            val query = signedQuery(mapOf("TSID" to tsid, "rate" to rate))
            val json = http.getJson("https://music.91q.com/v1/song/tracklink?$query", headers)
            val data = o(json, "data") ?: continue
            val path = s(data, "path")?.trim()
            if (!path.isNullOrEmpty()) {
                var ext = s(data, "format")?.lowercase()?.takeIf { it.isNotEmpty() }
                    ?: Text.extOf(path)
                if (ext.isEmpty()) ext = "mp3"
                val finalQuality = if (ext == "flac") Quality.LOSSLESS else candQuality
                return ResolvedUrl(path, ext, finalQuality, Source.QIANQIAN, false, emptyMap())
            }
            // 主地址缺失时，首个候选的 trail_audio_info 作为试听兜底（trial=true）。
            if (resolved == null) {
                val trail = o(data, "trail_audio_info")
                val trailPath = trail?.let { s(it, "path") }?.trim()
                if (!trailPath.isNullOrEmpty()) {
                    var ext = Text.extOf(trailPath)
                    if (ext.isEmpty()) ext = "mp3"
                    resolved = ResolvedUrl(trailPath, ext, Quality.STANDARD, Source.QIANQIAN, true, emptyMap())
                }
            }
        }
        return resolved
    }

    /**
     * 搜索千千音乐（原 `search`）。
     * 依据：_smali/com/liuli/music/data/source/QianqianSource.smali:L1898-L2342；
     * pageSize 截断见 L2009（pageSize.coerceIn(1, 0x14=20)，即 coerceIn(1,20)）；
     * libs/m4/d.java:q(int,int,int) 方法体为 `v<min?min : v>max?max : v`。
     */
    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        val clampedPageSize = pageSize.coerceIn(1, 20)
        val query = signedQuery(
            mapOf(
                "word" to keyword,
                "type" to "1",
                "pageNo" to page.toString(),
                "pageSize" to clampedPageSize.toString(),
            ),
        )
        val json = http.getJson("https://music.91q.com/v1/search?$query", headers)
        val data = path(json, "data")
        val typeTrack = data?.let { a(it, "typeTrack") } ?: emptyList()
        val songs = typeTrack.mapNotNull { item ->
            val tsid = s(item, "TSID") ?: s(item, "assetId") ?: return@mapNotNull null
            val title = Text.clean(s(item, "title") ?: "")
            val isVip = (i(item, "isVip") ?: 0) != 0
            val artist = joinArtists(item)
            val album = Text.clean(s(item, "albumTitle") ?: "")
            val durationMs = (l(item, "duration") ?: 0L) * 1000L
            var cover = s(item, "pic")
            if (cover == null || !cover.startsWith("http")) cover = null
            Song(
                source = Source.QIANQIAN,
                id = tsid,
                title = title,
                artist = artist,
                album = album,
                durationMs = durationMs,
                coverUrl = cover,
                extra = mapOf("tsid" to tsid),
                origin = OriginTag.guess(title),
                vip = isVip,
            )
        }
        val total = data?.let { i(it, "total") } ?: songs.size
        // 原字节码 hasMore 阈值用未截断的 pageSize 再 clamp 到 10：songs.size >= min(pageSize,10)。
        val hasMore = songs.size >= minOf(pageSize, 10)
        return SearchPage(songs, total, page, hasMore)
    }
}
