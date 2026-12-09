/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】推荐引擎：按收藏/风格挑选每日推荐与相似歌曲
 * 【原始类名】com.liuli.music.data.RecommendEngine
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import com.liuli.music.data.source.MusicSource
import com.liuli.music.data.source.SourceManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.random.Random
import java.util.LinkedHashMap
import java.util.Locale

/**
 * 推荐引擎。
 *
 * 已还原：
 * - [offer] / [drainInterleaved]：每日推荐的去重、过滤、按歌手限流与多列表交错合并；
 * - [sameArtist]：歌手名归一化匹配（smali `K3/v.Z(true, …)` 对应 String.equalsIgnoreCase 忽略大小写比较）；
 * - [sourceShort]：音源短名选择器（原 buildDaily$lambda$4）；
 * - 六个取数子协程（原 buildDaily$page$1~$3、buildDaily$simi$1、buildStyle$page$1、
 *   buildStyle$neteaseSongs$2），异常时回退 null；
 * - [buildDaily] 与 [buildStyle] 外层编排（主状态机分别为 2845 / 1082 条指令）。
 *
 * 依据：`_smali/com/liuli/music/data/RecommendEngine.smali`
 * - buildDaily：L522-L3773；buildStyle：L3775-L5063；
 * - 合成协程：`RecommendEngine$buildDaily$page$1/$page$2/$page$3/$simi$1`、
 *   `RecommendEngine$buildStyle$page$1/$neteaseSongs$2`。
 */
