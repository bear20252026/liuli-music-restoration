/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.SettingsRepoKt
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 设置页默认播放器快捷入口（原 `SettingsRepoKt.DefaultPlayerShortcuts` 字段 +
 * `getDefaultPlayerShortcuts()` 访问器）。
 *
 * 原 `p3.AbstractC1307o.W(...)` 即 Kotlin `listOf(...)`；还原为顶层只读属性
 * `defaultPlayerShortcuts`，其 getter 名仍为 `getDefaultPlayerShortcuts()`，
 * Java 侧调用兼容。
 */
val defaultPlayerShortcuts: List<PlayerShortcut> = listOf(
    PlayerShortcut.LIKE,
    PlayerShortcut.DOWNLOAD,
    PlayerShortcut.COLLECT,
    PlayerShortcut.LYRICS_TOGGLE,
)
