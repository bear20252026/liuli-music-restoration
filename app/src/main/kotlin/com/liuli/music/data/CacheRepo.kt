/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】缓存统计与清理（歌曲/封面/整包）
 * 【原始类名】com.liuli.music.data.CacheRepo
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.Context
import java.io.File
import kotlin.jvm.JvmStatic

/**
 * 缓存仓库：统计歌曲/封面/数据三类占用，按上限自动清理。
 *
 * 四个 `suspend` 方法原被编译成 `CacheRepo$xxx$2` 状态机内部类，
 * 这里已按 `invokeSuspend` 里的真实逻辑内联回函数体（不再生成状态机文件）。
 */
class CacheRepo(
    private val context: Context,
    /**
     * 音频磁盘缓存（原 `j3.C0854a`，ExoPlayer 形态的 SimpleCache 封装）。
     * 依据：libs/j3/C0854a.java:L10-L31（`f10396b: B1.u` 为带锁 LRU，构造时在
     * `cacheDir/audio_cache` 上建 `SQLiteOpenHelper("exoplayer_internal.db")`，
     * `a(long)` 调 `f10395a.a(f10396b, 0L)` 调整容量）；
     * 由 App.java:L60 经 `ServiceLocator.f10138j = new C0854a(this, ...)` 提供，
     * App.java:L82 注入本类构造；CacheRepo.smali:L51 构造参数类型 `Lj3/a;`。
     */
    private val audioCache: j3.C0854a,
    private val home: HomeRepo,
    private val settings: SettingsRepo,
) {

    /** 封面缓存目录 */
    private val imageDir: File
        get() = File(context.cacheDir, "image_cache")

    /** 由 `CacheRepo$sizes$2` 的状态机还原 */
    suspend fun sizes(): CacheSizes {
        // 原: synchronized(audioCache.b) { audioCache.b.i } —— 取 LRU 当前占用字节数
        val audioBytes = synchronized(audioCache.f10396b) { audioCache.f10396b.f428i }
        return CacheSizes(
            audio = audioBytes,
            image = dirSize(imageDir),
            data = home.diskCacheSize(),
        )
    }

    /** 由 `CacheRepo$autoClean$2` 的状态机还原 */
    suspend fun autoClean() {
        val limit = settings.getValue().cacheLimitMb * MB
        if (sizes().total > limit) {
            // 原: ServiceLocator(N2.j).imageLoader.clear()
            clearImageCache()
            // 原字节码对 audioCache 连续两次 a(long)：先裁到 60%，再上调上限到 80%
            audioCache.a(6 * limit / 10)
            audioCache.a(8 * limit / 10)
        }
        // 清理 cacheDir 下残留的 *.tmp
        context.cacheDir.listFiles { file -> file.name.endsWith(".tmp") }?.forEach { it.delete() }
    }

    /** 由 `CacheRepo$clear$2` 的状态机还原；`keepKey` 为保留的歌曲缓存键 */
    suspend fun clear(audio: Boolean, images: Boolean, data: Boolean, keepKey: String? = null) {
        if (audio) {
            // 原: new HashSet(((HashMap) lru.c.a).keySet())
            val keys = HashSet((audioCache.f10396b.f422c.f340a as HashMap<*, *>).keys)
            for (key in keys) {
                if (key != keepKey) {
                    try {
                        audioCache.f10396b.k(key as String)
                    } catch (t: Throwable) {
                        // 原: e3.d.J(t) —— 单个条目删除失败即忽略
                    }
                }
            }
        }
        if (images) clearImageCache()
        if (data) home.clearDiskCache()
    }

    /** 按 MB 设定音频缓存上限（原 `applyLimit(int)`，内部按 80% 折算为字节） */
    fun applyLimit(limitMb: Int) {
        audioCache.a(limitMb * MB * 8 / 10)
    }

    /** 递归统计目录占用 */
    private fun dirSize(file: File): Long {
        if (!file.exists()) return 0L
        // 原为 J3.g(new J3.h(new J3.j(file), true, lambda)) 的序列链，等价于 walkTopDown
        return file.walkTopDown().filter { it.isFile }.sumOf { it.length() }
    }

    /**
     * 清空图片加载器缓存（内存 + 磁盘）。
     *
     * 原字节码把该逻辑内联在 `CacheRepo$clear$2` 的 `$images` 分支与
     * `CacheRepo$autoClean$2` 中，本方法按两处并集还原：
     * - 内存缓存：`K2.a.a(context).d`（原 `o3/g` 懒加载委托，lib_map 证据不足未替换）取值为 `N2.j`，调 `N2.j.a()` 清空；
     * - 磁盘缓存：`K2.a.a(context).c` 取值为 `T2.d`，其 `a: T2/h`、`b: T2/i` 两个组件
     *   分别调 `g()` 清空。
     * 注意：`autoClean$2` 仅清内存（CacheRepo$autoClean$2.smali:L250-L264），
     * 磁盘清理只在 `clear$2` 的 `$images` 分支（CacheRepo$clear$2.smali:L270-L314）；
     * 本统一辅助方法按 `clear$2` 超集同时清内存与磁盘。
     * 依据：_smali/com/liuli/music/data/CacheRepo$clear$2.smali:L270-L314；
     *      _smali/com/liuli/music/data/CacheRepo$autoClean$2.smali:L250-L264；
     *      _smali/K2/l.smali:L11-L13（字段 c/d 为 `Lo3/g;`）；
     *      libs/N2/j.java:L26-L31（`a()` 清内存缓存）；libs/T2/d.java:L10-L13（`a: T2/h`、`b: T2/i`）。
     */
    private fun clearImageCache() {
        val components = K2.a.a(context)
        (components.d.getValue() as? N2.j)?.a()
        (components.c.getValue() as? T2.d)?.let { disk ->
            disk.a.g()
            disk.b.g()
        }
    }

    companion object {
        /** 1 MB 的字节数 */
        const val MB: Long = 1048576L

        /**
         * 原 public static synthetic a(File)Z（CacheRepo.smali L83-L91），桥转
         * dirSize$lambda$0（smali L236-L248）= file.isFile()，即目录遍历时的 isFile 谓词。
         * data/d.kt 分派器 case0 经此调用；该谓词逻辑在 dirSize() 的 `.filter { it.isFile }` 已内联。
         */
        @JvmStatic
        fun a(file: File): Boolean = file.isFile
    }
}