class RecommendEngine(
    private val sources: SourceManager,
    private val library: LibraryRepo,
    private val accounts: AccountRepo,
    private val settings: SettingsRepo
) {

    /** 每日推荐目标条数。 */
    companion object {
        const val TARGET = 30

        /**
         * 桥 a(Source):CharSequence → buildDaily$lambda$4（取音源短名）。
         * 依据：_smali/com/liuli/music/data/RecommendEngine.smali:L83-L91（static synthetic 桥 →
         *      buildDaily$lambda$4 L256-L268，方法体仅 `Source.getShort()` 返回 String）；
         *      调用点 d.kt:31 `RecommendEngine.a(obj as Source)`。
         * 返回类型声明为 CharSequence 以匹配 smali 描述符 `()Ljava/lang/CharSequence;`
         * （实际返回 Source.short: String，String 是 CharSequence 子类型）。
         */
        @JvmStatic
        fun a(source: Source): CharSequence = source.short
    }

    // ---- 每日推荐合并辅助（原 buildDaily$offer / buildDaily$drainInterleaved） ----

    /**
     * 候选歌曲入榜过滤：已见 key / 结果已含 / 同标题同歌手重复 / 纯音乐或 Remix /
     * 同一歌手超过 4 首均剔除；通过则写入结果并返回 true。
     * 注：原静态方法只读取 seenArtistTitle，其写入发生在未还原的调用方，此处保持忠实。
     * 依据：smali L273-L439（offer）；Java 源 RecommendEngine.java:L87-L108。
     */
    private fun offer(
        seenKeys: MutableSet<String>,
        result: LinkedHashMap<String, Song>,
        seenArtistTitle: MutableSet<String>,
        artistCount: MutableMap<String, Int>,
        song: Song
    ): Boolean {
        if (song.key in seenKeys || result.containsKey(song.key)) return false

        val titleLower = song.title.lowercase(Locale.ROOT)
        val artistLower = song.firstArtist.lowercase(Locale.ROOT)
        if ("$titleLower|$artistLower" in seenArtistTitle ||
            song.origin == OriginTag.INSTRUMENTAL ||
            song.origin == OriginTag.REMIX
        ) {
            return false
        }

        val count = artistCount[song.firstArtist] ?: 0
        if (count >= 4) return false

        artistCount[song.firstArtist] = count + 1
        result[song.key] = song
        return true
    }

    /** 多份候选列表按位置交错取歌，直到凑满 [TARGET] 条。 */
    private fun drainInterleaved(
        result: LinkedHashMap<String, Song>,
        seenKeys: MutableSet<String>,
        seenArtistTitle: MutableSet<String>,
        artistCount: MutableMap<String, Int>,
        lists: List<List<Song>>
    ) {
        val maxSize = lists.maxOfOrNull { it.size } ?: 0
        for (index in 0 until maxSize) {
            for (list in lists) {
                val song = list.getOrNull(index)
                if (song != null) {
                    offer(seenKeys, result, seenArtistTitle, artistCount, song)
                }
                if (result.size >= TARGET) return
            }
        }
    }

    /** 原 buildDaily$lambda$4：取音源短名。依据：smali L83-L91。 */
    private fun sourceShort(source: Source): CharSequence = source.short

    /**
     * 歌手名匹配：按 / 、 & , ， 分隔后逐项 trim，再与目标歌手忽略大小写比较。
     * 依据：smali L441-L518（sameArtist），其中 `K3.v.Z(true, token, artist)`
     * 对应 `String.equalsIgnoreCase`（libs/K3/v.java:L10-L13）。
     */
    private fun sameArtist(song: Song, artist: String): Boolean {
        val tokens = song.artist.split('/', '、', '&', ',', '，')
        if (tokens.isEmpty()) return false
        return tokens.any { it.trim().equals(artist, ignoreCase = true) }
    }

    // ---- 取数子协程（原各 $method$page$N / $simi$1 / $neteaseSongs$2） ----

    /** 原 buildDaily$page$1：search(term, 1, 16)，失败返回 null。 */
    private suspend fun fetchDailyPage1(src: MusicSource, term: String): SearchPage? =
        try {
            src.search(term, 1, 16)
        } catch (t: Throwable) {
            null
        }

    /** 原 buildDaily$page$2：search(term, 1, 12)，失败返回 null。 */
    private suspend fun fetchDailyPage2(src: MusicSource, term: String): SearchPage? =
        try {
            src.search(term, 1, 12)
        } catch (t: Throwable) {
            null
        }

    /** 原 buildDaily$page$3：search(term, 1, 15)，失败返回 null。 */
    private suspend fun fetchDailyPage3(src: MusicSource, term: String): SearchPage? =
        try {
            src.search(term, 1, 15)
        } catch (t: Throwable) {
            null
        }

    /** 原 buildDaily$simi$1：网易云相似歌曲（simiSongs(song.id)），失败返回 null。 */
    private suspend fun fetchSimi(song: Song): List<Song>? =
        try {
            sources.netease.simiSongs(song.id)
        } catch (t: Throwable) {
            null
        }

    /** 原 buildStyle$page$1：search(style.cat, 1, 20)，失败返回 null。 */
    private suspend fun fetchStylePage1(src: MusicSource, style: StyleDef): SearchPage? =
        try {
            src.search(style.cat, 1, 20)
        } catch (t: Throwable) {
            null
        }

    /** 原 buildStyle$neteaseSongs$2：备用源 search(cat, 1, 25).songs，失败返回 null。 */
    private suspend fun fetchStyleNeteaseSongs(fallback: MusicSource, style: StyleDef): List<Song>? =
        try {
            fallback.search(style.cat, 1, 25).songs
        } catch (t: Throwable) {
            null
        }

    // ---- 主编排 ----

    /**
     * 每日推荐（原 buildDaily，主状态机 2845 条指令）。
     *
     * 依据：`_smali/com/liuli/music/data/RecommendEngine.smali:L522-L3773`。
     *
     * 流程（label → 语义）：
     * - L1336-L1450 候选池初值：`library.tasteSeeds()` 的 key 入 seenKeys、
     *   `标题小写|首歌手小写` 入 seenArtistTitle；
     * - L1456-L1537 已登录且启用源：`accounts.loggedSources()` 经
     *   `settings.isSourceEnabled` 过滤，再 `sources.of` 映射为 MusicSource；
     * - L1568-L1607 basedOn 前缀：有已登录源时 `优先已登录(短名/…)`，否则空；
     *   标签 `热门精选`/`热门榜单`；
     * - L1620-L1969 收藏歌手：拆分 token→自分组计数→降序取前 10，
     *   `前 3 + 其余随机 3` 去重为搜索词；basedOn=`前缀 + 根据你收藏的 + 前 3 歌手`；
     * - L1971-L1993 搜索音源：已登录启用源非空用之，否则 `orderedSearchSources().take(1)`；
     * - L2021-L2272 阶段1：搜索词×音源，page$1(1,16) 经 sameArtist 过滤、shuffle 取 6，
     *   按 `enabledLoggedSources.contains(src.source)` 分 preferred/other 桶，每源 delay 180ms；
     * - L2383-L2618 阶段2：阶段1 结果中最多 4 首网易云歌曲作种子，simi$1 取相似、
     *   shuffle 取 6，按是否含 NETEASE 分桶，每首 delay 200ms；
     * - L2620-L2917 收藏为空分支：8 个兜底歌手词随机取 4，page$2(1,12) 不过滤歌手，
     *   遍历 enabledMusicSources，每源 delay 180ms；basedOn=热门标签；
     * - L2918-L2937 交错合并：preferred 桶先 drainInterleaved，不足 30 再并入 other；
     * - L2946-L3280 阶段3：仍不足 30，遍历 enabledMusicSources（跳过 NETEASE），
     *   每源随机 2 个热歌词（热歌/流行金曲/抖音热歌/治愈），page$3(1,15) 直接 offer；
     * - L3286-L3640 阶段4：仍不足 30，`Catalog.hotToplists` 三个歌单 shuffle，
     *   playlistMeta 取 id（take120→shuffle→take60），songDetails 后 offer；
     * - L3642-L3747 最终组装：已登录启用源歌曲优先（组内 shuffle），其余在后；
     *   无已登录源则整体 shuffle；返回 `DailyData(date, songs, basedOn)`。
     *
     * 并发模型：smali 中取数均为顺序循环 + `N3.y.C`(=withTimeoutOrNull) 与
     * `N3.y.g`(=delay)，未见 async/await；超时：page$1/simi/page$2=8000ms，page$3=7000ms。
     */
    suspend fun buildDaily(date: String): DailyData {
        val random = Random(date.hashCode().toLong())

        // 候选池初值：收藏歌曲的 key 与 “标题|歌手” 小写集合（L1336-L1450）
        val seeds = library.tasteSeeds()
        val seenKeys: MutableSet<String> = seeds.mapTo(HashSet()) { it.key }
        val seenArtistTitle: MutableSet<String> = seeds.mapTo(HashSet()) {
            "${it.title.lowercase(Locale.ROOT)}|${it.firstArtist.lowercase(Locale.ROOT)}"
        }

        // 已登录且在设置中启用的音源（L1456-L1537）
        val enabledLoggedSources = accounts.getValue().loggedSources()
            .filter { settings.getValue().isSourceEnabled(it) }
        val enabledMusicSources = enabledLoggedSources.mapNotNull { sources.of(it) }

        // basedOn 前缀与热门标签（L1568-L1607）
        val loggedPrefix = if (enabledLoggedSources.isNotEmpty()) {
            "优先已登录(" + enabledLoggedSources.joinToString("/") { sourceShort(it) } + ") · "
        } else {
            ""
        }
        val hotLabel = if (loggedPrefix.isNotEmpty()) loggedPrefix + "热门精选" else "热门榜单"

        val result = linkedMapOf<String, Song>()
        val artistCount = mutableMapOf<String, Int>()
        // 两个候选桶组：preferred=音源属于已登录启用源，other=其余；drain 时 preferred 先
        // （L2261-L2272、L2548-L2559、L2927-L2937）
        val preferredBuckets = mutableListOf<List<Song>>()
        val otherBuckets = mutableListOf<List<Song>>()

        var basedOn: String

        if (seeds.isNotEmpty()) {
            // 收藏歌手 token：按 / 、 & , ， 拆分、trim、去空（L1620-L1730）
            val artistTokens = seeds.flatMap { song ->
                song.artist.split('/', '、', '&', ',', '，')
                    .map { it.trim() }
                    .filter { it.isNotEmpty() }
            }
            // 自分组计数 → 降序取前 10（L1733-L1877）
            val topArtists = artistTokens.groupingBy { it }.eachCount()
                .entries.sortedByDescending { it.value }.take(10).map { it.key }
            val top3 = topArtists.take(3)
            // 前 3 直接入选，其余 7 个随机取 3，合并去重（L1919-L1969）
            val terms = (top3 + topArtists.drop(3).shuffled(random).take(3)).distinct()

            basedOn = loggedPrefix + "根据你收藏的 " + top3.joinToString("、")

            // 搜索音源：已登录启用源非空用之，否则取全局排序第一源（L1971-L1993）
            val searchSources = if (enabledMusicSources.isNotEmpty()) {
                enabledMusicSources
            } else {
                sources.orderedSearchSources().take(1)
            }

            // 阶段1：搜索词 × 音源；page$1(1,16) 经 sameArtist 过滤、shuffle 取 6（L2021-L2272）
            for (term in terms) {
                for (src in searchSources) {
                    val page = withTimeoutOrNull(8000L) { fetchDailyPage1(src, term) }
                    if (page != null) {
                        val bucket = page.songs.filter { sameArtist(it, term) }.shuffled(random).take(6)
                        if (bucket.isNotEmpty()) {
                            if (enabledLoggedSources.contains(src.source)) preferredBuckets.add(bucket)
                            else otherBuckets.add(bucket)
                        }
                    }
                    delay(180L)
                }
            }

            // 阶段2：阶段1 结果中最多 4 首网易云歌曲作种子，simi$1 取相似、shuffle 取 6（L2383-L2559）
            val neteaseSeeds = (preferredBuckets.flatten() + otherBuckets.flatten())
                .filter { it.source == Source.NETEASE }
                .shuffled(random).take(4)
            for (seed in neteaseSeeds) {
                val simi = withTimeoutOrNull(8000L) { fetchSimi(seed) }
                if (simi != null) {
                    val bucket = simi.shuffled(random).take(6)
                    if (bucket.isNotEmpty()) {
                        if (enabledLoggedSources.contains(Source.NETEASE)) preferredBuckets.add(bucket)
                        else otherBuckets.add(bucket)
                    }
                }
                delay(200L)
            }
        } else {
            // 收藏为空：8 个兜底歌手词随机取 4，page$2(1,12) 不做 sameArtist 过滤（L2620-L2826）
            val fallbackTerms = listOf(
                "邓紫棋", "毛不易", "华语流行", "周杰伦",
                "薛之谦", "林俊杰", "陈奕迅", "古风"
            ).shuffled(random).take(4)
            for (term in fallbackTerms) {
                for (src in enabledMusicSources) {
                    val page = withTimeoutOrNull(8000L) { fetchDailyPage2(src, term) }
                    if (page != null) {
                        val bucket = page.songs.shuffled(random).take(6)
                        if (bucket.isNotEmpty()) preferredBuckets.add(bucket)
                    }
                    delay(180L)
                }
            }
            basedOn = hotLabel
        }

        // 交错合并：preferred 桶先入，不足 30 再并入 other 桶（L2918-L2937）
        drainInterleaved(result, seenKeys, seenArtistTitle, artistCount, preferredBuckets)
        if (result.size < TARGET) {
            drainInterleaved(result, seenKeys, seenArtistTitle, artistCount, otherBuckets)
        }

        // 阶段3：仍不足 30，遍历 enabledMusicSources（跳过 NETEASE），每源随机 2 个热歌词，
        // page$3(1,15) 直接 offer（L2946-L3280）
        if (result.size < TARGET) {
            val hotTerms = listOf("热歌", "流行金曲", "抖音热歌", "治愈")
            for (src in enabledMusicSources) {
                if (src.source == Source.NETEASE) continue
                val terms = hotTerms.shuffled(random).take(2)
                for (term in terms) {
                    val page = withTimeoutOrNull(7000L) { fetchDailyPage3(src, term) }
                    if (page != null) {
                        for (song in page.songs.shuffled(random)) {
                            offer(seenKeys, result, seenArtistTitle, artistCount, song)
                            if (result.size >= TARGET) break
                        }
                    }
                    if (result.size >= TARGET) break
                }
                if (result.size >= TARGET) break
            }
        }

        // 阶段4：仍不足 30，Catalog.hotToplists 三个歌单 shuffle，
        // playlistMeta 取 id（take120→shuffle→take60），songDetails 后 offer（L3286-L3640）
        if (result.size < TARGET) {
            for (toplistId in Catalog.hotToplists.shuffled(random)) {
                val meta = try {
                    sources.netease.playlistMeta(toplistId)
                } catch (t: Throwable) {
                    null
                }
                val ids = meta?.second?.take(120)?.shuffled(random)?.take(60) ?: emptyList()
                val songs = try {
                    sources.netease.songDetails(ids)
                } catch (t: Throwable) {
                    null
                } ?: emptyList()
                for (song in songs) {
                    offer(seenKeys, result, seenArtistTitle, artistCount, song)
                    if (result.size >= TARGET) break
                }
                if (result.size >= TARGET) break
            }
        }

        // 最终排序：已登录启用源歌曲优先（组内 shuffle），其余在后；无已登录源则整体 shuffle（L3642-L3740）
        val ordered = if (enabledLoggedSources.isNotEmpty()) {
            val preferred = result.values.filter { it.source in enabledLoggedSources }.shuffled(random)
            val others = result.values.filter { it.source !in enabledLoggedSources }.shuffled(random)
            preferred + others
        } else {
            result.values.shuffled(random)
        }

        return DailyData(date, ordered, basedOn)
    }

    /**
     * 风格歌单推荐（原 buildStyle，主状态机 1082 条指令）。
     *
     * 依据：`_smali/com/liuli/music/data/RecommendEngine.smali:L3775-L5063`。
     *
     * 流程（label → 语义）：
     * - L4114-L4138 随机种子 = `(date + style.id).hashCode()`；
     * - L4140-L4258 已登录且启用源，剔除 NETEASE，映射为 MusicSource 列表；
     * - L4262-L4393 阶段A：每个非网易已登录源 page$1=`search(style.cat,1,20)`，
     *   超时 8000ms，songs shuffle 取 16 累加，每源 delay 150ms；
     * - L4395-L4674 阶段B（网易启用）：`topPlaylists(cat,0,6)` 取 first，shuffle 取 3；
     *   每个歌单 `playlistMeta` 取 second 歌曲 id（take60→shuffle→take20）累加，
     *   歌单间 delay 200ms；id 去重后 `songDetails` 取歌曲；
     * - L4776-L4874 阶段C（网易未启用）：`orderedSearchSources()` 中第一个非网易源，
     *   neteaseSongs$2=`search(cat,1,25).songs`，超时 7000ms；
     * - L4876-L4958 合并阶段A+C/B，按 `标题小写|首歌手小写` 去重（保留首次出现）；
     * - L4960-L5048 已登录启用源歌曲优先（组内 shuffle），其余在后，取 40 首；
     *   无已登录源则整体 shuffle 取 40。
     *
     * 注意：buildStyle 不调用 sameArtist、不经过 offer/drainInterleaved，
     * 去重仅为 title|firstArtist 的 HashSet（L4882-L4958）。
     */
    suspend fun buildStyle(style: StyleDef, date: String): List<Song> {
        val random = Random((date + style.id).hashCode().toLong())

        // 已登录且启用的音源；阶段A 剔除网易云（L4140-L4258）
        val enabledLoggedSources = accounts.getValue().loggedSources()
            .filter { settings.getValue().isSourceEnabled(it) }
        val loggedNonNeteaseSources = enabledLoggedSources
            .filter { it != Source.NETEASE }
            .mapNotNull { sources.of(it) }

        val collected = mutableListOf<Song>()

        // 阶段A：非网易已登录源 search(cat,1,20)，超时 8s，shuffle 取 16，间隔 150ms（L4262-L4393）
        for (src in loggedNonNeteaseSources) {
            val page = withTimeoutOrNull(8000L) { fetchStylePage1(src, style) }
            if (page != null) {
                collected.addAll(page.songs.shuffled(random).take(16))
            }
            delay(150L)
        }

        val extra: List<Song> = if (settings.getValue().isSourceEnabled(Source.NETEASE)) {
            // 阶段B：topPlaylists(cat,0,6) → shuffle 取 3；playlistMeta 取 id（60→shuffle→20）；songDetails（L4395-L4722）
            val playlists = try {
                sources.netease.topPlaylists(style.cat, 0, 6).first
            } catch (t: Throwable) {
                null
            } ?: emptyList()
            val picked = playlists.shuffled(random).take(3)
            val ids = mutableListOf<String>()
            for (playlist in picked) {
                val meta = try {
                    sources.netease.playlistMeta(playlist.id)
                } catch (t: Throwable) {
                    null
                }
                val playlistIds = meta?.second ?: emptyList()
                ids.addAll(playlistIds.take(60).shuffled(random).take(20))
                delay(200L)
            }
            val distinctIds = ids.distinct()
            try {
                sources.netease.songDetails(distinctIds)
            } catch (t: Throwable) {
                null
            } ?: emptyList()
        } else {
            // 阶段C：网易未启用时，取 orderedSearchSources 中第一个非网易源，search(cat,1,25)，超时 7s（L4776-L4874）
            val fallback = sources.orderedSearchSources().firstOrNull { it.source != Source.NETEASE }
            if (fallback != null) {
                withTimeoutOrNull(7000L) { fetchStyleNeteaseSongs(fallback, style) } ?: emptyList()
            } else {
                emptyList()
            }
        }

        val all = collected + extra

        // 按 标题|歌手 小写去重，保留首次出现（L4876-L4958）
        val seenTitleArtist = HashSet<String>()
        val deduped = mutableListOf<Song>()
        for (song in all) {
            val key = "${song.title.lowercase(Locale.ROOT)}|${song.firstArtist.lowercase(Locale.ROOT)}"
            if (seenTitleArtist.add(key)) deduped.add(song)
        }

        // 已登录启用源歌曲优先（组内 shuffle），其余在后；取 40（L4960-L5048）
        return if (enabledLoggedSources.isNotEmpty()) {
            val preferred = deduped.filter { it.source in enabledLoggedSources }.shuffled(random)
            val others = deduped.filter { it.source !in enabledLoggedSources }.shuffled(random)
            (preferred + others).take(40)
        } else {
            deduped.shuffled(random).take(40)
        }
    }
}

/*
 * 还原说明（RecommendEngine）
 * 1. buildDaily（2845 条指令）与 buildStyle（1082 条指令）外层编排已按 smali 逐段还原，
 *    证据行号见各方法 KDoc；合成协程 buildDaily$1 / buildStyle$1 仅为续体包装，无独立业务逻辑。
 * 2. sameArtist 以 smali `K3/v.Z(true, …)` 为准修正为忽略大小写比较（原 Kotlin 为大小写敏感 ==）。
 * 3. buildStyle 不调用 sameArtist/offer/drainInterleaved；其去重仅为 title|firstArtist HashSet，
 *    上限 40 首，按已登录启用源分区排序。
 * 4. 取数为顺序循环 + withTimeoutOrNull/delay（N3.y.C/N3.y.g），smali 中未见 async/await。
 */
