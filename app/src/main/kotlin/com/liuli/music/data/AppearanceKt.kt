/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.AppearanceKt
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 首页默认区块顺序（原 `AppearanceKt.DefaultHomeBlocks`，私有静态常量 + 公开 getter）。
 *
 * 顶层属性 `defaultHomeBlocks` 的 getter 名即 `getDefaultHomeBlocks()`，与原 Java 入口一致；
 * 原 `p3.AbstractC1307o.W(...)` 为 `listOf(...)`。
 */
val defaultHomeBlocks: List<HomeBlock> = listOf(
    HomeBlock.BANNER,
    HomeBlock.ENTRIES,
    HomeBlock.DAILY,
    HomeBlock.STYLES,
    HomeBlock.PLAYLISTS,
    HomeBlock.TOPLISTS,
)
