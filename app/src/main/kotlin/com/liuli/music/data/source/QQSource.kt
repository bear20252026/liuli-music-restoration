/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】QQ 音源适配
 * 【判断依据】界面文案 "QQ音乐歌单" "QQ 歌单不存在或无权访问"
 * 【原始类名】com.liuli.music.data.source.QQSource
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import com.liuli.music.data.AccountRepo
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
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive

/**
 * QQ 音乐音源（原 `QQSource`，实现 [MusicSource]）。
 *
 * 由 `QQSource$search$1` / `$legacySearch$1` / `$lyric$1` / `$playlist$1` / `$resolveUrl$1`
 * 状态机内联还原：现代搜索走 `u.y.qq.com/cgi-bin/musicu.fcg`（DoSearchForQQMusicDesktop），
 * 失败回退 `c.y.qq.com/soso/fcgi-bin/client_search_cp`；歌单走 `fcg_ucc_getcdinfo_byids_cp.fcg`；
 * 歌词走 `fcg_query_lyric_new.fcg`（base64）；播放地址走 musicu.fcg 的 `vkey.GetVkeyServer`
 * （CgiGetVkey），按 [FileType] 候选前缀/后缀拼 filename 匹配 midurlinfo.purl。
 *
 * 混淆库类型 `b4.m/b4.e/b4.x/b4.C` 为 kotlinx.serialization.json 重打包形态，按原 FQN 保留；
 * `o3.j` 为混淆两参泛型配对（疑似 kotlin.Pair），字段 `n/o` 为原字节码访问名。
 */
class QQSource(private val http: Http) : MusicSource {

    /** 音质候选文件类型（原内嵌类 `QQSource$FileType`）：quality / prefix / ext。 */
    data class FileType(
        val quality: Quality,
        val prefix: String,
        val ext: String,
    )

    /** vkey 请求候选：文件类型 + 拼出的 filename（prefix + songmid + ext）。 */
    private data class VkeyCandidate(val ft: FileType, val filename: String)

    override val source: Source = Source.QQ

    private val headers: Map<String, String> = mapOf(
        "Referer" to "https://y.qq.com/",
        "Origin" to "https://y.qq.com",
    )

    private val fileTypes: List<FileType> = listOf(
        FileType(Quality.HIRES, "RS01", ".flac"),
        FileType(Quality.LOSSLESS, "F000", ".flac"),
        FileType(Quality.EXHIGH, "M800", ".mp3"),
        FileType(Quality.HIGH, "C600", ".m4a"),
        FileType(Quality.STANDARD, "M500", ".mp3"),
        FileType(Quality.STANDARD, "C400", ".m4a"),
    )

    /** 从外部 CookieProvider 取 y.qq.com Cookie，再经 AccountRepo 解析 uin，缺省 "0"。 */
    private suspend fun resolveUin(): String {
        val cookie = (http.cookieProvider?.invoke("y.qq.com") as? String) ?: ""
        return AccountRepo.qqUin(cookie) ?: "0"
    }

