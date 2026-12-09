/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】5sing 原创音源适配
 * 【原始类名】com.liuli.music.data.source.FivesingSource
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
import com.liuli.music.data.s
import java.util.concurrent.ConcurrentHashMap
import kotlin.Pair
import kotlinx.serialization.json.JsonElement

/**
 * 5sing 音源（原 `FivesingSource`，实现 [MusicSource]）。
 *
 * 由 `FivesingSource$search$1` / `$resolveUrl$1` / `$lyric$1` / `$playlist$1` /
 * `$cover$1` / `$fetchMeta$1` 状态机内联还原：
 * 搜索走 `search.5sing.kugou.com/home/json`，歌单先取 `mobileapi.5sing.kugou.com/song/getsonglist`
 * 再抓 `5sing.kugou.com/{authorId}/dj/{pid}.html` 解析 `<li class="p_rel">` 曲目块，
 * 播放地址走 `mobileapi.5sing.kugou.com/song/getSongUrl`（sq/hq/lq 及 _backup 降级），
 * 元数据/歌词走 `song/newget`（user.I 封面、dynamicWords/SW 歌词）。
 *
 * 混淆库类型 `b4.m/b4.x` 为 kotlinx.serialization.json 重打包形态，按原 FQN 保留；
 * `o3.j` 为混淆两参配对（疑似 kotlin.Pair），字段 `f13145n/f13146o` 为原字节码访问名；
 * `K3.o.G0` 为混淆字符串工具（疑似 substringAfter 带默认值），按原 FQN 保留。
 */
class FivesingSource(private val http: Http) : MusicSource {

    /** 原 `public static final class Meta`：封面 + 歌词缓存项。 */
    private data class Meta(val cover: String?, val lyric: String?)

    private val metaCache = ConcurrentHashMap<String, Meta>()
    override val source: Source = Source.FIVESING

    override fun owns(url: String): Boolean = url.contains("5sing.kugou.com")

    override fun extractPlaylistId(url: String, html: String): String? =
        Text.firstRegex(url, "/dj/(\\d+)\\.html", "[?&]id=(\\d+)")

    /**
     * 从歌曲 id/extra 解析 5sing 曲目配对（原私有 `songParts`）。
     * songid 优先取 extra["songid"]，否则取 id 中 `|` 前半段；songtype 优先 extra["songtype"]，
     * 否则取 `|` 后半段（缺省 `yc`）。返回 `o3.j(songid, songtype)`，songid 缺失时返回 null。
     */
    private fun songParts(song: Song): Pair<String, String>? {
        var songId = song.extra["songid"]?.takeIf { it.isNotEmpty() }
        if (songId == null) {
            songId = song.id.substringBefore('|')?.takeIf { it.isNotEmpty() }
        }
        if (songId == null) return null
        var songType = song.extra["songtype"]?.takeIf { it.isNotEmpty() }
        if (songType == null) {
            // 原字节码 K3.o.G0(id, '|', "yc")，疑似 substringAfter(id, '|', "yc")。
            songType = song.id.substringAfter('|', "yc")?.takeIf { it.isNotEmpty() } ?: "yc"
        }
        return Pair(songId, songType)
    }

    /**
     * 拉取并缓存歌曲元数据（原 `fetchMeta`，私有 suspend）。
     * 走 `song/newget?songid=&songtype=`；封面取 data.user.I（http 开头），
     * 歌词取 data.dynamicWords，缺省回退 data.SW。
     */
    private suspend fun fetchMeta(song: Song): Meta? {
        metaCache[song.id]?.let { return it }
        val parts = songParts(song) ?: return null
        val songId = parts.first as String
        val songType = parts.second as String
        val json = try {
            http.getJson(
                "http://mobileapi.5sing.kugou.com/song/newget?songid=$songId&songtype=$songType",
            )
        } catch (t: Throwable) {
            null
        }
        if (json == null || o3.m.a(json) != null) return null
        val data = o(json, "data") ?: return null
        var cover: String? = null
        val user = o(data, "user")
        val userCover = user?.let { s(it, "I") }
        if (userCover != null && userCover.startsWith("http")) cover = userCover
        var lyric = s(data, "dynamicWords")
        if (lyric == null) lyric = s(data, "SW")
        val meta = Meta(cover, lyric)
        metaCache[song.id] = meta
        return meta
    }

