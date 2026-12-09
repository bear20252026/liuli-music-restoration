/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】网易云音源：weapi 加密、搜索、歌单、歌词、播放地址
 * 【判断依据】界面文案 "网易云歌单" "歌单不存在、已删除或是私密歌单"
 * 【原始类名】com.liuli.music.data.source.NeteaseSource
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import com.liuli.music.data.AccountRepo
import com.liuli.music.data.Banner
import com.liuli.music.data.Http
import com.liuli.music.data.ImportedPlaylist
import com.liuli.music.data.LyricText
import com.liuli.music.data.a
import com.liuli.music.data.l
import com.liuli.music.data.o
import com.liuli.music.data.parseJson
import com.liuli.music.data.path
import com.liuli.music.data.s
import com.liuli.music.data.OriginTag
import com.liuli.music.data.PlaylistInfo
import com.liuli.music.data.Quality
import com.liuli.music.data.ResolvedUrl
import com.liuli.music.data.SearchPage
import com.liuli.music.data.Song
import com.liuli.music.data.Source
import java.util.Locale
import kotlinx.serialization.json.JsonElement

/**
 * 网易云音乐音源实现（原 `NeteaseSource`，final class，实现 [MusicSource]）。
 *
 * 所有 `NeteaseSource$*$1` 协程状态机（weapi/search/songDetails/lyric/playlist/playlistMeta/
 * toplists/hotSearch/banners/simiSongs/topPlaylists/resolveUrl）均已按 suspend 内联还原。
 * 接口地址、请求参数名（s/type/limit/offset/ids/level/encodeType/c/songid/cat/order/total 等）、
 * 加密参数（csrf_token + [Weapi.encrypt]）均按反编译原样保留。
 *
 * weapi 参数累积与加密前序列化已抽到 [WeapiClient] / [WeapiParams]（实现见 [ObfuscatedWeapiClient]），
 * 本类不再直接引用任何混淆 JSON/写入器 FQN；参数键序、字段名与加密调用顺序保持原样。
 */
