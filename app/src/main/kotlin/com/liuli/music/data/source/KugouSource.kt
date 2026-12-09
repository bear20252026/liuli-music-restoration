/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】酷狗音源适配
 * 【判断依据】界面文案 "酷狗歌单" "这个酷狗分享链接暂时解析不了，可以在酷狗里复制“歌单链接”再试"
 * 【原始类名】com.liuli.music.data.source.KugouSource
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
import com.liuli.music.data.parseJson
import com.liuli.music.data.path
import com.liuli.music.data.s
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlin.Pair
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive

/**
 * 酷狗音乐音源（原 `KugouSource`，实现 [MusicSource]）。
 *
 * 由 `KugouSource$search$1` / `$collectionPlaylist$1` / `$songInfo$1` / `$trackerUrl$1` /
 * `$lyric$1` / `$playlist$1` / `$resolveUrl$1` / `$cover$1` 状态机内联还原：
 * - 搜索 `mobilecdn.kugou.com/api/v3/search/song`；
 * - 歌单分两类：`collection_/gcid_` 或无数字链接走 HTML 抓取（[collectionPlaylist] + [scanSongs]），
 *   数字 specialid 走 `special/info` + `special/song` 分页；
 * - 歌词 `krcs.kugou.com/search` + `lyrics.kugou.com/download`（base64）；
 * - 播放地址优先 `getSongInfo.php?cmd=playInfo` 的直链，否则按 hashsq/hash320 候选经
 *   `trackercdn.kugou.com/i/v2` 换取。
 *
 * 混淆库类型 `b4.m/b4.e/b4.x/b4.C`（kotlinx.serialization.json 重打包）、`o3.j`（混淆两参配对，
 * 字段 `n/o` 为原字节码访问名）按原 FQN 保留；`K3.o`（substringBefore/After/trim）、`K3.v.g0`（startsWith）、
 * `e4.l.q`（只读冻结，非排序去重）已按 smali/libs 证据还原为标准库等价写法。
 */
class KugouSource(private val http: Http) : MusicSource {

    override val source: Source = Source.KUGOU