    override suspend fun cover(song: Song): String? {
        if (song.coverUrl != null) return song.coverUrl
        return fetchMeta(song)?.cover
    }

    override suspend fun lyric(song: Song): LyricText? {
        val meta = fetchMeta(song) ?: return null
        val lyric = meta.lyric?.takeIf { it.isNotEmpty() } ?: return null
        return LyricText(lyric, null)
    }

    override suspend fun playlist(url: String): ImportedPlaylist {
        val pid = url
        // 第一阶段：歌单元信息（标题 T、封面 P、作者 user.ID）。
        val listJson = http.getJson(
            "http://mobileapi.5sing.kugou.com/song/getsonglist?id=$pid&songfields=ID,user",
        )
        val data = o(listJson, "data")
            ?: throw IllegalStateException("未找到 5sing 歌单")
        var name = s(data, "T") ?: "5sing 歌单"
        name = Text.clean(name)
        var cover = s(data, "P")
        if (cover == null || !cover.startsWith("http")) cover = null
        val user = o(data, "user")
        var authorId = user?.let { s(it, "ID") }
        if (authorId == null) {
            authorId = user?.let { l(it, "ID")?.toString() }
        }
        if (authorId == null) throw IllegalStateException("歌单作者信息缺失")

        // 第二阶段：抓作者歌单 HTML，按 <li class="p_rel"> 分块解析曲目。
        val html = http.get("http://5sing.kugou.com/$authorId/dj/$pid.html") ?: ""
        val blockRegex = Regex("<li class=\"p_rel\">([\\s\\S]*?)</li>")
        val songRegex = Regex("href=\"https?://5sing\\.kugou\\.com/(yc|fc|bz)/(\\d+)\\.html\"[^>]*>([^<]+)</a>")
        // 原字面量为 s_soner（疑似 jadx/原代码拼写），原样保留，勿改。
        val artistRegex = Regex("class=\"s_soner[^\"]*\"[^>]*>([^<]+)</a>")
        val seen = HashSet<String>()
        val songs = mutableListOf<Song>()
        for (blockMatch in blockRegex.findAll(html)) {
            val block = blockMatch.groupValues[1]
            val songMatch = songRegex.find(block) ?: continue
            val songType = songMatch.groupValues[1]
            val songId = songMatch.groupValues[2]
            val title = Text.clean(songMatch.groupValues[3])
            if (!seen.add("$songId|$songType")) continue
            val artist = artistRegex.find(block)?.groupValues?.get(1)?.let { Text.clean(it) } ?: ""
            val origin = when (songType) {
                "yc" -> OriginTag.ORIGINAL
                "fc" -> OriginTag.COVER
                else -> OriginTag.UNKNOWN
            }
            songs.add(
                Song(
                    source = Source.FIVESING,
                    id = "$songId|$songType",
                    title = title,
                    artist = artist,
                    album = "",
                    durationMs = 0L,
                    coverUrl = null,
                    extra = mapOf("songid" to songId, "songtype" to songType),
                    origin = origin,
                    vip = false,
                ),
            )
        }
        return ImportedPlaylist(name, cover, songs, Source.FIVESING)
    }

    /**
     * 解析 5sing 播放地址（原 `resolveUrl`）：按请求音质 rank 与 sq/hq/lq 可用性分级选取。
     * 依据：_smali/com/liuli/music/data/source/FivesingSource.smali:L1369-L1876；
     * 选择链 L1603-L1779（rank>=LOSSLESS 且 sq 非空→EXHIGH；rank>=HIGH 且 hq 非空→EXHIGH；
     * 无条件 hq→HIGH；sq→EXHIGH；lq→STANDARD），ext 为 flac/wav 时升级 LOSSLESS 见 L1826-L1856。
     */
    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        val parts = songParts(song) ?: return null
        val songId = parts.first as String
        val songType = parts.second as String
        val json = http.getJson(
            "http://mobileapi.5sing.kugou.com/song/getSongUrl?songid=$songId&songtype=$songType",
        )
        val code = i(json, "code")
        val data = o(json, "data")
        if (code != 1000 || data == null) return null
        var sq = s(data, "squrl") ?: s(data, "squrl_backup")
        var hq = s(data, "hqurl") ?: s(data, "hqurl_backup")
        var lq = s(data, "lqurl") ?: s(data, "lqurl_backup")