    /** 极简 JSON 字符串转义（原实现由混淆 JsonObjectBuilder 负责转义，现内联为标准转义）。 */
    private fun jsonEscape(s: String): String = buildString(s.length) {
        for (c in s) {
            when (c) {
                '"' -> append("\\\"")
                '\\' -> append("\\\\")
                '\n' -> append("\\n")
                '\r' -> append("\\r")
                '\t' -> append("\\t")
                else -> append(c)
            }
        }
    }

    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        val uin = resolveUin()
        val body = buildQqSearchBody(keyword, page, pageSize, uin)
        val resp = http.postJson("https://u.y.qq.com/cgi-bin/musicu.fcg", body, headers)
        val root = parseJson(resp)
        val req = path(root, "data", "req")
        val song = req?.let { path(it, "body", "song") }
        val list = song?.let { a(it, "list") }
        if (list == null) {
            return legacySearch(keyword, page, pageSize)
        }
        val songs = list.mapNotNull { parseSong(it) }
        val meta = req?.let { path(it, "meta") }
        val total = meta?.let { i(it, "sum") } ?: songs.size
        val hasMore = pageSize * page < total && songs.isNotEmpty()
        return SearchPage(songs, total, page, hasMore)
    }

    /**
     * 构造现代搜索请求体（原 `search$lambda$4$lambda$1/3/3$lambda$2`）。
     * 按 smali/lambda 中的键名与取值手工拼等价 JSON。
     * 依据：_smali/com/liuli/music/data/source/QQSource.smali:L2566-L2716（root LinkedHashMap 先 put
     * "comm" 后 put "req"，entrySet 经 p3.n.s0(..., ",", "{", "}", LL2/c(6), 24) 序列化）；
     * Java 源 app/src/main/java/com/liuli/music/data/source/QQSource.java:L397-L421
     * （comm: ct="19"/cv="1859"/uin 为字符串；req.param: grp=1/num_per_page/page_num/query/search_type=0）。
     */
    private fun buildQqSearchBody(keyword: String, page: Int, pageSize: Int, uin: String): String {
        return buildString {
            append("{\"comm\":{\"ct\":\"19\",\"cv\":\"1859\",\"uin\":\"").append(jsonEscape(uin)).append("\"},")
            append("\"req\":{\"method\":\"DoSearchForQQMusicDesktop\",\"module\":\"music.search.SearchCgiService\",")
            append("\"param\":{\"grp\":1,\"num_per_page\":").append(pageSize)
            append(",\"page_num\":").append(page)
            append(",\"query\":\"").append(jsonEscape(keyword)).append("\",\"search_type\":0}}}")
        }
    }

    /** 旧版搜索回退（原 `legacySearch`，public final，非接口方法）。 */
    suspend fun legacySearch(keyword: String, page: Int, pageSize: Int): SearchPage {
        val url =
            "https://c.y.qq.com/soso/fcgi-bin/client_search_cp?p=$page&n=$pageSize&w=" +
                Text.enc(keyword) + "&format=json&cr=1&new_json=1&aggr=1&t=0"
        val resp = http.getJson(url, headers)
        val song = path(resp, "data", "song")
        val list = song?.let { a(it, "list") } ?: emptyList()
        val songs = list.mapNotNull { parseSong(it) }
        val total = song?.let { i(it, "totalnum") } ?: songs.size
        val hasMore = pageSize * page < total && songs.isNotEmpty()
        return SearchPage(songs, total, page, hasMore)
    }

    /** 解析搜索/歌单条目为 [Song]（原私有 `parseSong`）。 */
    private fun parseSong(item: JsonElement): Song? {
        val mid = s(item, "mid") ?: s(item, "songmid") ?: return null
        val title = Text.clean(
            s(item, "title")
                ?: s(item, "name")
                ?: s(item, "songname")
                ?: return null,
        )
        val singerArr = a(item, "singer")
        val artist = singerArr?.mapNotNull { s(it, "name") }?.joinToString("/") ?: ""
        val singerMid = singerArr?.firstOrNull()?.let { s(it, "mid") }

        val album = o(item, "album")
        val albumMid = album?.let { s(it, "mid") } ?: s(item, "albummid")
        val albumName = album?.let { s(it, "name") } ?: s(item, "albumname") ?: ""

        val mediaMid = o(item, "file")?.let { s(it, "media_mid") }
            ?: s(item, "strMediaMid")
            ?: mid

        val pay = o(item, "pay")
        val payPlay = pay?.let { i(it, "pay_play") } ?: pay?.let { i(it, "payplay") } ?: 0
        val vip = payPlay == 1

        val interval = l(item, "interval") ?: 0L
        return Song(
            source = Source.QQ,
            id = mid,
            title = title,
            artist = artist,
            album = albumName,
            durationMs = interval * 1000L,
            coverUrl = cover(albumMid, singerMid),
            extra = mapOf("mediaMid" to mediaMid),
            origin = OriginTag.guess(title),
            vip = vip,
        )
    }

    override suspend fun lyric(song: Song): LyricText? {
        val url =
            "https://c.y.qq.com/lyric/fcgi-bin/fcg_query_lyric_new.fcg?songmid=" +
                song.id + "&format=json&g_tk=5381"
        val lyricHeaders = mapOf("Referer" to "https://y.qq.com/portal/player.html")
        val resp = http.getJson(url, lyricHeaders)
        val lrc = Text.b64decode(s(resp, "lyric"))
        if (lrc == null) return null
        val trans = Text.b64decode(s(resp, "trans"))
        return LyricText(lrc, trans)
    }

    override fun owns(url: String): Boolean = url.contains("qq.com")

    override suspend fun playlist(url: String): ImportedPlaylist {
        val apiUrl =
            "https://c.y.qq.com/qzone/fcg-bin/fcg_ucc_getcdinfo_byids_cp.fcg?type=1&json=1&utf8=1&onlysong=0&new_format=1&disstid=" +
                url + "&loginUin=0&hostUin=0&format=json&inCharset=utf8&outCharset=utf-8&notice=0&platform=yqq.json&needNewCode=0"
        val playlistHeaders = mapOf("Referer" to "https://y.qq.com/n/yqq/playlist")
        val resp = http.getJson(apiUrl, playlistHeaders)
        val cdList = a(resp, "cdlist") ?: throw IllegalStateException("QQ 歌单不存在或无权访问")
        val cd = cdList.firstOrNull() ?: throw IllegalStateException("QQ 歌单不存在或无权访问")
        val songList = a(cd, "songlist") ?: emptyList()
        val songs = songList.mapNotNull { parseSong(it) }
        val name = Text.clean(s(cd, "dissname") ?: "QQ音乐歌单")
        val coverUrl = s(cd, "logo")
        return ImportedPlaylist(name, coverUrl, songs, Source.QQ)
    }

    /**
     * 解析 QQ 播放地址（原 `resolveUrl` 状态机，QQSource$resolveUrl$1）。
     * 依据：_smali/com/liuli/music/data/source/QQSource.smali:L1689-L2507；
     * guid 生成见 L1943-L1955（F3.e.o.f()→String.valueOf），vkey 请求体见 L1990-L2058。
     */
    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        val mediaMid = song.extra["mediaMid"]?.takeIf { it.isNotEmpty() } ?: song.id

        // 请求音质低于 HIRES 时按 rank 过滤候选类型，否则使用全部 fileTypes。
        val eligibleTypes = if (quality.rank < Quality.HIRES.rank) {
            fileTypes.filter { it.quality.rank <= quality.rank }
        } else {
            fileTypes
        }

        val candidates = mutableListOf<VkeyCandidate>()
        for (ft in eligibleTypes) {
            candidates.add(VkeyCandidate(ft, ft.prefix + song.id + ft.ext))
            if (song.id != mediaMid) {
                candidates.add(VkeyCandidate(ft, ft.prefix + mediaMid + ft.ext))
            }
        }

        val uin = resolveUin()
        // guid = String.valueOf(F3.e.o.f())：F3.e.o 为 F3.a 随机实例（F3.a extends F3.e，继承 f()），
        // f() 返回 1_000_000_000..9_999_999_999 的 10 位 long。
        // 依据：QQSource.smali:L1943-L1955（sget F3/e->o:LF3/a; invoke-virtual F3/e->f()J; String.valueOf(J)）；
        // libs/F3/e.java:f()、libs/F3/a.java（a extends e）。
        val guid: String = F3.e.f2498o.f().toString()

        val body = buildQqVkeyBody(uin, guid, candidates, song)
        val resp = http.postJson("https://u.y.qq.com/cgi-bin/musicu.fcg", body, headers)
        val root = parseJson(resp)
        val req0 = path(root, "data", "req_0")

        val sipArray = req0?.let { a(it, "sip") }
        val sip = (sipArray?.firstOrNull() as? JsonPrimitive)?.content
            ?: "https://isure.stream.qqmusic.qq.com/"

        val midurlinfo = req0?.let { a(it, "midurlinfo") } ?: return null
        val purlByFilename = mutableMapOf<String, String>()
        for (item in midurlinfo) {
            val filename = s(item, "filename")
            val purl = s(item, "purl")
            if (filename != null && purl != null) {
                purlByFilename[filename] = purl
            }
        }

        // 按候选 filename 精确匹配 midurlinfo.purl。
        for (candidate in candidates) {
            val purl = purlByFilename[candidate.filename]
            if (!purl.isNullOrEmpty()) {
                return ResolvedUrl(sip + purl, candidate.ft.ext, candidate.ft.quality, Source.QQ)
            }
        }

        // 回退：取 midurlinfo 首个非空 purl，按后缀推断音质。
        for (item in midurlinfo) {
            val purl = s(item, "purl") ?: continue
            if (purl.isBlank()) continue
            val ext = Text.extOf(purl).ifEmpty { "m4a" }
            val resolvedQuality = if (ext == "flac") Quality.LOSSLESS else Quality.STANDARD
            return ResolvedUrl(sip + purl, ext, resolvedQuality, Source.QQ)
        }
        return null
    }

    /**
     * 构造 vkey 请求体（原 `resolveUrl$lambda$17$lambda$15` 及其嵌套 lambda$14$lambda$9/11/13）。
     * 按 lambda 中键名与数组长度（songmid/songtype/filename 均按候选数重复）手工拼等价 JSON。
     * 依据：_smali/com/liuli/music/data/source/QQSource.smali:L1744-L2058（root map 先 put "req_0"
     * 后 put "comm"，entrySet 经 p3.n.s0(..., LL2/c(6), 24) 序列化）；
     * Java 源 QQSource.java:L327-L395（req_0.param: guid/songmid/songtype/uin/loginflag/platform/filename；
     * comm.uin 经 K3.v.j0 解析为 Long、缺省 0，format=json/ct=24/cv=0）。
     */
    private fun buildQqVkeyBody(
        uin: String,
        guid: String,
        candidates: List<VkeyCandidate>,
        song: Song,
    ): String {
        return buildString {
        val n = candidates.size
        append("{\"req_0\":{\"module\":\"vkey.GetVkeyServer\",\"method\":\"CgiGetVkey\",\"param\":{")
        append("\"guid\":\"").append(jsonEscape(guid)).append("\",")
        append("\"songmid\":[")
        repeat(n) { if (it > 0) append(','); append('"').append(jsonEscape(song.id)).append('"') }
        append("],\"songtype\":[")
        repeat(n) { if (it > 0) append(','); append(0) }
        append("],\"uin\":\"").append(jsonEscape(uin)).append("\",")
        append("\"loginflag\":1,\"platform\":\"20\",\"filename\":[")
        candidates.forEachIndexed { index, candidate ->
            if (index > 0) append(',')
            append('"').append(jsonEscape(candidate.filename)).append('"')
        }
        append("]}},\"comm\":{\"uin\":").append(uin)
        append(",\"format\":\"json\",\"ct\":24,\"cv\":0}}}")
        }
    }

    override suspend fun cover(song: Song): String? = song.coverUrl

    override fun extractPlaylistId(url: String, html: String): String? =
        Text.firstRegex(url, "playlist/(\\d+)", "[?&]id=(\\d+)", "disstid=(\\d+)", "dissid=(\\d+)")
            ?: Text.firstRegex(
                html,
                "\"disstid\"\\s*:\\s*\"?(\\d+)",
                "\"tid\"\\s*:\\s*\"?(\\d+)",
                "dissid=(\\d+)",
            )

    /** 私有封面拼接（原 `cover(String albumMid, String singerMid)`）。 */
    private fun cover(albumMid: String?, singerMid: String?): String? {
        if (!albumMid.isNullOrEmpty()) {
            return "https://y.gtimg.cn/music/photo_new/T002R300x300M000$albumMid.jpg"
        }
        if (singerMid.isNullOrEmpty()) {
            return null
        }
        return "https://y.gtimg.cn/music/photo_new/T001R300x300M000$singerMid.jpg"
    }
}
