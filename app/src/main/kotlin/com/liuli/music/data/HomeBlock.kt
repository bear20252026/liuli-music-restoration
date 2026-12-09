/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "轮播横幅" "快捷入口" "每日推荐"
 * 【原始类名】com.liuli.music.data.HomeBlock
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 首页区块类型（原 `HomeBlock extends Enum<HomeBlock>`，`@W3.e` 即 [Serializable]）。
 *
 * 原 `$VALUES` / `$ENTRIES` / `values()` / `valueOf()` / `getEntries()` 及
 * `$cachedSerializer$delegate`、`Companion.serializer()` 等编译器合成成员已删除，
 * 还原为 Kotlin 枚举；构造参数仅保留 `label`（枚举名与 ordinal 为合成参数，不保留），
 * 中文值原样迁移。
 */
@Serializable
enum class HomeBlock(
    /** 区块展示名，如 "轮播横幅" */
    val label: String,
) {
    BANNER("轮播横幅"),
    ENTRIES("快捷入口"),
    DAILY("每日推荐"),
    STYLES("风格电台"),
    PLAYLISTS("歌单广场"),
    TOPLISTS("排行榜"),
    ;
}
