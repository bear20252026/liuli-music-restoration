/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "玻璃一体" "悬浮卡片" "极简直条"
 * 【原始类名】com.liuli.music.data.NavStyle
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 底部导航样式（原 `NavStyle`，`@W3.e` 即 [Serializable]）。
 * 原枚举仅含 `label` 一个构造参数；合成成员已删除。
 */
@Serializable
enum class NavStyle(
    /** 样式界面展示名 */
    val label: String,
) {
    GLASS("玻璃一体"),
    FLOAT("悬浮卡片"),
    MINIMAL("极简直条"),
    PILL("胶囊指示"),
    RETRO("复古"),
    MODERN("现代"),
    TECH("科技"),
}
