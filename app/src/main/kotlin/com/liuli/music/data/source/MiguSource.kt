/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】咪咕音源适配
 * 【原始类名】com.liuli.music.data.source.MiguSource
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
import com.liuli.music.data.o
import com.liuli.music.data.path
import com.liuli.music.data.s
import java.util.Locale
import kotlin.Pair
import kotlinx.serialization.json.JsonElement

/**
 * 咪咕音源（原 `MiguSource`，实现 [MusicSource]）。
 *
 * 由 `MiguSource$search$1` / `$lyric$1` / `$playlist$1` / `$resolveUrl$1` 状态机内联还原：
 * 搜索走 `search_all.do`，歌单走 `resourceinfo.do` + `queryMusicListSongs.do`，
 * 播放地址走 `listen-url`（按 toneFlag 候选 SQ/HQ/PQ/LQ 依次尝试），歌词走 `resourceinfo.do`
 * 取 `lrcUrl/lyricUrl` 后再 GET 歌词正文。
 *
 * 混淆库类型 `b4.m/b4.e/b4.x` 为 kotlinx.serialization.json 重打包形态，按原 FQN 保留；
 * `o3.j` 为混淆两参泛型配对（疑似 kotlin.Pair），按原 FQN 占位，字段 `n/o` 为原字节码访问名。
 */
class MiguSource(private val http: Http) : MusicSource {