    private val coverCache = ConcurrentHashMap<String, String>()

    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        val encodedKeyword = Text.enc(keyword)
        val url =
            "http://mobilecdn.kugou.com/api/v3/search/song?format=json&keyword=$encodedKeyword" +
                "&page=$page&pagesize=$pageSize&showtype=1"
        val resp = http.getJson(url)
        val data = o(resp, "data")
        val info = data?.let { a(it, "info") } ?: emptyList()
        val songs = info.mapNotNull { parseSong(it) }
        val total = data?.let { i(it, "total") } ?: songs.size
        val hasMore = pageSize * page < total && songs.isNotEmpty()
        return SearchPage(songs, total, page, hasMore)
    }

    /**
     * 收藏/分享歌单 HTML 抓取（原 public final suspend `collectionPlaylist`）。
     * 依次尝试 m.kugou.com 与 www.kugou.com 两个 songlist 页面，扫描内嵌歌曲 JSON。
     */
    suspend fun collectionPlaylist(url: String): ImportedPlaylist {
        val candidates = listOf(
            "https://m.kugou.com/songlist/$url/",
            "https://www.kugou.com/songlist/$url/",
        )
        for (candidate in candidates) {
            val page = try {
                // resolvePage 返回 Pair<最终URL, HTML>，歌单抓取只用 second（HTML）。
                http.resolvePage(candidate).second
            } catch (e: Throwable) {
                // 原状态机将异常包装为 o3.l 后继续尝试下一个候选
                null
            }
            if (page.isNullOrEmpty()) continue
            val found = scanSongs(page)
            if (found.isEmpty()) continue

            val titleRaw = Text.firstRegex(page, "<title>(.*?)</title>")
            val name = if (titleRaw != null) {
                val cleaned = Text.clean(titleRaw)
                // 依据：_smali/com/liuli/music/data/source/KugouSource.smali collectionPlaylist L332（K3.o.K0）；
                // libs/K3/o.java K0=L136-L146（substringBefore：取首个 "_" 前段，无分隔符返回原串）；
                // Java 反编译 KugouSource.java L155-L157。
                cleaned.substringBefore("_")
            } else {
                "酷狗歌单"
            }
            return ImportedPlaylist(name, null, found, Source.KUGOU)
        }
        throw IllegalStateException("这个酷狗分享链接暂时解析不了，可以在酷狗里复制“歌单链接”再试")
    }

    /** 解析搜索/歌单条目为 [Song]（原私有 `parseSong`）。 */
    private fun parseSong(item: JsonElement): Song? {
        val hash = s(item, "hash") ?: s(item, "FileHash") ?: return null
        val hashUpper = hash.uppercase(Locale.ROOT)

        var title = Text.clean(
            s(item, "songname") ?: s(item, "SongName"),
        )
        var singer = Text.clean(
            s(item, "singername") ?: s(item, "SingerName"),
        )
        var filename = Text.clean(
            s(item, "filename") ?: s(item, "FileName"),
        )

        // 文件名形如 "歌手 - 歌名" 时的兜底拆分（原字节码 K3.o.K0/H0/N0 分支）。
        // 依据：_smali/com/liuli/music/data/source/KugouSource.smali parseSong L494-L535
        // （filename 含 " - " 时：singer 为空→K0 取前段经 N0 trim 赋给 singer；title 为空→H0 取后段经 N0 trim 赋给 title）；
        // libs/K3/o.java K0=L136（substringBefore）、H0=L99（substringAfter）、N0=L174（trim）。
        if (filename.contains(" - ")) {
            if (singer.isNullOrEmpty()) {
                singer = filename.substringBefore(" - ").trim()
            }
            if (title.isNullOrEmpty()) {
                title = filename.substringAfter(" - ").trim()
            }
        }
        if (title.isNullOrEmpty() && filename.isEmpty()) {
            return null
        }

        var durationMs = l(item, "duration") ?: l(item, "Duration") ?: 0L
        if (durationMs <= 100000L) {
            durationMs *= 1000L
        }

        val transParam = o(item, "trans_param")
        var coverUrl = transParam?.let { s(it, "union_cover") }?.replace("{size}", "400")
        if (coverUrl == null) {
            coverUrl = s(item, "album_img")?.replace("{size}", "400")
        }
        if (coverUrl == null) {
            coverUrl = s(item, "Image")?.replace("{size}", "400")
        }

        val extra = linkedMapOf<String, String>()
        val hash320 = s(item, "320hash")
            ?: s(item, "HQFileHash")?.uppercase(Locale.ROOT)
        if (hash320 != null) extra["320hash"] = hash320
        val hashSq = s(item, "sqhash")
            ?: s(item, "SQFileHash")?.uppercase(Locale.ROOT)
        if (hashSq != null) extra["hashsq"] = hashSq
        val albumId = s(item, "album_id") ?: s(item, "AlbumID")
        if (albumId != null) extra["albumId"] = albumId

        val privilege = i(item, "privilege") ?: 0
        val vip = privilege == 10

        val album = Text.clean(
            s(item, "album_name") ?: s(item, "AlbumName"),
        )

        return Song(
            source = Source.KUGOU,
            id = hashUpper,
            title = title ?: "",
            artist = singer ?: "",
            album = album ?: "",
            durationMs = durationMs,
            coverUrl = coverUrl,
            extra = extra,
            origin = OriginTag.guess(filename ?: ""),
            vip = vip,
        )
    }

    /** 从 HTML 中扫描内嵌歌曲 JSON 并去重（原 public final `scanSongs`）。 */
    fun scanSongs(html: String): List<Song> {
        val regex = Regex("\\{[^{}]*\"(?:hash|FileHash)\"\\s*:\\s*\"[0-9A-Fa-f]{32}\"[^{}]*\\}")
        return regex.findAll(html)
            .mapNotNull { match ->
                try {
                    parseSong(parseJson(match.value))
                } catch (e: Throwable) {
                    null
                }
            }
            .distinctBy { it.id }
            .toList()
    }

    /** 取歌曲播放信息（原 public final suspend `songInfo`），异常返回 null。 */
    suspend fun songInfo(hash: String): JsonElement? {
        val url = "https://m.kugou.com/app/i/getSongInfo.php?cmd=playInfo&hash=$hash"
        return try {
            http.getJson(url)
        } catch (e: Throwable) {
            null
        }
    }

    /**
     * 通过 tracker 接口换取播放地址（原私有 suspend `trackerUrl`）。
     * 返回 `o3.j(url, ext)`；失败/无 url 返回 null。
     */
    private suspend fun trackerUrl(hash: String, albumId: String?): Pair<String, String>? {
        val key = Text.md5(
            (hash.lowercase(Locale.ROOT) + "kgcloudv2").lowercase(Locale.ROOT),
        )
        val albumPart = if (albumId != null) "&album_id=$albumId" else ""
        val url =
            "http://trackercdn.kugou.com/i/v2/?cmd=25&pid=2&behavior=play&hash=$hash&key=$key$albumPart"
        val resp = try {
            http.getJson(url)
        } catch (e: Throwable) {
            return null
        }
        val urlArray = a(resp, "url") ?: return null
        val first = urlArray.firstOrNull() ?: return null
        val playUrl = (first as? JsonPrimitive)?.content ?: return null
        if (playUrl.isBlank()) return null
        val ext = s(resp, "extName") ?: Text.extOf(playUrl)
        val finalExt = if (ext.isNullOrEmpty()) "mp3" else ext
        return Pair(playUrl, finalExt)
    }

    override suspend fun lyric(song: Song): LyricText? {
        val keyword = Text.enc(song.title)
        val searchUrl =
            "http://krcs.kugou.com/search?ver=1&man=yes&client=mobi&keyword=$keyword" +
                "&duration=${song.durationMs}&hash=${song.id}"
        val searchResp = http.getJson(searchUrl)
        val candidates = a(searchResp, "candidates") ?: return null
        val candidate = candidates.firstOrNull() as? JsonElement ?: return null
        val id = s(candidate, "id") ?: return null
        val accessKey = s(candidate, "accesskey") ?: return null

        val downloadUrl =
            "http://lyrics.kugou.com/download?ver=1&client=pc&id=$id&accesskey=$accessKey&fmt=lrc&charset=utf8"
        val downloadResp = http.getJson(downloadUrl)
        val content = s(downloadResp, "content")
        val lrc = Text.b64decode(content) ?: return null
        return LyricText(lrc, null)
    }

    override fun owns(url: String): Boolean = url.contains("kugou.com")

    override suspend fun playlist(url: String): ImportedPlaylist {
        // collection_/gcid_ 前缀走 HTML 收藏歌单抓取（K3.v.g0(false, s, prefix) 即 startsWith，见 libs/K3/v.java L103）。
        if (url.startsWith("collection_") || url.startsWith("gcid_")) {
            return collectionPlaylist(url)
        }

        // 原字节码从下标 0 逐字符扫描：全部为数字时把整个 url 作为 specialid 请求 special/info；
        // 遇到任一非数字字符即回退 collectionPlaylist（并非正则提取首个连续数字段）。
        // 依据：_smali/com/liuli/music/data/source/KugouSource.smali playlist L2020-L2058
        // （:goto_83 逐字符 charAt + Character.isDigit，非数字 goto :goto_1d7→collectionPlaylist，
        //   扫完 :cond_9a 以 v2=url 拼 "special/info?specialid="）。
        if (!url.all { it.isDigit() }) {
            return collectionPlaylist(url)
        }
        val specialId = url

        val infoResp = http.getJson(
            "http://mobilecdn.kugou.com/api/v3/special/info?specialid=$specialId",
        )
        val infoData = path(infoResp, "data")
        val name = infoData?.let { s(it, "specialname") } ?: "酷狗歌单"
        val coverUrl = infoData?.let { s(it, "imgurl") }?.replace("{size}", "400")

        val songs = mutableListOf<Song>()
        var page = 1
        var total = Int.MAX_VALUE
        while (songs.size < total) {
            val pageUrl =
                "http://mobilecdn.kugou.com/api/v3/special/song?specialid=$specialId" +
                    "&page=$page&pagesize=300&plat=0&version=8000&area_code=1"
            val pageResp = http.getJson(pageUrl)
            val pageData = path(pageResp, "data")
            val info = pageData?.let { a(it, "info") } ?: break
            val pageSongs = info.mapNotNull { parseSong(it) }
            if (pageSongs.isEmpty()) break
            songs.addAll(pageSongs)
            total = pageData?.let { i(it, "total") } ?: songs.size
            page++
        }

        if (songs.isEmpty()) {
            throw IllegalStateException("酷狗歌单为空或无法访问")
        }
        return ImportedPlaylist(name, coverUrl, songs, Source.KUGOU)
    }

    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        val info = songInfo(song.id) ?: return null

        // 优先使用 getSongInfo 返回的直链。
        val directUrl = s(info, "url")
        if (!directUrl.isNullOrBlank()) {
            var ext = s(info, "extName")?.lowercase(Locale.ROOT)
            if (ext.isNullOrEmpty()) {
                ext = Text.extOf(directUrl)
            }
            if (ext.isNullOrEmpty()) ext = "mp3"
            val bitRate = l(info, "bitRate") ?: 0L
            val resolvedQuality = Quality.fromBitrate(bitRate, ext)
            return ResolvedUrl(directUrl, ext, resolvedQuality, Source.KUGOU)
        }

        // 候选 hash：无损（LOSSLESS<=rank<HIRES）取 hashsq；EXHIGH 及以上取 hash320 + 原 hash。
        val candidates = mutableListOf<Pair<String, Quality>>()
        if (quality.rank < Quality.HIRES.rank && quality.rank >= Quality.LOSSLESS.rank) {
            val hashSq = song.extra["hashsq"]
            if (hashSq != null) {
                candidates.add(Pair(hashSq, Quality.LOSSLESS))
            }
        }
        if (quality.rank >= Quality.EXHIGH.rank) {
            val hash320 = song.extra["hash320"]
            if (hash320 != null) {
                candidates.add(Pair(hash320, Quality.EXHIGH))
                candidates.add(Pair(song.id, Quality.STANDARD))
            }
        }

        // 原 e4.l.q(candidates) 并非排序/去重：其实现（_smali/e4/l.smali L14188-L14208）先调
        // q3.b.i() 可变检查，再置只读标记 q3.b.p=true，空表返回共享空实例 q3.b.q；q3.b 为带 backing
        // array 的 ArrayList（_smali/q3/b.smali，add 先调 i() 校验，L137-L145）。候选构建后仅遍历、
        // 不再修改，故直接使用 candidates（插入顺序：hashsq → hash320 → 原 hash，见 resolveUrl L2724-L2786）。
        // 依据：_smali/com/liuli/music/data/source/KugouSource.smali resolveUrl L2788（invoke e4.l.q）；
        // libs 无 e4/l.java，语义以 smali 指令为准。
        val ordered: List<Pair<String, Quality>> = candidates
        for (candidate in ordered) {
            val hash = candidate.first as? String ?: continue
            val candidateQuality = candidate.second as? Quality ?: continue
            val albumId = song.extra["albumId"]
            val tracker = trackerUrl(hash, albumId) ?: continue
            val playUrl = tracker.first as? String ?: continue
            val ext = (tracker.second as? String ?: "mp3").lowercase(Locale.ROOT)
            val resolvedQuality = if (ext == "flac") Quality.LOSSLESS else candidateQuality
            return ResolvedUrl(playUrl, ext, resolvedQuality, Source.KUGOU)
        }
        return null
    }

    override suspend fun cover(song: Song): String? {
        song.coverUrl?.let { return it }
        coverCache[song.id]?.let { return it }
        val info = songInfo(song.id) ?: return null
        val imgUrl = s(info, "imgUrl") ?: return null
        val replaced = imgUrl.replace("{size}", "400")
        coverCache[song.id] = replaced
        return replaced
    }

    override fun extractPlaylistId(url: String, html: String): String? =
        Text.firstRegex(
            url,
            "special/single/(\\d+)",
            "specialid=(\\d+)",
            "global_collection_id=([\\w_]+)",
            "(collection_\\d+_\\d+_\\d+_\\d+)",
        )
            ?: Text.firstRegex(
                html,
                "\"specialid\"\\s*:\\s*\"?(\\d+)",
                "(collection_\\d+_\\d+_\\d+_\\d+)",
                "global_collection_id\"?\\s*[:=]\\s*\"?([\\w_]+)",
            )
}
