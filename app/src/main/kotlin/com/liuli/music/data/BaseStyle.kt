/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "默认" "纯黑" "暖调"
 * 【原始类名】com.liuli.music.data.BaseStyle
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 播放器底色风格（原 `BaseStyle`，`@W3.e` 即 [Serializable]）。
 * 原枚举仅含 `label` 一个构造参数；合成成员已删除。
 */
@Serializable
enum class BaseStyle(
    /** 风格界面展示名 */
    val label: String,
) {
    DEFAULT("默认"),
    PURE_BLACK("纯黑"),
    WARM("暖调"),
    PAPER("纸白"),
    BEAR("奶油暖白"),
    CAT("灰白涂鸦"),
    WHALE("海蓝鲸语"),
    RAGDOLL("暖咖手绘"),
}