        fun build(url: String?, fallbackQuality: Quality): ResolvedUrl? {
            val u = url?.trim()?.takeIf { it.isNotEmpty() } ?: return null
            var ext = Text.extOf(u)
            if (ext.isEmpty()) ext = "mp3"
            val q = if (ext.equals("flac", ignoreCase = true) || ext.equals("wav", ignoreCase = true)) {
                Quality.LOSSLESS
            } else {
                fallbackQuality
            }
            return ResolvedUrl(u, ext, q, Source.FIVESING)
        }

        // 分级优先级（smali L1603-L1779）：① rank>=LOSSLESS 且 sq 非空→EXHIGH；
        // ② rank>=HIGH 且 hq 非空→EXHIGH；③ hq 非空→HIGH；④ sq 非空→EXHIGH；⑤ lq 非空→STANDARD。
        if (quality.rank >= Quality.LOSSLESS.rank && !sq.isNullOrBlank()) {
            return build(sq, Quality.EXHIGH)
        }
        if (quality.rank >= Quality.HIGH.rank && !hq.isNullOrBlank()) {
            return build(hq, Quality.EXHIGH)
        }
        return build(hq, Quality.HIGH) ?: build(sq, Quality.EXHIGH) ?: build(lq, Quality.STANDARD)
    }

    /**
     * 搜索 5sing 音乐（原 `search`）。
     * 依据：_smali/com/liuli/music/data/source/FivesingSource.smali:L1878-L2421；
     * 专辑名三元分支见 L2297-L2324（yc→原创/fc→翻唱/其余→音乐）。
     */
    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        val enc = Text.enc(keyword)
        val url =
            "http://search.5sing.kugou.com/home/json?keyword=$enc&sort=1&page=$page&filter=0&type=0"
        val json = http.getJson(url)
        val rawList = a(json, "list") ?: emptyList()
        // 原字节码 AbstractC1306n.B0(list, pageSize) 为分页切片（疑似 drop/take），按原 FQN 保留。
        val pageItems: List<JsonElement> = rawList.take(pageSize)
        val songs = pageItems.mapNotNull { item ->
            var songId = s(item, "songId")
            if (songId == null) {
                songId = l(item, "songId")?.toString()
            }
            val songType = s(item, "typeEname") ?: "yc"
            val title = Text.clean(s(item, "songName") ?: "")
            if (title.isEmpty()) return@mapNotNull null
            val artist = Text.clean(s(item, "singer") ?: "")
            val songSize = l(item, "songSize") ?: 0L
            val durationMs = if (songSize > 0) ((songSize * 8) / 320000) * 1000 else 0L
            val typeLower = songType.lowercase()
            val origin = when (typeLower) {
                "bz" -> OriginTag.INSTRUMENTAL
                "yc" -> OriginTag.ORIGINAL
                "fc" -> OriginTag.COVER
                else -> OriginTag.guess(title)
            }
            // 专辑名三元（smali L2297-L2324）：typeEname=="yc"→"5sing原创"，=="fc"→"5sing翻唱"，其余→"5sing音乐"。
            // 上一轮按 jadx bad-code 字面写成 != "yc" 起头（分支反转），已按 smali 修正。
            val album = if (typeLower == "yc") "5sing原创" else if (typeLower == "fc") "5sing翻唱" else "5sing音乐"
            Song(
                source = Source.FIVESING,
                id = "${songId ?: ""}|$songType",
                title = title,
                artist = artist,
                album = album,
                durationMs = durationMs,
                coverUrl = null,
                extra = mapOf("songid" to (songId ?: ""), "songtype" to songType),
                origin = origin,
                vip = false,
            )
        }
        val pageInfo = o(json, "pageInfo")
        val total = pageInfo?.let { i(it, "totalCount") } ?: songs.size
        // 原字节码 hasMore 取原始 list.size < 10（切片前），此处保留 rawList.size。
        val hasMore = rawList.size < 10
        return SearchPage(songs, total, page, hasMore)
    }
}
