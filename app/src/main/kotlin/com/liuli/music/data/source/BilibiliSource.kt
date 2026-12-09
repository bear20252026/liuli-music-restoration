/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】B 站音源：cid 解析、音视频流提取
 * 【原始类名】com.liuli.music.data.source.BilibiliSource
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
import java.util.concurrent.ConcurrentHashMap
import kotlin.Pair
import kotlinx.coroutines.sync.Mutex
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonPrimitive

/**
 * B 站音源（原 `BilibiliSource`，实现 [MusicSource]）。
 *
 * 由 `BilibiliSource$search$1` / `$playlist$1` / `$resolveUrl$1` / `$resolveCid$1` /
 * `$cookieHeader$1` / `$apiHeaders$1` 状态机内联还原：
 * 搜索走 `x/web-interface/search/type`，歌单（视频分 P）走 `x/web-interface/view`，
 * 播放地址走 `x/player/playurl`（fnval=4048，dash/flac/dolby/audio 候选 + durl 回退），
 * cid 走 `x/player/pagelist`，buvid 走 `x/frontend/finger/spi`。
 *
 * 混淆库类型 `b4.m/b4.e/b4.x/b4.C` 为 kotlinx.serialization.json 重打包形态，按原 FQN 保留；
 * `o3.j` 为混淆两参泛型配对（疑似 kotlin.Pair），字段 `n/o` 为原字节码访问名；
 * `V3.a/V3.c/V3.d` 为混淆协程 Mutex 类型与工厂，按原 FQN 占位。
 */
class BilibiliSource(private val http: Http) : MusicSource {

    companion object {
        /** 原 `@Deprecated public static final String BILI_UA`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val BILI_UA: String =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"

        /** 原 `@Deprecated public static final String REFERER`。 */
        @Deprecated("原 public static final 常量，保留以兼容引用")
        const val REFERER: String = "https://www.bilibili.com/"
    }

    private var cachedBuvid: String? = null
    private val cidCache = ConcurrentHashMap<String, String>()
    override val source: Source = Source.BILIBILI

    /** 原 `private final V3.a spiMutex = V3.d.a()`；V3.a/V3.c 为混淆协程 Mutex，按 FQN 占位。 */
    private val spiMutex: Mutex = Mutex()

    /**
     * 构造请求头（原 `apiHeaders(boolean)`，`apiHeaders$default` 在 mask bit1 缺省 force=false）。
     * 顺序：User-Agent、Referer、Cookie（Cookie 由 [cookieHeader] 生成）。
     */
    suspend fun apiHeaders(force: Boolean = false): Map<String, String> = mapOf(
        "User-Agent" to BILI_UA,
        "Referer" to REFERER,
        "Cookie" to cookieHeader(force),
    )