    companion object {
        /** 原 `@Deprecated public static final String ANDROID_UA`，保留常量以兼容外部引用。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val ANDROID_UA: String = "Android_migu/7.41.13 okhttp/3.12.13"

        /** 原 `@Deprecated public static final String CHANNEL`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val CHANNEL: String = "0146832"

        /** 原 `@Deprecated public static final String MOBILE_UA`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val MOBILE_UA: String =
            "Mozilla/5.0 (iPhone; CPU iPhone OS 15_0 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/15.0 Mobile/15E148 Safari/604.1"

        /** 原 `@Deprecated public static final String VERSION`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val VERSION: String = "7.41.13"
    }

    override val source: Source = Source.MIGU

    /** 播放地址归一化（原 `normalizeDownloadUrl`）：补 `https:` 协议头、FTP 镜像改 HTTPS。 */
    private fun normalizeDownloadUrl(str: String?): String? {
        val obj = str?.trim() ?: ""
        if (obj.isEmpty()) return null
        return when {
            obj.startsWith("//") -> "https:$obj"
            obj.startsWith("ftp://218.200.160.122:21/") ->
                "https://freetyst.nf.migu.cn/" + obj.substringAfter("ftp://218.200.160.122:21/")
            else -> obj
        }
    }

    /** 封面地址归一化（原 `normalizeImage`）：补协议头或咪咕图片域名。 */
    private fun normalizeImage(str: String?): String? {
        val obj = str?.trim() ?: ""
        if (obj.isEmpty()) return null
        return when {
            obj.startsWith("https://") || obj.startsWith("http://") -> obj
            obj.startsWith("//") -> "https:$obj"
            obj.startsWith("/") -> "https://d.musicapp.migu.cn$obj"
            else -> obj
        }
    }

    /**
     * 解析搜索/歌单条目为 [Song]（原 `parseItem`，私有）。
     *
     * 字段来源：contentId→id；name/songName→title；singers/artists 的 name 以 `/` 拼接；
     * albums[0].name 或 album→album；copyrightId→copyright_id（缺失回退空串，id 独立写入 song_id）；resourceType 缺省 "2"；
     * 封面依次取 imgItems 中 imgSizeType=="02" 的 img、imgItems[0].img、albumImgs[0].img、img1；
     * chargeAuditions=="1" → vip。
     *
     * 依据：_smali/com/liuli/music/data/source/MiguSource.smali:L258-L748。
     * extra["song_id"] 来源：L494-L499 取 `JsonKt.s(item,"id")` 写入寄存器 v6，L686-L696 在 v6 非空时
     * `put("song_id", v6)`；JsonKt.s 见 app/src/main/kotlin/com/liuli/music/data/JsonKt.kt:L51-L57。
     */
    private fun parseItem(item: JsonElement): Song? {
        val contentId = s(item, "contentId") ?: return null
        val name = Text.clean(
            s(item, "name") ?: s(item, "songName") ?: return null
        )
        if (name.isEmpty()) return null

        val singerArr = a(item, "singers") ?: a(item, "artists")
        val singers = singerArr?.mapNotNull { el ->
            s(el, "name")?.trim()?.takeIf { it.isNotEmpty() }
        }?.joinToString("/") ?: ""

        val album = a(item, "albums")?.firstOrNull()
            ?.let { s(it, "name") }
            ?: s(item, "album")
            ?: ""

        // 依据：MiguSource.smali:L483-L491（copyrightId 缺失时回退寄存器 v6，该处为空串 ""）；
        // "id" 已在下方独立写入 extra["song_id"]（L494-L505、L686-L696），此处不再回退到 id。
        val copyrightId = s(item, "copyrightId") ?: ""
        val resourceType = s(item, "resourceType") ?: "2"

        var cover: String? = null
        val imgItems = a(item, "imgItems")
        if (imgItems != null) {
            for (img in imgItems) {
                if (s(img, "imgSizeType") == "02") {
                    cover = s(img, "img")
                    if (cover != null) break
                }
            }
            if (cover == null) {
                cover = imgItems.firstOrNull()?.let { s(it, "img") }
            }
        }
        if (cover == null) {
            cover = a(item, "albumImgs")?.firstOrNull()?.let { s(it, "img") }
        }
        if (cover == null) {
            cover = s(item, "img1")
        }
        cover = normalizeImage(cover)

        val extra = mutableMapOf<String, String>()
        extra["content_id"] = contentId
        extra["resource_type"] = resourceType
        if (!copyrightId.isNullOrEmpty()) {
            extra["copyright_id"] = copyrightId
        }
        // 依据：MiguSource.smali:L494-L499（v8=JsonKt.s(item,"id")，非空时 move-object v6,v8）、
        // L686-L696（v6 非空才 put("song_id", v6)）。song_id 即 JSON 的 "id" 字段。
        val songId = s(item, "id")
        if (!songId.isNullOrEmpty()) {
            extra["song_id"] = songId
        }

        return Song(
            source = Source.MIGU,
            id = contentId,
            title = name,
            artist = singers,
            album = album,
            durationMs = 0L,
            coverUrl = cover,
            extra = extra,
            origin = OriginTag.guess(name),
            vip = s(item, "chargeAuditions") == "1",
        )
    }

    override suspend fun cover(song: Song): String? = song.coverUrl

    override fun extractPlaylistId(url: String, html: String): String? =
        Text.firstRegex(url, "playlistId=(\\d+)", "playlist/(\\d+)", "[?&]id=(\\d+)")

    override fun owns(url: String): Boolean = url.contains("migu.cn")

    override suspend fun lyric(song: Song): LyricText? {
        val contentId = song.extra["content_id"]?.takeIf { it.isNotEmpty() }
            // 依据：MiguSource.smali:L937-L939（const 0x7c='|'，K3.o.J0=substringBefore）。
            ?: song.id.substringBefore('|')
        val resourceUrl =
            "http://c.musicapp.migu.cn/MIGUM2.0/v1.0/content/resourceinfo.do?resourceId=" +
                Text.enc(contentId) + "&resourceType=2"
        val headers = mapOf(
            "User-Agent" to MOBILE_UA,
            "Referer" to "http://music.migu.cn/",
        )
        val resp = http.getJson(resourceUrl, headers)
        val resource = a(resp, "resource")?.firstOrNull() ?: return null
        var lrcUrl = s(resource, "lrcUrl") ?: s(resource, "lyricUrl") ?: return null
        lrcUrl = lrcUrl.replace("http://", "https://")
        val lrc = http.get(lrcUrl, mapOf("Referer" to "https://y.migu.cn/"))
        if (lrc.isBlank()) return null
        return LyricText(lrc, null)
    }

    override suspend fun playlist(url: String): ImportedPlaylist {
        val id = url.trim()
        val headers = mapOf(
            "User-Agent" to MOBILE_UA,
            "Referer" to "http://music.migu.cn/",
        )
        val infoUrl =
            "https://app.c.nf.migu.cn/MIGUM2.0/v1.0/content/resourceinfo.do?needSimple=00&resourceType=2021&resourceId=" +
                Text.enc(id)
        val info = http.getJson(infoUrl, headers)
        val resource = a(info, "resource")?.firstOrNull()
        val name = Text.clean(
            resource?.let { s(it, "title") } ?: "咪咕歌单"
        )
        // 依据：MiguSource.smali:L1342-L1379（按原始字段 nullness 选值：originalImgUrl 非 null 直接进 L1379 normalize；
        // 仅 originalImgUrl == null 才回退 imgItem.img，最后统一 normalize 一次，不因归一化结果为 null 而二次回退）。
        val rawCover = resource?.let { s(it, "originalImgUrl") }
            ?: resource?.let { o(it, "imgItem") }?.let { s(it, "img") }
        val cover = normalizeImage(rawCover)

        val songsUrl =
            "https://app.c.nf.migu.cn/MIGUM2.0/v1.0/user/queryMusicListSongs.do?musicListId=" +
                Text.enc(id) + "&pageNo=1&pageSize=100"
        val listResp = http.getJson(songsUrl, headers)
        val songs = a(listResp, "list")?.mapNotNull { parseItem(it) } ?: emptyList()
        return ImportedPlaylist(name, cover, songs, Source.MIGU)
    }

    /**
     * 解析播放地址（原 `resolveUrl`，override suspend）。
     *
     * 按 SQ/HQ/PQ/LQ 候选 toneFlag 依次请求 listen-url，首个返回有效 url 的候选即采用；
     * formatType 经 [mapMiguQuality] 映射音质。
     *
     * 依据：_smali/com/liuli/music/data/source/MiguSource.smali:L1499-L2450。
     * 候选构建与 e4.l.q 见 L1772-L1828、遍历见 L1898-L1925；formatType 开关见 L2218-L2425。
     */
    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        val contentId = song.extra["content_id"]?.takeIf { it.isNotEmpty() }
            // 依据：MiguSource.smali:L1695-L1697（const 0x7c='|'，K3.o.J0=substringBefore）。
            ?: song.id.substringBefore('|')
        val resourceType = song.extra["resource_type"]?.takeIf { it.isNotEmpty() } ?: "2"
        val copyrightId = song.extra["copyright_id"]
        val songId = song.extra["song_id"]

        // 候选 toneFlag（原 q3.b 列表，元素为 o3.j(toneFlag, Quality) 配对；o3.j 疑似 kotlin.Pair，保留 FQN 占位）。
        val candidates = mutableListOf<Pair<String, Quality>>()
        if (quality.rank >= Quality.LOSSLESS.rank) {
            candidates.add(Pair("SQ", Quality.LOSSLESS))
        }
        if (quality.rank >= Quality.EXHIGH.rank) {
            candidates.add(Pair("HQ", Quality.EXHIGH))
        }
        candidates.add(Pair("PQ", Quality.STANDARD))
        candidates.add(Pair("LQ", Quality.STANDARD))
        // 依据：MiguSource.smali:L1828（e4.l.q 仅调用 q3.b.i() 可变检查并置只读标记 p=true，
        // 不排序、不去重；空表返回共享空实例，见 _smali/e4/l.smali:L14188-L14208）与
        // L1898（listIterator(0) 按插入顺序遍历）。候选顺序即上方 SQ/HQ/PQ/LQ 构建顺序，无需排序。

        val headers = mapOf(
            "User-Agent" to ANDROID_UA,
            "channel" to CHANNEL,
            "version" to VERSION,
            "Referer" to "https://music.migu.cn/",
        )

        for (cand in candidates) {
            val toneFlag = cand.first as String
            val reqQuality = cand.second as Quality
            val query = buildString {
                append("netType=01&resourceType=").append(Text.enc(resourceType))
                append("&contentId=").append(Text.enc(contentId))
                append("&toneFlag=").append(toneFlag)
                if (!copyrightId.isNullOrEmpty()) {
                    append("&copyrightId=").append(Text.enc(copyrightId))
                }
                if (!songId.isNullOrEmpty()) {
                    append("&songId=").append(Text.enc(songId))
                }
            }
            val listenUrl = "https://c.musicapp.migu.cn/MIGUM2.0/v2.1/content/listen-url?$query"
            val resp = http.getJson(listenUrl, headers)
            val data = path(resp, "data")
            val playUrl = normalizeDownloadUrl(data?.let { s(it, "url") }) ?: continue
            // 依据：MiguSource.smali:L2176-L2208（两级分支）：含 "wav_3d/" 且不含 "wav_3d_60s/" 才跳过（cond_26f）；
            // 不含 wav_3d/ 或两者都含则继续走 formatType（cond_27b）。
            if (playUrl.contains("wav_3d/") && !playUrl.contains("wav_3d_60s/")) continue

            val formatType = data?.let { s(it, "formatType")?.uppercase(Locale.ROOT) }
            // 依据：MiguSource.smali:L2247-L2317（第一级 ext 开关）：extOf(playUrl) 非空优先（L2247-L2267）；
            // 为空时 formatType 命中 ZQ/ZQ24/SQ → "flac"（L2257-L2309），其余 → "mp3"（L2311-L2313）。
            val extFromUrl = Text.extOf(playUrl)
            val ext = if (extFromUrl.isNotEmpty()) {
                extFromUrl
            } else when (formatType) {
                "ZQ", "ZQ24", "SQ" -> "flac"
                else -> "mp3"
            }
            val resolvedQuality = mapMiguQuality(formatType, ext, reqQuality)
            return ResolvedUrl(playUrl, ext, resolvedQuality, Source.MIGU, false, headers)
        }
        return null
    }

