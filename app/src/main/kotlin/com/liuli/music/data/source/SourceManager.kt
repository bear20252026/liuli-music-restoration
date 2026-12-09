/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】音源调度中心：聚合搜索、播放地址解析、歌单导入、备用源匹配
 * 【判断依据】界面文案 " 已在设置中暂停，请先到设置启用"
 * 【原始类名】com.liuli.music.data.source.SourceManager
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
import com.liuli.music.data.SettingsRepo
import com.liuli.music.data.Song
import com.liuli.music.data.Source
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withTimeoutOrNull
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.abs

/**
 * 多音源调度器（原 `SourceManager`，final class）。
 *
 * 持有 9 个平台音源（网易云 / QQ / 酷狗 / 酷我 / B站 / 咪咕 / 五音 / 千千 / 汽水），
 * 负责：搜索聚合（[search] 的 page0 并发分页）、备用源匹配（[findAlternative]）、
 * 播放地址降级解析（[resolve]）、歌词/封面缓存、分享链接导入（[importFromShare]）、
 * 以及按设置开关过滤音源（[isEnabled] / [orderedSearchSources]）。
 *
 * 协程状态机（`search$page0$1`、`findAlternative$page$1`、`resolve$*`、`importFromShare$1`、
 * `lyric$1`、`cover$1`）已按 suspend 内联还原为 `coroutineScope/async/awaitAll/withTimeoutOrNull`。
 * resolve 降档循环 label4 回边与循环内 label5 备用源补试已按 smali 定死，见 resolve KDoc 与文件末尾「还原备注」。
 */