    /**
     * 生成 B 站 Cookie 头（原 `cookieHeader(boolean)`，私有 suspend）。
     *
     * 优先级：外部 CookieProvider 对 `api.bilibili.com` 的注入 → 非强制时的 [cachedBuvid] 缓存 →
     * `x/frontend/finger/spi` 取 b_3/b_4 拼 `buvid3/buvid4`；请求失败时恒用硬编码 buvid3 并写回缓存（不保留旧缓存，依据 L716-L766）。
     *
     * 依据：_smali/com/liuli/music/data/source/BilibiliSource.smali:L302-L792。
     * V3.c 为混淆 Mutex（`d`=lock、`f`=unlock，见 libs/V3/c.java:L92-L146；V3.a 为空标记接口，
     * libs/V3/a.java，工厂 V3.d.a() 返回 V3.c，libs/V3/d.java）。加解锁真实边界：
     * 首次无锁缓存检查 L485-L493；`V3.c.d(null, cont)` 挂起加锁 L496-L508；
     * 锁内二次缓存检查 L519-L529（命中走 L770-L777 解锁返回）；网络/解析/写缓存 L536-L768；
     * 正常解锁 `V3.c.f(null)` L770-L777，异常路径解锁后重抛 L779-L791。
     */
    private suspend fun cookieHeader(force: Boolean = false): String {
        val providerCookie = (http.cookieProvider?.invoke("api.bilibili.com") as? String)?.trim()
        if (!providerCookie.isNullOrEmpty()) {
            return providerCookie
        }
        if (!force && cachedBuvid != null) {
            return cachedBuvid!!
        }
        // 依据：BilibiliSource.smali:L496-L508（check-cast V3.c 后 invoke d(null, cont) 挂起加锁）。
        val mutex = spiMutex as Mutex
        mutex.lock() // 占位调用：原 V3.c.d(Object owner, Continuation) 为 suspend lock；下一批统一替换为真实 Mutex.lock()
        try {
            // 锁内双重检查：加锁后、请求前再次读取缓存（BilibiliSource.smali:L519-L529）。
            if (!force && cachedBuvid != null) {
                return cachedBuvid!!
            }
            val cookie = try {
                val resp = http.getJson(
                    "https://api.bilibili.com/x/frontend/finger/spi",
                    mapOf("User-Agent" to BILI_UA),
                )
                val data = path(resp, "data")
                val b3 = data?.let { s(it, "b_3") }?.trim()
                val b4 = data?.let { s(it, "b_4") }?.trim()
                buildList {
                    if (!b3.isNullOrEmpty()) add("buvid3=$b3")
                    if (!b4.isNullOrEmpty()) add("buvid4=$b4")
                }.joinToString("; ")
            } catch (t: Throwable) {
                // 依据：BilibiliSource.smali:L716-L766（异常经 e3.d.J→o3.l 置 null，L758 const 硬编码 buvid3，
                // L766 iput 写回 cachedBuvid）：异常路径恒用硬编码覆盖缓存，不保留旧 cachedBuvid。
                "buvid3=2E109C72-251F-3827-FA8E-921FA0D7EC5291319infoc"
            }
            cachedBuvid = cookie
            return cookie
        } finally {
            // 依据：BilibiliSource.smali:L770-L777（正常返回）与 L779-L791（异常重抛）均 invoke f(null) 解锁。
            mutex.unlock() // 占位调用：原 V3.c.f(Object) 解锁；下一批统一替换为真实 Mutex.unlock()
        }
    }

    /** 封面地址归一化（原 `normalizeCover`）：`//` 补 `https:`，`http://` 改 `https://`。 */
    private fun normalizeCover(str: String?): String? {
        val obj = str?.trim() ?: ""
        if (obj.isEmpty()) return null
        return when {
            obj.startsWith("//") -> "https:$obj"
            obj.startsWith("http://") -> "https://" + obj.substringAfter("http://")
            else -> obj
        }
    }

    /**
     * 解析 `mm:ss` / `hh:mm:ss` 时长字符串为毫秒（原 `parseDurationMs`）。
     * 各段经 `v.j0`（toLongOrNull）过滤后按 1/2/3 段分别换算并 ×1000。
     */
    private fun parseDurationMs(str: String?): Long {
        if (str == null || str.isBlank()) return 0L
        val parts = str.trim().split(':').mapNotNull { it.toLongOrNull() }
        return when (parts.size) {
            1 -> parts[0] * 1000
            2 -> (parts[1] + parts[0] * 60) * 1000
            3 -> (parts[2] + parts[1] * 60 + parts[0] * 3600) * 1000
            else -> 0L
        }
    }