    /**
     * formatType → 音质档位（原 resolveUrl 内两级 hashCode/equals switch 的第二级）。
     *
     * 依据：_smali/com/liuli/music/data/source/MiguSource.smali:L2319-L2425。
     * 哈希常量与 equals 字符串一一对应（hashCode 经 python 复核）：
     * 0x2a1fb9=ZQ24、0xb37=ZQ → HIRES（L2343-L2365）；
     * 0xa5e=SQ → LOSSLESS（L2369-L2381）；
     * 0x909=HQ → EXHIGH（L2410-L2425）；
     * 0xa01=PQ、0x985=LQ → STANDARD（L2383-L2408）；
     * 未命中任何分支时 v7 保持候选档位，即 [fallback]（L2419-L2420 跳 goto_300）。
     *
     * 注意：smali 音质开关只认 formatType（寄存器 v11，formatType 为空时回退 v16，未命中哈希仍走 fallback）；
     * `ext == "flac"` 不参与音质映射——flac/mp3 的后缀缺省判定在第一级开关 L2257-L2317，仅用于 ResolvedUrl.ext。
     * [ext] 参数保留以匹配调用点，本函数不使用。
     */
    private fun mapMiguQuality(formatType: String?, ext: String, fallback: Quality): Quality {
        return when (formatType) {
            "ZQ24", "ZQ" -> Quality.HIRES
            "SQ" -> Quality.LOSSLESS
            "HQ" -> Quality.EXHIGH
            "PQ", "LQ" -> Quality.STANDARD
            else -> fallback
        }
    }