class SourceManager(
    private val http: Http,
    private val accounts: AccountRepo,
    private val settings: SettingsRepo,
) {

    /** 播放地址缓存条目（原 `SourceManager$CachedUrl`，data class 等价）。 */
    data class CachedUrl(val url: ResolvedUrl, val time: Long)

    // ---- 9 个音源字段（原构造器内 new XxxSource(http)）----
    val netease: NeteaseSource = NeteaseSource(http)
    val qq: QQSource = QQSource(http)
    val kugou: KugouSource = KugouSource(http)
    val kuwo: KuwoSource = KuwoSource(http)
    val bilibili: BilibiliSource = BilibiliSource(http)
    val migu: MiguSource = MiguSource(http)
    val fivesing: FivesingSource = FivesingSource(http)
    val qianqian: QianqianSource = QianqianSource(http)
    val qishui: QishuiSource = QishuiSource(http)

    /** 主搜索源（原 primarySearchable，固定顺序）。 */
    private val primarySearchable: List<MusicSource> = listOf(netease, qq, kugou, kuwo)

    /** 扩展搜索源（原 extraSearchable）。 */
    private val extraSearchable: List<MusicSource> = listOf(bilibili, fivesing, qianqian, migu)

    /** 全部音源（primary + extra + 汽水）。 */
    private val all: List<MusicSource> = primarySearchable + extraSearchable + listOf(qishui)

    // ---- 四类缓存（原 ConcurrentHashMap）----
    private val urlCache = ConcurrentHashMap<String, CachedUrl>()
    private val matchCache = ConcurrentHashMap<String, Song>()
    private val lyricCache = ConcurrentHashMap<String, LyricText>()
    private val coverCache = ConcurrentHashMap<String, String>()

    // ---- 当前各歌曲实际解析出的音质（Q3.z=MutableStateFlow / Q3.Q=StateFlow，保留混淆 FQN 占位）----
    private val _resolvedQuality: Q3.T = Q3.AbstractC0448i.b(emptyMap<String, Quality>())
    val resolvedQuality: Q3.Q = Q3.B(_resolvedQuality)

    /** 分享文本中的 http(s) 链接正则（原 K3.m 包装，pattern 原样保留）。 */
    private val urlRegex = Regex("https?://[\\w\\-._~:/?#\\[\\]@!$&'()*+,;=%]+")

    // =====================================================================
    // 搜索结果原唱/翻唱标记
    // =====================================================================

    /**
     * 按归一化标题分组，为 UNKNOWN 歌曲推断 ORIGINAL/COVER（原 `markOrigins`）。
     * 组内存在 ORIGINAL 且歌手一致 → ORIGINAL；否则有歌手 → COVER；其余保持 UNKNOWN。
     */
    private fun markOrigins(songs: List<Song>): List<Song> {
        val groups = LinkedHashMap<String, MutableList<Song>>()
        for (song in songs) {
            val key = Text.normTitle(song.title)
            groups.getOrPut(key) { mutableListOf() }.add(song)
        }
        val result = ArrayList<Song>(songs.size)
        for (song in songs) {
            var updated = song
            if (song.origin == OriginTag.UNKNOWN) {
                val group = groups[Text.normTitle(song.title)] ?: emptyList()
                // 组内第一个 ORIGINAL
                val original = group.firstOrNull { it.origin == OriginTag.ORIGINAL }
                var artist: String? = original?.firstArtist
                if (original == null || artist == null) {
                    // 回退：组内第一个 UNKNOWN 的歌手
                    val unknown = group.firstOrNull { it.origin == OriginTag.UNKNOWN }
                    artist = unknown?.firstArtist
                }
                if (group.size >= 2 || original != null) {
                    if (artist != null && sameArtist(song.firstArtist, artist)) {
                        updated = song.copy(origin = OriginTag.ORIGINAL)
                    } else if (artist != null) {
                        updated = song.copy(origin = OriginTag.COVER)
                    }
                }
            }
            result.add(updated)
        }
        return result
    }

    /** CAS 提交某歌曲的解析音质（原 `publishQuality`，do-while compareAndSet）。 */
    private fun publishQuality(key: String, quality: Quality) {
        while (true) {
            val current = _resolvedQuality.getValue() as Map<String, Quality>
            if (current[key] == quality) return
            val next = current + (key to quality)
            if (_resolvedQuality.k(current, next)) return
        }
    }

    /** 歌手名归一化后是否相同/互相包含（原 `sameArtist`，小写 ROOT、去空格）。 */
    private fun sameArtist(a: String?, b: String?): Boolean {
        if (a == null || b == null) return false
        val x = a.lowercase(java.util.Locale.ROOT).replace(" ", "")
        val y = b.lowercase(java.util.Locale.ROOT).replace(" ", "")
        return x.isNotEmpty() && y.isNotEmpty() && (x == y || y.contains(x) || x.contains(y))
    }

    /** 候选歌曲与目标歌曲的匹配评分（原 `score`）。 */
    private fun score(target: Song, candidate: Song): Double {
        val nt = Text.normTitle(target.title)
        val nc = Text.normTitle(candidate.title)
        var s = 0.0
        if (nt == nc) {
            s += 3.0
        } else if (nt.isNotEmpty() && (nc.contains(nt) || nt.contains(nc))) {
            s += 1.5
        }
        if (sameArtist(target.firstArtist, candidate.firstArtist)) s += 2.0
        if (target.durationMs > 0 && candidate.durationMs > 0 &&
            abs(target.durationMs - candidate.durationMs) < 5000L
        ) {
            s += 1.0
        }
        if (candidate.origin == OriginTag.UNKNOWN || candidate.origin == OriginTag.ORIGINAL) s += 0.5
        return if (candidate.vip) s - 0.5 else s
    }

    // =====================================================================
    // 封面
    // =====================================================================

    fun cachedCover(key: String): String? = coverCache[key]

    /** 取歌曲封面：优先歌曲自带 → 缓存 → 所属音源 cover（异常吞掉），非空写缓存（原 `cover`）。 */
    suspend fun cover(song: Song): String? {
        song.coverUrl?.takeIf { it.isNotBlank() }?.let {
            coverCache[song.key] = it
            return it
        }
        coverCache[song.key]?.let { return it }
        val source = of(song.source) ?: return null
        val result = try {
            source.cover(song)
        } catch (t: Throwable) {
            null
        }
        val cover = result?.takeIf { it.isNotBlank() }
        if (cover != null) coverCache[song.key] = cover
        return cover
    }

    // =====================================================================
    // 备用源匹配
    // =====================================================================

    /**
     * 在已登录且启用的音源 + 硬编码 8 源中搜索同名歌曲，取评分最高且 ≥5.0 的候选并缓存（原 `findAlternative`）。
     * 每个源搜索带 3800ms 超时，单源异常/超时返回 null 不影响其他源。
     */
    suspend fun findAlternative(song: Song): Song? {
        matchCache[song.key]?.let { return it }
        val keyword = (
            song.title.replace(Regex("[(（].*?[)）]"), "").trim() +
                " " + song.firstArtist
            ).trim()

        val loggedEnabled = accounts.getValue().loggedSources()
            .filter { isEnabled(it) }
            .mapNotNull { of(it) }
        val hardcoded = listOf(
            kuwo, fivesing, qianqian, bilibili, migu, qq, kugou, netease,
        ).filter { isEnabled(it.source) }

        val candidates = (loggedEnabled + hardcoded)
            .distinctBy { it.source }
            .filter { it.source != song.source }

        for (source in candidates) {
            val page = try {
                withTimeoutOrNull(3800L) {
                    runCatching { source.search(keyword, 1, 6) }.getOrNull()
                }
            } catch (t: Throwable) {
                null
            }
            if (page == null) continue
            var best: Song? = null
            var bestScore = Double.NEGATIVE_INFINITY
            for (candidate in page.songs) {
                val s = score(song, candidate)
                if (best == null || s > bestScore) {
                    best = candidate
                    bestScore = s
                }
            }
            if (best != null && score(song, best) >= 5.0) {
                matchCache[song.key] = best
                return best
            }
        }
        return null
    }

    // =====================================================================
    // 缓存失效 / 开关 / 音源查找 / 排序
    // =====================================================================

    /** 失效某歌曲的全部播放地址缓存与已解析音质（原 `invalidate`，按 key 前缀匹配）。 */
    fun invalidate(song: Song) {
        val prefix = song.key
        urlCache.keys.removeIf { it.startsWith(prefix) }
        while (true) {
            val current = _resolvedQuality.getValue() as Map<String, Quality>
            val mutable = current.toMutableMap()
            mutable.remove(song.key)
            val next: Map<String, Quality> = when {
                mutable.isEmpty() -> emptyMap()
                // smali invalidate：size==1 走 p3.B.N(map)（libs/p3/AbstractC1288B.java L111-L117），
                // 取唯一 Map.Entry 的 getKey()/getValue() 构造 Collections.singletonMap(key,value)；
                // 即 entry 键值对，而非 Pair.first/second，故用 mapOf(key to value) 等价还原。
                mutable.size == 1 -> {
                    val only = mutable.entries.first()
                    mapOf(only.key to only.value)
                }
                else -> mutable
            }
            if (_resolvedQuality.k(current, next)) break
        }
    }

    fun isEnabled(source: Source): Boolean = settings.getValue().isSourceEnabled(source)

    fun of(source: Source): MusicSource? = all.firstOrNull { it.source == source }

    /**
     * 有序搜索源：主源 + 扩展源中启用者；若全部被禁用则回退为未过滤的主+扩展；
     * 已登录音源排在前，未登录排在后（原 `orderedSearchSources`）。
     */
    fun orderedSearchSources(): List<MusicSource> {
        val loggedSet = accounts.getValue().loggedSources().toSet()
        val base = (primarySearchable + extraSearchable)
            .filter { isEnabled(it.source) }
            .ifEmpty { primarySearchable + extraSearchable }
        val logged = base.filter { it.source in loggedSet }
        val other = base.filter { it.source !in loggedSet }
        return logged + other
    }

    // =====================================================================
    // 分享链接导入
    // =====================================================================

    /**
     * 从分享文本中提取链接并交给对应音源解析为歌单（原 `importFromShare`）。
     * 汽水音乐特殊：链接为 http 时先尝试 [QishuiSource.parseSharePage]，否则走 playlist。
     *
     * 依据：_smali/com/liuli/music/data/source/SourceManager.smali importFromShare L2093-L2274。
     * resolvePage 返回 `o3.j`：first(n)=最终 URL（response.request.url，L2159）、second(o)=HTML（L2163）；
     * 异常时合成 `Pair(原 url, "")` 继续（L2148-L2156）；初始 source 为空时用最终 URL 重扫 all（L2183-L2205）；
     * extractPlaylistId 先传最终 URL+html、再传原 URL+html（L2209-L2217）；
     * 汽水 playlistId 以 http 开头时先 parseSharePage(html)，为空再 playlist(playlistId)（L2240-L2274）。
     */
    suspend fun importFromShare(text: String): ImportedPlaylist {
        val url = urlRegex.find(text)?.value
            ?: throw IllegalStateException("没有在文本里找到链接")

        var source: MusicSource? = all.firstOrNull { it.owns(url) }
        var resolvedUrl = url
        var html = ""
        try {
            // resolvePage 返回 Pair<最终URL, HTML>：first 为重定向后实际请求 URL，second 为响应体。
            val page = http.resolvePage(url)
            resolvedUrl = page.first
            html = page.second
        } catch (t: Throwable) {
            // 原字节码异常分支合成 Pair(原 url, "")，继续用原 url 与空 html 走后续匹配。
            resolvedUrl = url
            html = ""
        }
        if (source == null) {
            source = all.firstOrNull { it.owns(resolvedUrl) }
        }
        if (source == null) throw IllegalStateException("暂不支持这个平台的链接")

        var playlistId = source.extractPlaylistId(resolvedUrl, html)
        if (playlistId == null) {
            playlistId = source.extractPlaylistId(url, html)
        }
        if (playlistId == null) {
            throw IllegalStateException("没有在链接里找到歌单信息（${source.source.label}）")
        }

        return if (source is QishuiSource) {
            if (playlistId.startsWith("http")) {
                source.parseSharePage(html) ?: source.playlist(playlistId)
            } else {
                source.playlist(playlistId)
            }
        } else {
            source.playlist(playlistId)
        }
    }

    // =====================================================================
    // 歌词
    // =====================================================================

    /** 取歌词：本源优先，缺失则 findAlternative 后取备用源歌词；非空才写缓存（原 `lyric`）。 */
    suspend fun lyric(song: Song): LyricText? {
        lyricCache[song.key]?.let { return it }
        var result: LyricText? = of(song.source)?.let { source ->
            try {
                source.lyric(song)
            } catch (t: Throwable) {
                null
            }
        }
        if (result == null || result.lrc.isNullOrBlank()) {
            val alt = findAlternative(song)
            if (alt != null) {
                result = of(alt.source)?.let { altSource ->
                    try {
                        altSource.lyric(alt)
                    } catch (t: Throwable) {
                        null
                    }
                }
            }
        }
        if (result != null && !result.lrc.isNullOrBlank()) {
            lyricCache[song.key] = result
        }
        return result
    }

    // =====================================================================
    // 播放地址解析（降级链）
    // =====================================================================

    /**
     * 解析播放地址（原 `resolve`，8 分钟缓存）。
     * 降级链（按 smali 控制流定死，_smali/com/liuli/music/data/source/SourceManager.smali resolve L3082-L4191）：
     * 本源同音质（非试听）→ findAlternative → 备用源同音质 → 高于标准档时按降序逐档降质；
     * 降档循环内每一档先以本源对原始 song 降档（label4），失败且存在备用 song 时再以备用源对备用 song
     * 以同一 lower 补试一次（label5）；首个非试听结果即 break，成功写缓存并发布音质。
     *
     * 5 个挂起点（续体类 SourceManager$resolve$1 的 `l={0xcd,0xd0,0xd2,0xd6,0xd8}` 即原 Kotlin 行 205/208/210/214/216）：
     * 本源 resolveUrl（L3481，state label 1）、findAlternative（L3613，label 2）、alt 同档 resolveUrl（L3678，label 3）、
     * 降档循环 resolveUrl（label4，L3888，label 4）、循环内备用源补试 resolveUrl（label5，L4006，label 5）。
     *
     * label4（降档循环回边）结构：循环顶 `:cond_260`（L3847）先 `Iterator.hasNext`（L3848/L3852，无下一元素落 `:cond_31e` L4154 退出），
     * 取 lower 后经本源空值守卫 `if-eqz v10,:cond_29a`（L3862）调用 L3888；结果经 getTrial 过滤后到 `:goto_31c`（L4151），
     * 回边指令 `if-eqz v0,:cond_260`（L4152）：v0==null 回循环顶取下一档，v0 非空则顺序落入 `:cond_31e`（L4154）退出。
     * 即 Kotlin `for (lower in lowerQualities) { …; if (resolved != null) break }`。
     *
     * label5（循环内兜底，非循环后）结构：label4 结果处理完到 `:goto_2b0`（L3962），两条守卫
     * `if-nez v0,:cond_318`（L3963，label4 已成功则跳过）与 `if-eqz v6,:cond_318`（L3965，备用 song v6 为空则跳过）；
     * 落空进入 label5 块：`v0 = of(v6.getSource())`（L3968-L3972，空则 `:cond_2f2` L4075 跳过），
     * 调用 L4006 `resolveUrl(v0=备用源, v6=备用 song, v3=当前 lower)`。故 label5 位于降档循环**体内**、每档至多一次，
     * 调用次数 = 「label4 失败且 alt 非空且 of(alt.source) 非空」的迭代数（运行期动态）；循环结束后（L4154-L4190）
     * 只有缓存写回（L4167-L4177）与 publishQuality（L4187），**没有**任何 resolveUrl 调用。
     *
     * 寄存器来源（经 L$0..L$7 槽位存取配对核实）：label4 接收器 v10=本源 MusicSource（call#1 的 of(song.source)，
     * 跨 call#3 经 L$3 保留）、歌曲 v14=原始 song（p1）、音质 v2=当前 lower；label5 歌曲 v6=findAlternative 得到的 alt song、
     * 接收器 v0=of(alt.source)、音质 v3=当前 lower（goto_294 L3919-L3924 交换后）。
     *
     * 降档列表：Quality.getEntries()（L3778）经 `p3.n.A0` 配合 `resolve$$inlined$sortedByDescending$1`
     * （compare 反向比较 rank，L3782-L3786）做 sortedByDescending，再过滤 `rank < 请求档`（L3821 `if-ge` 跳过）；
     * 仅当请求档 rank>STANDARD.rank 才进入降档（L3764 `if-nez v0` 与 L3776 `if-le v9,v7` 双守卫）。
     *
     * 旁证与排除项：resolve 方法体内**无 packed/sparse-switch**（状态机 resume 分发是方法头 L3147-L3157 的 if 链，
     * label 0..5 分别落 cond_103/cond_d8/cond_b7/cond_93/cond_69/L3106 块）；体内无 m4.d.q/K3.o 等可把守卫退化为常量的库调用，
     * 分支均为运行期 rank 比较与 resolveUrl 结果空/试听判断。调用方 DownloadRepo.kt:258（task.quality）与
     * j3/z.java:57（f10521q）均传动态档位、且不在音质循环内调用，故 label4 回边在真实执行中可达，不能按调用方写死。
     * Java 反编译 SourceManager.java L675-L680 仍为 “Method dump skipped”（831 条指令），jadx 报
     * “Unsupported multi-entry loop pattern (BACK_EDGE)” 系 label5 结果处理链（goto_2df/goto_2fa/goto_300）多入口所致，仅作旁证。
     */
    suspend fun resolve(song: Song, quality: Quality): ResolvedUrl? {
        val cacheKey = "${song.key}|${quality.name}"
        urlCache[cacheKey]?.let { cached ->
            if (System.currentTimeMillis() - cached.time < CACHE_TTL_MS) {
                publishQuality(song.key, cached.url.quality)
                return cached.url
            }
        }

        // 本源音源（smali cond_142 L3477-L3481：of(song.source)；为 null 时本源 resolveUrl 跳过）。
        val originalSource = of(song.source)

        var resolved: ResolvedUrl? = try {
            originalSource?.resolveUrl(song, quality)
        } catch (t: Throwable) {
            null
        }?.takeIf { !it.trial }

        if (resolved == null) {
            val alt = findAlternative(song)
            val altSource = alt?.let { of(it.source) }

            // 备用源同音质（smali call#3 L3678；仅 alt 与 altSource 均非空时调用）。
            if (alt != null && altSource != null) {
                resolved = try {
                    altSource.resolveUrl(alt, quality)
                } catch (t: Throwable) {
                    null
                }?.takeIf { !it.trial }
            }

            // 降档循环：smali cond_215 L3762-L3776 守卫 resolved==null 且 quality.rank>STANDARD.rank；
            // 列表为 Quality.getEntries() 经 sortedByDescending(rank)（L3778-L3786）后过滤 rank<请求档（L3821）。
            if (resolved == null && quality.rank > Quality.STANDARD.rank) {
                val lowerQualities = Quality.values()
                    .sortedByDescending { it.rank }
                    .filter { it.rank < quality.rank }
                for (lower in lowerQualities) {
                    // label4（smali L3888）：本源 + 原始 song 降档到 lower。
                    // 回边 :goto_31c L4151 `if-eqz v0,:cond_260` L4152：v0==null 回循环顶取下一档，非空落 :cond_31e L4154 退出。
                    resolved = try {
                        originalSource?.resolveUrl(song, lower)
                    } catch (t: Throwable) {
                        null
                    }?.takeIf { !it.trial }

                    // label5（smali L4006）：label4 失败（:goto_2b0 L3962 `if-nez v0,:cond_318` L3963）
                    // 且备用 song 非空（`if-eqz v6,:cond_318` L3965）时，在同一轮循环内用备用源对备用 song
                    // 以同一 lower 再试一次；receiver=of(alt.source)（L3968-L3976），quality=当前 lower（v3）。
                    // 每轮至多一次；循环结束后 L4154-L4190 仅缓存写回与 publishQuality，无额外 resolveUrl。
                    if (resolved == null && alt != null) {
                        resolved = try {
                            altSource?.resolveUrl(alt, lower)
                        } catch (t: Throwable) {
                            null
                        }?.takeIf { !it.trial }
                    }

                    if (resolved != null) break
                }
            }
        }

        if (resolved != null) {
            urlCache[cacheKey] = CachedUrl(resolved, System.currentTimeMillis())
            publishQuality(song.key, resolved.quality)
        }
        return resolved
    }

    // =====================================================================
    // 搜索聚合
    // =====================================================================

    /**
     * 搜索入口（原 `search`）。指定 [source] 时走单源（未启用抛错）；为 null 时走 [searchPage0] 聚合。
     * 结果统一经 [markOrigins] 标记，并按原 `copy$default(mask=14)` 把 total/page/hasMore 置默认 0/0/false。
     */
    suspend fun search(keyword: String, source: Source?, page: Int, pageSize: Int): SearchPage {
        val result = if (source != null) {
            if (!isEnabled(source)) {
                throw IllegalStateException("${source.label} 已在设置中暂停，请先到设置启用")
            }
            val target = of(source) ?: error("未找到音源：$source")
            target.search(keyword, page, pageSize)
        } else {
            searchPage0(keyword, page, pageSize)
        }
        val marked = markOrigins(result.songs)
        return SearchPage(songs = marked, total = 0, page = 0, hasMore = false)
    }

    /**
     * 多源并发分页聚合（原 `SourceManager$search$page0$1`）。
     *
     * 策略 A（已登录主源非空）：主源 6500ms、扩展源 3800ms 并发；主源每源配额
     * `coerceIn(ceil(share/primary.size),8,pageSize)`，扩展源每源 6（>2 个时）或 3；
     * 结果按 主源→扩展源→不足补主源 三次 [interleaveInto] 轮询去重。
     * 策略 B（无已登录主源）：主/扩展启用源均参与，配额 `coerceIn(ceil(pageSize/totalSources),…)`，
     * 单次 [interleaveInto] 轮询。
     */
    private suspend fun searchPage0(keyword: String, page: Int, pageSize: Int): SearchPage =
        coroutineScope {
            val loggedSet = accounts.getValue().loggedSources().toSet()
            val ordered = orderedSearchSources()
            val primary = ordered.filter { it.source in loggedSet }
            val extra = ordered.filter { it.source !in loggedSet }

            if (primary.isNotEmpty()) {
                // ---- 策略 A ----
                val share = if (extra.isEmpty()) pageSize else maxOf(10, pageSize * 65 / 100)
                val primaryEach = ((share + primary.size - 1) / primary.size).coerceIn(8, pageSize)
                val extraEach = if (extra.size > 2) 6 else 3

                val primaryJobs = primary.map { src ->
                    async {
                        withTimeoutOrNull(6500L) {
                            runCatching { src.search(keyword, page, primaryEach) }.getOrNull()
                        }
                    }
                }
                val extraJobs = extra.map { src ->
                    async {
                        withTimeoutOrNull(3800L) {
                            runCatching { src.search(keyword, page, extraEach) }.getOrNull()
                        }
                    }
                }
                val primaryResults = primaryJobs.awaitAll()
                val extraResults = extraJobs.awaitAll()
                val allResults = primaryResults + extraResults
                if (allResults.isEmpty()) {
                    throw IllegalStateException("所有已启用平台都没有响应，请检查网络")
                }

                val seen = HashSet<String>()
                val merged = ArrayList<Song>(pageSize + 4)
                interleaveInto(seen, merged, primaryResults, pageSize)
                interleaveInto(seen, merged, extraResults, pageSize)
                if (merged.size < pageSize) {
                    interleaveInto(seen, merged, primaryResults, pageSize)
                }
                val total = allResults.sumOf { it?.total ?: 0 }
                val hasMore = allResults.any { it?.hasMore == true }
                SearchPage(merged, total, page, hasMore)
            } else {
                // ---- 策略 B ----
                val primaryEnabled = primarySearchable.filter { isEnabled(it.source) }
                val extraEnabled = extraSearchable.filter { isEnabled(it.source) }
                val totalSources = maxOf(1, primaryEnabled.size + extraEnabled.size)
                val primaryEach = ((pageSize + totalSources - 1) / totalSources).coerceIn(5, pageSize)
                val extraEach = ((pageSize + totalSources - 1) / totalSources).coerceIn(3, pageSize)

                val primaryJobs = primaryEnabled.map { src ->
                    async {
                        withTimeoutOrNull(6500L) {
                            runCatching { src.search(keyword, page, primaryEach) }.getOrNull()
                        }
                    }
                }
                val extraJobs = extraEnabled.map { src ->
                    async {
                        withTimeoutOrNull(3800L) {
                            runCatching { src.search(keyword, page, extraEach) }.getOrNull()
                        }
                    }
                }
                val primaryResults = primaryJobs.awaitAll()
                val extraResults = extraJobs.awaitAll()
                val allResults = primaryResults + extraResults
                if (allResults.isEmpty()) {
                    throw IllegalStateException("所有已启用平台都没有响应，请检查网络")
                }

                val seen = HashSet<String>()
                val merged = ArrayList<Song>(pageSize)
                interleaveInto(seen, merged, allResults, pageSize)
                val total = allResults.sumOf { it?.total ?: 0 }
                val hasMore = allResults.any { it?.hasMore == true }
                SearchPage(merged, total, page, hasMore)
            }
        }

    /**
     * 按列表下标轮询把各页歌曲交错并入 [out]，按 [Song.key] 去重，达到 [cap] 即停（原静态 `interleaveInto`）。
     */
    private fun interleaveInto(
        seen: HashSet<String>,
        out: MutableList<Song>,
        pages: List<SearchPage?>,
        cap: Int,
    ) {
        val songLists = pages.map { it?.songs ?: emptyList() }
        val maxLen = songLists.maxOfOrNull { it.size } ?: 0
        for (i in 0 until maxLen) {
            for (list in songLists) {
                val song = list.getOrNull(i)
                if (song != null && seen.add(song.key)) {
                    out.add(song)
                    if (out.size >= cap) return
                }
            }
        }
    }

    companion object {
        /** 播放地址缓存有效期：8 分钟（原 480000ms）。 */
        private const val CACHE_TTL_MS = 480_000L
    }
}

