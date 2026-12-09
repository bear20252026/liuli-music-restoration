/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.VisualAssets
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import com.liuli.music.R
import i3.ServiceLocator
import java.util.Locale
import kotlin.Pair

/**
 * 视觉资源工具：轮播背景、头像配对、图标资源名解析、图标包/徽章映射。
 *
 * 原类为 `public final class VisualAssets` + `public static final VisualAssets INSTANCE`
 * + 私有构造，按规范还原为 Kotlin `object`；`p3/AbstractC1307o.W(...)` 还原为 `listOf(...)`。
 * 原 `WhenMappings.$EnumSwitchMapping$0` 为枚举 switch 合成表，已删除，`appIcon` 改用 `when`。
 */
object VisualAssets {

    private val allBanners: IntArray = intArrayOf(
        R.drawable.bg_default_night,
        R.drawable.bg_default_dawn,
        R.drawable.bg_default_sakura,
        R.drawable.bg_default_bear,
    )

    /**
     * 各主题对应的头像资源配对（头像图1 + 头像图2）。
     * 依据：_smali/o3/j.smali:L2-L12；app/src/main/java/com/liuli/music/data/VisualAssets.java:L22。
     */
    val profilePairs: List<Pair<Int, Int>> = listOf(
        Pair(R.drawable.bg_profile_night_1, R.drawable.bg_profile_night_2),
        Pair(R.drawable.bg_profile_dawn_1, R.drawable.bg_profile_dawn_2),
        Pair(R.drawable.bg_profile_sakura_1, R.drawable.bg_profile_sakura_2),
        Pair(R.drawable.bg_profile_bear_1, R.drawable.bg_profile_bear_2),
        Pair(R.drawable.bg_profile_cat_1, R.drawable.bg_profile_cat_2),
    )

    /** 图标名 → drawable 资源 id 的缓存 */
    private val cache: HashMap<String, Int> = HashMap()

    /** 按图标包取启动器图标；原字节码对未覆盖枚举值抛 RuntimeException */
    fun appIcon(pack: AppIconPack): Int = when (pack) {
        AppIconPack.GLASS -> R.mipmap.ic_launcher_glass
        AppIconPack.CREAM -> R.mipmap.ic_launcher_cream
        AppIconPack.NEON -> R.mipmap.ic_launcher_neon
        AppIconPack.MONO -> R.mipmap.ic_launcher_mono
        AppIconPack.BEAR -> R.mipmap.ic_launcher_bear
        else -> throw RuntimeException()
    }

    /** 取轮播背景，下标越界（含负数）时回退到第 0 张 */
    fun background(index: Int): Int =
        if (index < 0 || index >= allBanners.size) allBanners[0] else allBanners[index]

    fun getAllBanners(): IntArray = allBanners

    /** 按主题下标取头像配对，越界时回退到第 0 对 */
    fun profilePair(index: Int): Pair<Int, Int> =
        if (index < 0 || index >= profilePairs.size) profilePairs[0] else profilePairs[index]

    /**
     * 按图标包与图标键拼接资源名 `ic_<pack>_<key>` 并解析 drawable id，结果缓存。
     * 资源不存在（getIdentifier 返回 0）时回退到 `R.drawable.ic_glass_daily`。
     */
    fun icon(pack: IconPack, key: IconKey): Int {
        val lowerPack = pack.name.lowercase(Locale.ROOT)
        val lowerKey = key.name.lowercase(Locale.ROOT)
        val resName = "ic_${lowerPack}_${lowerKey}"
        cache[resName]?.let { return it }

        // 原: Application application = ServiceLocator.f10129a; if (application == null) { l.j("app"); throw null; }
        val application = ServiceLocator.f10129a!!
        var identifier = application.resources.getIdentifier(
            resName,
            "drawable",
            application.packageName,
        )
        if (identifier == 0) {
            identifier = R.drawable.ic_glass_daily
        }
        cache[resName] = identifier
        return identifier
    }

    /** 按强调色下标映射图标包：0→GLASS、1→CREAM、2→LINE、3→NEON、4→BEAR，其余→GLASS */
    fun iconPackForAccent(index: Int): IconPack = when (index) {
        0 -> IconPack.GLASS
        1 -> IconPack.CREAM
        2 -> IconPack.LINE
        3 -> IconPack.NEON
        4 -> IconPack.BEAR
        else -> IconPack.GLASS
    }

    /**
     * 按图标包与四个布尔开关选择 Toast 徽章图。
     * 原参数名（z4/z5/z6/z7）已被 R8 混淆、无法恢复，此处保留反编译局部名，
     * 由字节码分支可知依次对应 bear / cat / whale / ragdoll 条件。
     */
    fun toastBadge(pack: IconPack, z4: Boolean, z5: Boolean, z6: Boolean, z7: Boolean): Int = when {
        z6 || pack == IconPack.GLASS -> R.drawable.ic_toast_whale
        z7 || pack == IconPack.CREAM -> R.drawable.ic_toast_ragdoll
        z5 || pack == IconPack.NEON -> R.drawable.ic_toast_cat
        z4 || pack == IconPack.BEAR -> R.drawable.ic_toast_bear
        pack == IconPack.LINE -> R.drawable.ic_line_daily
        else -> R.drawable.ic_toast_cat
    }
}