    /**
     * 解析歌曲对应的 bvid/cid 配对（原 `resolveCid`，私有 suspend）。
     * 返回 `o3.j(bvid, cid)`（疑似 Pair）；无法解析时返回 null。
     *
     * 依据：_smali/com/liuli/music/data/source/BilibiliSource.smali:L1078-L1467。
     * bvid 优先取 extra["bvid"]（L1189-L1219）；缺失时对 song.id 取 `K3.o.J0(id,'|')`
     * （=substringBefore，libs/K3/o.java:L124-L134），以 "BV" 开头才采用（L1222-L1236）。
     * cid 优先 extra["cid"]（L1248-L1275）；缺失时取 `K3.o.G0(id,'|',"")`（=substringAfter，
     * libs/K3/o.java:L87-L97），非空且不等于 bvid 才作为 cid（L1278-L1307），否则查 cidCache
     * （L1312-L1320）；仍无则请求 x/player/pagelist（L1342-L1462）。
     */
    private suspend fun resolveCid(song: Song): Pair<String, String>? {
        var bvid = song.extra["bvid"]?.takeIf { it.isNotEmpty() }
        if (bvid == null) {
            // 原 K3.o.J0(id, '|')：分隔符常量为 0x7c（'|'），并非上一轮猜测的 '?'（BilibiliSource.smali:L1201、L1226）。
            val id = song.id.substringBefore('|')
            if (id.startsWith("BV")) {
                bvid = id
            } else {
                return null
            }
        }
        var cid = song.extra["cid"]?.takeIf { it.isNotEmpty() }
        if (cid != null) {
            return Pair(bvid, cid)
        }
        // 依据：BilibiliSource.smali:L1278-L1307（K3.o.G0 = substringAfter(id,'|',"")；
        // 结果非空且 !equals(bvid) 才采用，否则置 null 转查 cidCache）。
        val idCid = song.id.substringAfter('|', "")
        cid = if (idCid.isNotEmpty() && idCid != bvid) idCid else null
        if (cid == null) {
            cid = cidCache[bvid]?.takeIf { it.isNotEmpty() }
        }
        if (cid != null) {
            return Pair(bvid, cid)
        }
        val resp = http.getJson(
            "https://api.bilibili.com/x/player/pagelist?bvid=$bvid",
            apiHeaders(false),
        )
        val first = a(resp, "data")?.firstOrNull() ?: return null
        cid = s(first, "cid") ?: l(first, "cid")?.toString() ?: return null
        cidCache[bvid] = cid
        return Pair(bvid, cid)
    }

    override fun owns(url: String): Boolean =
        url.contains("bilibili.com") || url.contains("b23.tv")

    override suspend fun playlist(url: String): ImportedPlaylist {
        val bvid = url.trim()
        val resp = http.getJson(
            "https://api.bilibili.com/x/web-interface/view?bvid=$bvid",
            apiHeaders(false),
        )
        val data = o(resp, "data") ?: throw IllegalStateException("未找到 B 站视频信息")
        // 依据：BilibiliSource.smali:L1963-L1974（title 为 null 时回退 v3=trim 后的入参 bvid，再经 clean）。
        val name = Text.clean(s(data, "title") ?: bvid)
        val owner = o(data, "owner")
        val up = Text.clean(owner?.let { s(it, "name") } ?: "B站UP主")
        val cover = normalizeCover(s(data, "pic"))
        val pages = a(data, "pages") ?: emptyList()
        val songs = pages.mapNotNull { page ->
            val cid = s(page, "cid") ?: l(page, "cid")?.toString() ?: return@mapNotNull null
            val part = Text.clean(s(page, "part") ?: "")
            val title = if (pages.size > 1 && part.isNotEmpty() && part != name) {
                "$name - $part"
            } else {
                name
            }
            // 原字节码对 pages.duration（秒）×1000 后写入 durationMs。
            val durationMs = (l(page, "duration") ?: 0L) * 1000L
            val extra = mapOf("bvid" to bvid, "cid" to cid)
            Song(
                source = Source.BILIBILI,
                // 依据：BilibiliSource.smali:L2132-L2136（bvid+"|"+cid 拼入 v13）、L2194（move-object v10,v13 作为 Song 第 2 参 id）；
                // 消费侧互证：resolveCid 按 '|' 拆 song.id（BilibiliSource.kt:159、L172）。
                id = "$bvid|$cid",
                title = title,
                artist = up,
                // 依据：BilibiliSource.smali:L2198（move-object v13,v3，v3=bvid，作为 Song 第 5 参 album）。
                album = bvid,
                durationMs = durationMs,
                coverUrl = cover,
                extra = extra,
                origin = OriginTag.guess(title),
                vip = false,
            )
        }
        return ImportedPlaylist(name, cover, songs, Source.BILIBILI)
    }

