/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "圆润条" "方形条" "悬浮条"
 * 【原始类名】com.liuli.music.data.MiniStyle
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 迷你播放条样式（原 `MiniStyle`，`@W3.e` 即 [Serializable]）。
 * 原枚举仅含 `label` 一个构造参数；合成成员已删除。
 */
@Serializable
enum class MiniStyle(
    /** 样式界面展示名 */
    val label: String,
) {
    ROUND("圆润条"),
    RECT("方形条"),
    FLOAT("悬浮条"),
    COMPACT("紧凑条"),
}