/*
 * 还原备注（SourceManager，原遗留清单 5 项；第 1、3 项对应上文行内待办，现已处置）
 * 1. resolve 的 5 个 suspend 标签（本源 resolveUrl L3481 → findAlternative L3613 → alt 源同音质 L3678 →
 *    降档循环 label4 L3888 → 循环内 label5 备用源同档补试 L4006）已全部按 smali 定死：
 *    label4 回边 :goto_31c(L4151) `if-eqz v0,:cond_260`(L4152)，v0==null 回循环顶 cond_260(L3847)、非空落 cond_31e(L4154) 退出；
 *    label5 位于降档循环体内、每档至多一次（:goto_2b0 L3962 守卫 L3963/L3965，call#5 L4006），循环后无 resolveUrl。
 *    证据：SourceManager.smali L3762-L3830（降档列表/守卫）、L3847-L4157（循环体与回边）、L3962-L4006（label5）、L4154-L4190（收尾）；
 *    SourceManager.java L675-L680 仍为 Method dump skipped，仅作旁证。
 * 2. searchPage0 策略 A 的三次 interleaveInto（primary 满 cap → extra 满 cap → 不足再补 primary）
 *    与 total/hasMore 聚合顺序为 smali 重建；策略 A 的 share/primaryEach/extraEach 算术
 *    （65/100、向上取整、coerceIn 8/6/3）已按字节码还原，但协程调度器参数（原 N3.y.c 第 4 参）
 *    未逐一对齐为 Dispatchers，当前 async 使用默认调度器。
 * 3. importFromShare 的 Http.resolvePage Pair<最终URL, HTML> 已适配：first 取最终 URL、second 取 HTML，
 *    异常分支合成 Pair(原 url, "")；source 为空用最终 URL 重扫，汽水 parseSharePage/playlist 分支按 smali 还原
 *    （见 importFromShare KDoc，证据 SourceManager.smali L2093-L2274）。
 * 4. cover 的 suspend 状态机（`cover$1`）已按字节码内联，异常吞没（o3.l 标记）与缓存写回时机为等价重建。
 * 5. Q3.z/Q3.T/Q3.Q/Q3.B/Q3.AbstractC0448i 为 kotlinx.coroutines.flow 混淆类型（MutableStateFlow/StateFlow/
 *    只读包装/工厂），此处按 SettingsRepo 批次惯例保留 FQN 占位，待混淆库映射后替换为 kotlinx flow 类型。
 */