    /**
     * 从 dash 流对象中挑选可用播放地址（原静态方法 `resolveUrl$pickStreamUrl`）。
     * 收集 baseUrl/base_url 与 backupUrl/backup_url 中的 http 地址；`e4.l.q` 仅把列表置为只读
     * （_smali/e4/l.smali:L14188-L14208，不排序、不去重），随后 `p3.n.j0` 经 LinkedHashSet 去重并
     * 保序转 List（libs/p3/AbstractC1306n.java:L128-L131、L97-L111、L206-L209）。
     * 优先选不含 `mirrorcosov`/`mcdn.bilivideo` 的地址，否则取首个（`p3.n.m0`=get(0)，
     * libs/p3/AbstractC1306n.java:L285-L291）。
     *
     * 依据：_smali/com/liuli/music/data/source/BilibiliSource.smali:L1469-L1647
     * （e4.l.x L1472、e4.l.q L1580、p3.n.j0 L1584、p3.n.m0 L1639）；
     * Java 反编译见 app/src/main/java/com/liuli/music/data/source/BilibiliSource.java:L284-L331。
     */
    private fun pickStreamUrl(stream: JsonElement): String? {
        val urls = mutableListOf<String>()
        s(stream, "baseUrl")?.let { urls.add(it) }
        s(stream, "base_url")?.let { urls.add(it) }
        val backup = a(stream, "backupUrl") ?: a(stream, "backup_url")
        backup?.forEach { el ->
            val primitive = el as? JsonPrimitive ?: return@forEach
            val u = primitive.content
            if (u != null && u.startsWith("http")) {
                urls.add(u)
            }
        }
        // e4.l.q 为只读冻结（非排序），p3.n.j0 = LinkedHashSet 去重保序；故用 distinct() 而非 sorted()。
        val ordered = urls.distinct()
        if (ordered.isEmpty()) return null
        return ordered.firstOrNull { !it.contains("mirrorcosov") && !it.contains("mcdn.bilivideo") }
            ?: ordered.first()
    }

    /** resolveUrl 候选流（原内嵌类 `BilibiliSource$resolveUrl$Cand`）。 */
    data class Cand(
        val url: String,
        val ext: String,
        val q: Quality,
        val id: Int,
    )

    /**
     * 解析播放地址（原 `resolveUrl`，override suspend）。
     *
     * 候选来源：dash.flac（HIRES，id 默认 30251）、dash.dolby.audio（LOSSLESS，id 默认 30250）、
     * dash.audio（按 audio id 映射 Quality，见下）；无候选时回退 durl 单段。
     *
     * 依据：_smali/com/liuli/music/data/source/BilibiliSource.smali:L2245-L3381。
     * audio id→Quality 比较链见 L2941-L3007；候选选取两阶段见 L3027-L3241。
     */
    override suspend fun resolveUrl(song: Song, quality: Quality): ResolvedUrl? {
        val cidPair = resolveCid(song) ?: return null
        val bvid = cidPair.first as String
        val cid = cidPair.second as String
        val playUrl = "https://api.bilibili.com/x/player/playurl?fnval=4048&qn=127&bvid=$bvid&cid=$cid"
        // 首次请求失败时强制刷新 Cookie 重试（原状态机 cond_118 分支）。
        val resp = try {
            http.getJson(playUrl, apiHeaders(false))
        } catch (t: Throwable) {
            http.getJson(playUrl, apiHeaders(true))
        }
        val code = i(resp, "code") ?: 0
        if (code != 0) return null
        val data = o(resp, "data") ?: return null

        val baseHeaders = mapOf(
            "Referer" to "https://www.bilibili.com/",
            "Origin" to "https://www.bilibili.com",
            "User-Agent" to BILI_UA,
        )

        val candidates = mutableListOf<Cand>()
        val dash = path(data, "dash")
        val flac = dash?.let { o(it, "flac") }
        if (flac != null) {
            val u = pickStreamUrl(flac)
            if (!u.isNullOrBlank()) {
                // 依据：BilibiliSource.smali:L2745/L2781-L2794（flac id 缺省 0x762b=30251）。
                candidates.add(Cand(u, "flac", Quality.HIRES, i(flac, "id") ?: 30251))
            }
        }
        val dolbyAudio = dash?.let { path(it, "dolby") }?.let { a(it, "audio") }
        dolbyAudio?.forEach { item ->
            val u = pickStreamUrl(item)
            if (!u.isNullOrBlank()) {
                // 依据：BilibiliSource.smali:L2816/L2871-L2884（dolby id 缺省 0x762a=30250）。
                candidates.add(Cand(u, "m4a", Quality.LOSSLESS, i(item, "id") ?: 30250))
            }
        }
        val audioList = dash?.let { a(it, "audio") }
        audioList?.forEach { item ->
            val u = pickStreamUrl(item)
            if (u.isNullOrBlank()) return@forEach
            val id = i(item, "id") ?: 30232
            // 依据：BilibiliSource.smali:L2941-L3007（const 与 if-eq 比较链，逐个取值）：
            // 30232(0x7618)→HIGH（L3006-L3007）、30280(0x7648)→EXHIGH（L2979-L2981、L3002-L3003）、
            // 30250(0x762a)→LOSSLESS（L2816、L2983、L2997-L2998）、30251(0x762b)→HIRES（L2745、L2985、L2992-L2993）、
            // 其余→STANDARD（L2987-L2989）。
            val q = when (id) {
                30251 -> Quality.HIRES
                30250 -> Quality.LOSSLESS
                30280 -> Quality.EXHIGH
                30232 -> Quality.HIGH
                else -> Quality.STANDARD
            }
            candidates.add(Cand(u, "m4a", q, id))
        }

        if (candidates.isNotEmpty()) {
            // 依据：BilibiliSource.smali:L3027-L3077（仅保留 q.rank <= 请求 rank 的候选）；
            // L3108-L3166（eligible 内按 rank*100000+id 取最大，并列时保留先出现者，等价 compareBy(rank).thenBy(id) 的 max）；
            // L3173-L3241（eligible 为空时回退全部候选并取 rank 最小，并列保序，等价 minByOrNull(rank)）。
            val eligible = candidates.filter { it.q.rank <= quality.rank }
            val best = if (eligible.isNotEmpty()) {
                eligible.maxWithOrNull(compareBy<Cand> { it.q.rank }.thenBy { it.id })
            } else {
                candidates.minByOrNull { it.q.rank }
            } ?: return null
            return ResolvedUrl(best.url, best.ext, best.q, Source.BILIBILI, false, baseHeaders)
        }

        // dash 无候选时回退 durl 单段地址。
        val durl = a(data, "durl")?.firstOrNull()
        val durlUrl = durl?.let { s(it, "url") }
        if (!durlUrl.isNullOrBlank()) {
            val ext = Text.extOf(durlUrl).ifEmpty { "mp4" }
            return ResolvedUrl(durlUrl, ext, Quality.STANDARD, Source.BILIBILI, false, baseHeaders)
        }
        return null
    }