class NeteaseSource(
    private val http: Http,
    private val transport: WeapiClient = ObfuscatedWeapiClient(),
) : MusicSource {

    override val source: Source = Source.NETEASE

    private val headers: Map<String, String> = mapOf(
        "Referer" to "https://music.163.com/",
        "Origin" to "https://music.163.com",
    )

    // =====================================================================
    // weapi 加密请求
    // =====================================================================

    /**
     * 发起 weapi POST 请求（原 `weapi`）。
     * 1. 取 music.163.com Cookie，经 [AccountRepo.Companion.neteaseCsrf] 得 csrf_token；
     * 2. 用 [block] 向 [WeapiParams] 写入业务字段，再补 csrf_token（键序：业务字段在前、csrf_token 最后）；
     * 3. 经 [WeapiClient.toEncryptJson] 序列化为加密前紧凑 JSON（适配器内部保留原 entry 格式化链）；
     * 4. [Weapi.encrypt] 加密后以 form 提交，返回解析后的 JSON。
     */
    private suspend fun weapi(path: String, block: (WeapiParams) -> Unit): JsonElement {
        val cookie = (http.cookieProvider?.invoke("music.163.com") as? String) ?: ""
        val csrf = AccountRepo.Companion.neteaseCsrf(cookie)

        val params = transport.newParams()
        block.invoke(params)
        // 原混淆字符串写入器对 csrf_token 的写入：csrf_token 在业务字段之后追加，键序不变。
        params.putString("csrf_token", csrf)

        val json = transport.toEncryptJson(params)

        val encrypted = Weapi.encrypt(json)
        val resp = http.postForm("https://music.163.com$path", encrypted, headers)
        return parseJson(resp)
    }

    // =====================================================================
    // 首页 Banner
    // =====================================================================

    /** 首页轮播图（原 `banners`），imageUrl 为空的条目跳过。 */
    suspend fun banners(): List<Banner> {
        val resp = http.getJson("https://music.163.com/api/v2/banner/get?clientType=pc", headers)
        val arr = a(resp, "banners") ?: return emptyList()
        return arr.mapNotNull { el ->
            val imageUrl = s(el, "imageUrl") ?: return@mapNotNull null
            val title = s(el, "typeTitle") ?: ""
            val targetType = (l(el, "targetType") ?: 0L).toInt()
            val targetId = s(el, "targetId") ?: "0"
            Banner(imageUrl, title, targetType, targetId)
        }
    }

    // =====================================================================
    // 歌单 ID 提取 / 平台判定
    // =====================================================================

    override fun extractPlaylistId(url: String, html: String): String? {
        val fromUrl = Text.firstRegex(
            url,
            "playlist[/?][^\\s]*?id=(\\d+)",
            "/playlist/(\\d+)",
            "[?&]id=(\\d+)",
        )
        return fromUrl ?: Text.firstRegex(
            html,
            "playlist\\?id=(\\d+)",
            "\"playlistId\"\\s*:\\s*\"?(\\d+)",
        )
    }

    override fun owns(url: String): Boolean = url.contains("163.com") || url.contains("163cn.tv")

    // =====================================================================
    // 歌曲 JSON 解析
    // =====================================================================

    /** 把网易云歌曲 JSON 解析为 [Song]（原 `parseSong$app_release`）；id/name 缺失返回 null。 */
    fun `parseSong$app_release`(j: JsonElement): Song? {
        val id = s(j, "id") ?: return null
        val name = s(j, "name") ?: return null

        val ar = a(j, "ar") ?: a(j, "artists")
        val artist = ar?.mapNotNull { s(it, "name") }?.joinToString("/") ?: ""

        val al = o(j, "al") ?: o(j, "album")
        val duration = (l(j, "dt") ?: l(j, "duration")) ?: 0L
        val fee = (l(j, "fee") ?: 0L).toInt()
        val originCoverType = l(j, "originCoverType")?.toInt()

        val origin = when {
            originCoverType == 1 ->
                OriginTag.Companion.guess(name).takeIf { it != OriginTag.UNKNOWN } ?: OriginTag.ORIGINAL
            originCoverType == 2 -> OriginTag.COVER
            else -> OriginTag.Companion.guess(name)
        }

        val album = al?.let { s(it, "name") } ?: ""
        val cover = al?.let { s(it, "picUrl") }

        return Song(
            source = Source.NETEASE,
            id = id,
            title = name,
            artist = artist,
            album = album,
            durationMs = duration,
            coverUrl = cover,
            origin = origin,
            vip = fee == 1 || fee == 4,
        )
    }

    // =====================================================================
    // 歌单导入
    // =====================================================================

    override suspend fun playlist(id: String): ImportedPlaylist {
        val (info, trackIds) = playlistMeta(id)
        val songs = songDetails(trackIds)
        return ImportedPlaylist(info.name, info.coverUrl, songs, Source.NETEASE)
    }

    /** 歌单元信息 + 曲目 ID 列表（原 `playlistMeta`，返回 o3.j Pair<PlaylistInfo,List<String>>）。 */
    suspend fun playlistMeta(id: String): Pair<PlaylistInfo, List<String>> {
        val resp = weapi("/weapi/v6/playlist/detail") { y -> `playlistMeta$lambda$9`(id, y) }
        val pl = o(resp, "playlist")
            ?: throw IllegalStateException("歌单不存在、已删除或是私密歌单")

        val trackIds = a(pl, "trackIds")?.mapNotNull { s(it, "id") } ?: emptyList()
        val name = s(pl, "name") ?: "网易云歌单"
        val cover = s(pl, "coverImgUrl")
        val playCount = l(pl, "playCount") ?: 0L
        val desc = s(pl, "description") ?: ""

        val info = PlaylistInfo(
            source = Source.NETEASE,
            id = id,
            name = name,
            coverUrl = cover,
            playCount = playCount,
            desc = desc,
        )
        return info to trackIds
    }

    // =====================================================================
    // 播放地址
    // =====================================================================

    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        val level = when (quality.ordinal) {
            0 -> "standard"
            1 -> "higher"
            2 -> "exhigh"
            3 -> "lossless"
            4 -> "hires"
            else -> error("未知音质档位：$quality")
        }
        val resp = weapi("/weapi/song/enhance/player/url/v1") { y ->
            `resolveUrl$lambda$7`(song, level, y)
        }
        val first = a(resp, "data")?.firstOrNull() ?: return null
        val url = s(first, "url") ?: return null

        val type = s(first, "type")
        val ext = if (type != null) {
            type.lowercase(Locale.ROOT)
        } else {
            Text.extOf(url).ifEmpty { "mp3" }
        }
        val br = l(first, "br") ?: 0L
        val trial = o(first, "freeTrialInfo") != null
        val resolvedQuality = Quality.Companion.fromBitrate(br, ext)

        return ResolvedUrl(url, ext, resolvedQuality, Source.NETEASE, trial)
    }

    // =====================================================================
    // 搜索
    // =====================================================================

    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        val resp = weapi("/weapi/search/get") { y ->
            `search$lambda$3`(keyword, pageSize, page, y)
        }
        val result = o(resp, "result")
        val parsed = result?.let { a(it, "songs") }?.mapNotNull { `parseSong$app_release`(it) } ?: emptyList()

        val ids = parsed.map { it.id }
        val details = try {
            songDetails(ids)
        } catch (t: Throwable) {
            null
        }
        val songs = if (details != null && details.size == parsed.size) details else parsed

        val total = l(resp, "songCount")?.toInt() ?: songs.size
        // 忠实保留字节码公式：page*pageSize < total 且结果非空
        val hasMore = page * pageSize < total && songs.isNotEmpty()
        return SearchPage(songs, total, page, hasMore)
    }

    // =====================================================================
    // 相似歌曲
    // =====================================================================

    suspend fun simiSongs(songId: String): List<Song> {
        val resp = weapi("/weapi/v1/discovery/simiSong") { y -> `simiSongs$lambda$21`(songId, y) }
        return a(resp, "songs")?.mapNotNull { `parseSong$app_release`(it) } ?: emptyList()
    }

    // =====================================================================
    // 歌曲详情（分块 300，按入参 ids 重排）
    // =====================================================================

    suspend fun songDetails(ids: List<String>): List<Song> {
        val all = mutableListOf<Song>()
        for (chunk in ids.chunked(300)) {
            val c = chunk.joinToString(",", "[", "]") { "{\"id\":$it}" }
            val resp = weapi("/weapi/v3/song/detail") { y -> `songDetails$lambda$12`(c, y) }
            a(resp, "songs")?.forEach { el ->
                `parseSong$app_release`(el)?.let(all::add)
            }
        }
        val byId = LinkedHashMap<String, Song>(maxOf(16, all.size))
        for (song in all) {
            byId[song.id] = song
        }
        return ids.mapNotNull { byId[it] }
    }

    // =====================================================================
    // 歌单广场 / 排行榜
    // =====================================================================

    /**
     * 歌单广场分页（原 `topPlaylists`，返回 o3.j Pair<List<PlaylistInfo>,Boolean>）。
     * 注意参数顺序：[offset] 为第二参、[limit] 为第三参（调用方 HomeRepo 传 `(cat, 0, 12)`）。
     */
    suspend fun topPlaylists(cat: String, offset: Int, limit: Int): Pair<List<PlaylistInfo>, Boolean> {
        val resp = weapi("/weapi/playlist/list") { y ->
            `topPlaylists$lambda$17`(cat, limit, offset, y)
        }
        val arr = a(resp, "playlists")
        val list = arr?.mapNotNull { el ->
            val id = s(el, "id") ?: return@mapNotNull null
            PlaylistInfo(
                source = Source.NETEASE,
                id = id,
                name = s(el, "name") ?: "",
                coverUrl = s(el, "coverImgUrl"),
                playCount = l(el, "playCount") ?: 0L,
                desc = s(el, "description") ?: "",
            )
        } ?: emptyList()

        val more = s(resp, "more")
        val hasMore = when (more) {
            "true" -> true
            "false" -> false
            else -> list.size >= limit
        }
        return list to hasMore
    }

    suspend fun toplists(): List<PlaylistInfo> {
        val resp = weapi("/weapi/toplist") { y -> `toplists$lambda$19`(y) }
        return a(resp, "list")?.mapNotNull { el ->
            val id = s(el, "id") ?: return@mapNotNull null
            PlaylistInfo(
                source = Source.NETEASE,
                id = id,
                name = s(el, "name") ?: "",
                coverUrl = s(el, "coverImgUrl"),
                playCount = l(el, "playCount") ?: 0L,
                desc = "",
                updateText = s(el, "updateFrequency") ?: "",
            )
        } ?: emptyList()
    }

    // =====================================================================
    // 热搜
    // =====================================================================

    /** 热搜词：优先直连 GET 接口，失败/为空时回退 weapi 加密接口（原 `hotSearch`）。 */
    suspend fun hotSearch(): List<String> {
        val direct = try {
            val resp = http.getJson("https://music.163.com/api/search/hot?type=1111", headers)
            path(resp, "result", "hots")
                ?.let { a(it, "first") }
                ?.mapNotNull { s(it, "first") }
        } catch (t: Throwable) {
            null
        }
        if (!direct.isNullOrEmpty()) return direct

        val resp = weapi("/weapi/search/hot") { y -> `hotSearch$lambda$25`(y) }
        val arr = path(resp, "result", "hots")?.let { a(it, "first") }
        return arr?.mapNotNull { s(it, "first") } ?: emptyList()
    }

    // =====================================================================
    // 歌词
    // =====================================================================

    override suspend fun lyric(song: Song): LyricText? {
        val url = "https://music.163.com/api/song/lyric?id=${song.id}&lv=1&kv=1&tv=-1"
        val resp = http.getJson(url, headers)
        val lrc = o(resp, "lrc")?.let { s(it, "lyric") }
        val tlrc = o(resp, "tlyric")?.let { s(it, "lyric") }
        return if (lrc != null) LyricText(lrc, tlrc) else null
    }

    companion object {
        // ---- 以下为原 Java static 合成 lambda（a.kt 合成类会引用 search/topPlaylists 两个）----
        // 形参由原混淆 builder 改为 [WeapiParams]；字段名、写入顺序、字符串/数字/布尔字面量类型均照原字节码。

        internal fun `hotSearch$lambda$25`(p: WeapiParams) {
            p.putInt("type", 1111)
        }

        internal fun `playlistMeta$lambda$9`(id: String, p: WeapiParams) {
            p.putString("id", id)
            p.putInt("n", 100000)
            p.putInt("s", 8)
        }

        internal fun `resolveUrl$lambda$7`(song: Song, level: String, p: WeapiParams) {
            p.putString("ids", "[${song.id}]")
            p.putString("level", level)
            p.putString("encodeType", "flac")
        }

        internal fun `search$lambda$3`(keyword: String, limit: Int, offset: Int, p: WeapiParams) {
            p.putString("s", keyword)
            p.putInt("type", 1)
            p.putInt("limit", limit)
            p.putInt("offset", (offset - 1) * limit)
        }

        internal fun `simiSongs$lambda$21`(songId: String, p: WeapiParams) {
            p.putString("songid", songId)
            p.putInt("limit", 20)
            p.putInt("offset", 0)
        }

        internal fun `songDetails$lambda$11`(id: String): String = "{\"id\":$id}"

        internal fun `songDetails$lambda$12`(c: String, p: WeapiParams) {
            p.putString("c", c)
        }

        internal fun `topPlaylists$lambda$17`(cat: String, limit: Int, offset: Int, p: WeapiParams) {
            p.putString("cat", cat)
            p.putString("order", "hot")
            p.putInt("limit", limit)
            p.putInt("offset", offset)
            // 原布尔字面量写入（isString=false）：输出裸 true，键序在 offset 之后。
            p.putBoolean("total", true)
        }

        internal fun `toplists$lambda$19`(p: WeapiParams) {
            // 原空操作 lambda（仅作为 weapi 块占位）
        }
    }
}
