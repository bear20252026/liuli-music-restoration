/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LauncherIcon
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

/**
 * 桌面图标切换器（原 `LauncherIcon`，单例 `INSTANCE`）。
 *
 * 原 `WhenMappings` 枚举 switch 映射还原为 [alias] 的 `when` 表达式；
 * `apply` 遍历别名列表，把命中当前图标包的别名置为启用（字面量 1），其余置为禁用（字面量 2），
 * 第三个参数 1 为原 `setComponentEnabledSetting` 的 flags 原样保留。
 */
object LauncherIcon {
    private const val PKG = "com.liuli.music"

    private val ALIASES = listOf(
        "aliasGlass",
        "aliasCream",
        "aliasNeon",
        "aliasMono",
        "aliasBear",
    )

    /** 图标包到 Android 别名组件名的映射（原私有 `alias(AppIconPack)`） */
    private fun alias(pack: AppIconPack): String = when (pack) {
        AppIconPack.GLASS -> "aliasGlass"
        AppIconPack.CREAM -> "aliasCream"
        AppIconPack.NEON -> "aliasNeon"
        AppIconPack.MONO -> "aliasMono"
        AppIconPack.BEAR -> "aliasBear"
    }

    /** 启用指定图标包对应的桌面别名，禁用其余别名（原 `apply(Context, AppIconPack)`） */
    fun apply(context: Context, pack: AppIconPack) {
        val packageManager: PackageManager = context.packageManager
        val targetAlias = alias(pack)
        for (aliasName in ALIASES) {
            packageManager.setComponentEnabledSetting(
                ComponentName(context, "com.liuli.music.$aliasName"),
                if (aliasName == targetAlias) 1 else 2,
                1,
            )
        }
    }
}