    override suspend fun search(keyword: String, page: Int, pageSize: Int): SearchPage {
        // 依据：BilibiliSource.smali:L3491-L3497（m4.d.q(pageSize,1,25)，coerceIn 下界 1、上界 25；
        // m4.d.q 语义见 libs/m4/d.java:L702-L707）；L3515-L3525 显示 &page= 用原始 page（v1=p2）、
        // &page_size= 用夹取后的 pageSize（v2）。page 本身不做归一化。
        val clampedPageSize = pageSize.coerceIn(1, 25)
        val url =
            "https://api.bilibili.com/x/web-interface/search/type?search_type=video&keyword=" +
                Text.enc(keyword) + "&page=$page&page_size=$clampedPageSize"
        val resp = http.getJson(url, apiHeaders(false))
        val data = path(resp, "data")
        val results = data?.let { a(it, "result") } ?: emptyList()
        val songs = results.mapNotNull { item ->
            val bvid = s(item, "bvid") ?: return@mapNotNull null
            val title = Text.clean(s(item, "title") ?: "")
            if (title.isEmpty()) return@mapNotNull null
            val author = Text.clean(s(item, "author") ?: "B站UP主")
            val durationMs = parseDurationMs(s(item, "duration"))
            val cover = normalizeCover(s(item, "pic"))
            val extra = mapOf("bvid" to bvid)
            Song(
                source = Source.BILIBILI,
                id = bvid,
                title = title,
                artist = author,
                album = "",
                durationMs = durationMs,
                coverUrl = cover,
                extra = extra,
                origin = OriginTag.guess(title),
                vip = false,
            )
        }
        val total = data?.let { i(it, "numResults") } ?: songs.size
        val numPages = data?.let { i(it, "numPages") } ?: 0
        val hasMore = page < numPages && songs.isNotEmpty()
        return SearchPage(songs, total, page, hasMore)
    }

    override suspend fun cover(song: Song): String? = song.coverUrl

    override fun extractPlaylistId(url: String, html: String): String? =
        Text.firstRegex(url, "(BV[0-9A-Za-z]{8,14})")
            ?: Text.firstRegex(html, "\"bvid\"\\s*:\\s*\"(BV[0-9A-Za-z]{8,14})\"")

    override suspend fun lyric(song: Song): LyricText? = null
}