    /**
     * 搜索（原 `search`，override suspend）。
     *
     * 依据：_smali/com/liuli/music/data/source/MiguSource.smali:L2452-L2727。
     * pageSize 经 `m4.d.q(pageSize,1,20)` 夹取（L2535-L2539，coerceIn 语义见 libs/m4/d.java:L702-L707）；
     * L2555-L2565 显示 &pageNo= 用原始 page（p2）、&pageSize= 用夹取后值（v2），page 本身不归一化。
     */
    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        val clampedPageSize = pageSize.coerceIn(1, 20)
        val searchSwitch = Text.enc(
            "{\"song\":1,\"album\":0,\"singer\":0,\"tagSong\":0,\"mvSong\":0,\"songlist\":0,\"bestShow\":1}"
        )
        val url =
            "http://pd.musicapp.migu.cn/MIGUM2.0/v1.0/content/search_all.do?ua=Android_migu&version=5.0.1&text=" +
                Text.enc(keyword) + "&pageNo=$page&pageSize=$clampedPageSize&searchSwitch=$searchSwitch"
        val headers = mapOf(
            "User-Agent" to MOBILE_UA,
            "Referer" to "http://music.migu.cn/",
        )
        val resp = http.getJson(url, headers)
        val data = o(resp, "songResultData")
        val results = data?.let { a(it, "result") } ?: emptyList()
        val songs = results.mapNotNull { parseItem(it) }
        val total = data?.let { s(it, "totalCount")?.toIntOrNull() } ?: songs.size
        val hasMore = page < total && songs.isNotEmpty()
        return SearchPage(songs, total, page, hasMore)
    }
}
