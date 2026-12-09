/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】首页数据：Banner、分类歌单、每日推荐、榜单，含分阶段刷新
 * 【原始类名】com.liuli.music.data.HomeRepo
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.Context
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import com.liuli.music.data.source.SourceManager
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.serialization.KSerializer
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer

/**
 * 首页仓储。持有 Banner / 榜单 / 分类歌单 / 每日推荐 / 热搜等 State，
 * 磁盘缓存位于 `filesDir/home_cache`。原 `loadCache$2`、`refreshDaily$2`、
 * `loadStyle$1`、`section$1` 以及 `refreshGradually$2$1~$4` 状态机均已内联；
 * [refreshGradually] 外层编排（HomeRepo.smali L1430-L2385，label 0-9）已按 smali 顺序还原。
 */
class HomeRepo(
    context: Context,
    private val sources: SourceManager,
    private val recommend: RecommendEngine
) {

    private val dir: File = File(context.filesDir, "home_cache").apply { mkdirs() }

    private val _banners: MutableState<List<Banner>> = mutableStateOf(emptyList())
    val banners: State<List<Banner>> = _banners

    private val _toplists: MutableState<List<PlaylistInfo>> = mutableStateOf(emptyList())
    val toplists: State<List<PlaylistInfo>> = _toplists

    private val _catPlaylists: MutableState<Map<String, List<PlaylistInfo>>> = mutableStateOf(emptyMap())
    val catPlaylists: State<Map<String, List<PlaylistInfo>>> = _catPlaylists

    private val _daily: MutableState<DailyData?> = mutableStateOf(null)
    val daily: State<DailyData?> = _daily

    private val _hot: MutableState<List<String>> = mutableStateOf(emptyList())
    val hotSearch: State<List<String>> = _hot

    private val _stage: MutableState<LoadStage> = mutableStateOf(LoadStage.LIBRARY)
    val stage: State<LoadStage> = _stage

    private val _ready: MutableState<Boolean> = mutableStateOf(false)
    val ready: State<Boolean> = _ready

    private val _refreshing: MutableState<String?> = mutableStateOf(null)
    val refreshing: State<String?> = _refreshing

    /**
     * 渐进刷新互斥锁。原字段类型为 Mutex 标记接口（混淆 `V3/a`，运行时实现 `V3/c`），
     * 由 Mutex 工厂（混淆 `V3/d.a()`，`new V3/c(false)`，未锁定时 owner 取 `V3/d.f7499a` 的 "NO_OWNER" 哨兵）创建，
     * 对应 `kotlinx.coroutines.sync.Mutex`；加锁/解锁见 [refreshGradually]。
     * 依据：_smali/com/liuli/music/data/HomeRepo.smali:L157（字段声明）、L366（构造器赋值）；
     * _smali/V3/d.smali:L27-L37（`a()` 工厂）；_smali/V3/c.smali:L60-L166（`d`=suspend lock）、L323-L424（`f`=unlock）。
     */
    private val refreshLock: Mutex = Mutex()

    var hadCache: Boolean = false
        private set

    private val bannerSer: KSerializer<Timed<List<Banner>>> =
        Timed.serializer(ListSerializer(Banner.serializer()))
    private val plSer: KSerializer<Timed<List<PlaylistInfo>>> =
        Timed.serializer(ListSerializer(PlaylistInfo.serializer()))
    private val dailySer: KSerializer<Timed<DailyData>> =
        Timed.serializer(DailyData.serializer())
    private val strSer: KSerializer<Timed<List<String>>> =
        Timed.serializer(ListSerializer(String.serializer()))
    private val songListSer: KSerializer<Timed<List<Song>>> =
        Timed.serializer(ListSerializer(Song.serializer()))

    // ---- 状态读取 ----

    fun markReady() {
        _ready.value = true
    }

    fun setStage(stage: LoadStage) {
        _stage.value = stage
    }

    fun today(): String = SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(Date())

    // ---- 磁盘缓存 ----

    private fun fresh(timed: Timed<*>?, maxAgeMs: Long): Boolean =
        timed != null && System.currentTimeMillis() - timed.time < maxAgeMs

    private fun <T> read(name: String, serializer: KSerializer<Timed<T>>): Timed<T>? {
        val file = File(dir, "$name.json")
        if (!file.exists()) return null
        return try {
            appJson.decodeFromString(serializer, file.readText()) as? Timed<T>
        } catch (t: Throwable) {
            null
        }
    }

    private fun <T> write(name: String, serializer: KSerializer<Timed<T>>, data: T) {
        try {
            val json = appJson.encodeToString(
                serializer,
                Timed(System.currentTimeMillis(), data)
            )
            File(dir, "$name.json").writeText(json)
        } catch (t: Throwable) {
            // 原 e3.d.J(t)：写缓存失败静默
        }
    }

    fun cachedStyle(id: String): List<Song>? = read("style_$id", songListSer)?.data

    fun clearDiskCache() {
        dir.listFiles()?.forEach { it.delete() }
    }

    fun diskCacheSize(): Long = dir.listFiles()?.sumOf { it.length() } ?: 0L

    // ---- 缓存加载 ----

    /** 原 `HomeRepo$loadCache$2.invokeSuspend` 内联：读首页各区块缓存并标记 ready。 */
    suspend fun loadCache() {
        _stage.value = LoadStage.CACHE
        read("banners", bannerSer)?.let { _banners.value = it.data }
        read("toplists", plSer)?.let { _toplists.value = it.data }

        val catMap = HashMap<String, List<PlaylistInfo>>()
        for (cat in Catalog.homeCats) {
            read("cat_$cat", plSer)?.let { catMap[cat] = it.data }
        }
        _catPlaylists.value = catMap

        read("daily", dailySer)?.let { _daily.value = it.data }
        read("hot", strSer)?.let { _hot.value = it.data }

        hadCache = _banners.value.isNotEmpty() ||
            catMap.isNotEmpty() ||
            _toplists.value.isNotEmpty()
        if (hadCache) {
            _ready.value = true
        }
    }

    // ---- 区块刷新 ----

    /** 原 `HomeRepo$section$1` 内联：进入区块时置 refreshing，结束（含异常）后复位。 */
    private suspend fun section(key: String, block: suspend () -> Unit) {
        _refreshing.value = key
        try {
            block()
        } catch (t: Throwable) {
            // 原 e3.d.J(t)：区块刷新异常被吞掉，仅复位 refreshing
        } finally {
            _refreshing.value = null
        }
    }

    /** 原 `HomeRepo$refreshDaily$2.invokeSuspend` 内联。 */
    suspend fun refreshDaily() = section("daily") {
        val dailyData = recommend.buildDaily(today())
        if (dailyData.songs.isNotEmpty()) {
            _daily.value = dailyData
            write("daily", dailySer, dailyData)
        }
    }

    /** 原 `HomeRepo$loadStyle$1` 对应的 loadStyle 主状态机（方法体 smali 完整保留）。 */
    suspend fun loadStyle(style: StyleDef, force: Boolean = false): List<Song> {
        val cacheName = "style_${style.id}"
        val cached = read(cacheName, songListSer)
        if (!force && cached != null && fresh(cached, STYLE_TTL_MS) && cached.data.isNotEmpty()) {
            return cached.data
        }
        val songs = recommend.buildStyle(style, today())
        if (songs.isNotEmpty()) {
            write(cacheName, songListSer, songs)
        }
        return songs
    }

    // ---- 渐进式刷新（四个并发子协程，原 refreshGradually$2$1~$4） ----

    private suspend fun refreshBanners() {
        val banners = sources.netease.banners()
        val valid = banners.filter { it.imageUrl.isNotBlank() }
        if (valid.isNotEmpty()) {
            _banners.value = valid
            write("banners", bannerSer, valid)
        }
    }

    private suspend fun refreshCatPlaylists(cat: String) {
        // 原状态机取返回 Pair 的 first（原 o3/j.f13145n）作为歌单列表
        @Suppress("UNCHECKED_CAST")
        val list = sources.netease.topPlaylists(cat, 0, 12).first as? List<PlaylistInfo> ?: return
        if (list.isNotEmpty()) {
            _catPlaylists.value = _catPlaylists.value + (cat to list)
            write("cat_$cat", plSer, list)
        }
    }

    private suspend fun refreshToplists() {
        val list = sources.netease.toplists()
        if (list.isNotEmpty()) {
            _toplists.value = list
            write("toplists", plSer, list)
        }
    }

    private suspend fun refreshHot() {
        val list = sources.netease.hotSearch()
        if (list.isNotEmpty()) {
            _hot.value = list
            write("hot", strSer, list)
        }
    }

    /**
     * 渐进式刷新（原 `HomeRepo.refreshGradually(Z, Continuation)`，smali 788 条指令状态机，label 0-9）。
     *
     * 依据：_smali/com/liuli/music/data/HomeRepo.smali:L1430-L2385（主方法）；
     * 四个分区挂起体 _smali/com/liuli/music/data/HomeRepo$refreshGradually$2$1.smali:L125-L259
     * （banners，原 HomeRepo.kt L126）、$2$2.smali:L132-L268（cat 歌单，原 L140）、
     * $2$3.smali:L125-L214（toplists，原 L154）、$2$4.smali:L125-L214（hot，原 L170）；
     * 锁 _smali/V3/c.smali:L60-L166（lock）/L323-L424（unlock）；delay _smali/N3/y.smali:L832（`g(J,Continuation)`）。
     *
     * smali 实测为**顺序**编排（方法内无 launch/async/coroutineScope/select，四个 `$2$1~$4`
     * 均作为 Function1（原 `B3/c`）块传给 [section] 顺序 await），并非并发 launch：
     * 1. `refreshLock.lock()`（label 1，owner=null）；
     * 2. stage=BANNER：读 `banners` 缓存，`!force` 且 6h 内新鲜则跳过，否则 `section("banners")` 拉取；
     *    实际拉取后 `delay(hadCache ? 900 : 120)`ms（缓存命中跳过则不 delay）；
     * 3. stage=PLAYLISTS：顺序遍历 [Catalog.homeCats]，读 `cat_$cat` 缓存，`!force` 且 12h 新鲜则跳过，
     *    否则 `section("cat_$cat")` 拉取；首个实际拉取的分类完成后置 `_ready=true`，每次拉取后 delay(900/120)；
     * 4. stage=TOPLIST：读 `toplists` 缓存，`!force` 且 6h 新鲜则跳过，否则 `section("toplists")`，拉取后 delay；
     * 5. 置 `_ready=true`、stage=DAILY；`force` 或本地 `daily.date != today()` 时调用 [refreshDaily]；
     * 6. 读 `hot` 缓存，1h 内新鲜则跳过（**无 force 旁路**），否则 `section("hot")`；
     * 7. stage=DONE，`refreshLock.unlock()`；异常路径（goto_2f4）同样 unlock 后重抛。
     * 各分区内部异常由 [section] 捕获吞没并复位 `_refreshing`；锁/延迟/读缓存等外层异常会 unlock 并向上抛。
     */
    suspend fun refreshGradually(force: Boolean = false) {
        refreshLock.lock()
        try {
            val interStageDelayMs = if (hadCache) DELAY_WITH_CACHE_MS else DELAY_FRESH_MS

            // 1) BANNER：缓存 6h TTL，force 强制刷新；仅在实际拉取后 delay
            _stage.value = LoadStage.BANNER
            val bannerCache = read("banners", bannerSer)
            if (force || !fresh(bannerCache, BANNER_TTL_MS)) {
                section("banners") { refreshBanners() }
                delay(interStageDelayMs)
            }

            // 2) PLAYLISTS：逐分类顺序拉取，缓存 12h TTL；首个实际拉取的分类完成即置 ready
            _stage.value = LoadStage.PLAYLISTS
            var catIndex = 0
            for (cat in Catalog.homeCats) {
                val cacheKey = "cat_$cat"
                val catCache = read(cacheKey, plSer)
                if (!force && fresh(catCache, CAT_TTL_MS)) {
                    catIndex++
                    continue
                }
                section(cacheKey) { refreshCatPlaylists(cat) }
                if (catIndex == 0) {
                    _ready.value = true
                }
                delay(interStageDelayMs)
                catIndex++
            }

            // 3) TOPLIST：缓存 6h TTL，force 强制刷新；仅在实际拉取后 delay
            _stage.value = LoadStage.TOPLIST
            val toplistCache = read("toplists", plSer)
            if (force || !fresh(toplistCache, TOPLIST_TTL_MS)) {
                section("toplists") { refreshToplists() }
                delay(interStageDelayMs)
            }

            // 4) DAILY：toplist 阶段结束即 ready；force 或当日 daily 缺失/过期才刷新
            _ready.value = true
            _stage.value = LoadStage.DAILY
            val dailyDate = _daily.value?.date
            if (force || dailyDate != today()) {
                refreshDaily()
            }

            // 5) HOT：始终按 1h TTL 判定，force 不旁路；缓存新鲜则跳过
            val hotCache = read("hot", strSer)
            if (!fresh(hotCache, HOT_TTL_MS)) {
                section("hot") { refreshHot() }
            }

            _stage.value = LoadStage.DONE
        } finally {
            refreshLock.unlock()
        }
    }

    companion object {
        private const val HOUR = 3600000L
        private const val STYLE_TTL_MS = 72_000_000L // 20 小时

        // refreshGradually 各分区缓存 TTL（smali 常量：0x1499700/0x2932e00/0x36ee80）
        private const val BANNER_TTL_MS = 21_600_000L // 6 小时
        private const val CAT_TTL_MS = 43_200_000L // 12 小时
        private const val TOPLIST_TTL_MS = 21_600_000L // 6 小时
        private const val HOT_TTL_MS = 3_600_000L // 1 小时

        // 分区拉取后的阶段间隔（smali 常量：hadCache ? 0x384 : 0x78）
        private const val DELAY_WITH_CACHE_MS = 900L
        private const val DELAY_FRESH_MS = 120L
    }
}

/*
 * 还原说明（HomeRepo）
 * 1. refreshGradually 外层编排已按 HomeRepo.smali L1430-L2385（label 0-9）还原：
 *    Mutex 加锁 → BANNER/PLAYLISTS/TOPLIST/DAILY/HOT 顺序 section + 阶段 delay → DONE 解锁。
 * 2. refreshGradually$1 为外层协程续体包装，无独立业务逻辑，已随状态机外壳删除。
 * 3. refreshCatPlaylists 中 topPlaylists 返回值按 Pair.first（原 o3/j.n）取列表，
 *    与 source/NeteaseSource.kt 的 `suspend fun topPlaylists(...): Pair<List<PlaylistInfo>, Boolean>` 一致。
 */
