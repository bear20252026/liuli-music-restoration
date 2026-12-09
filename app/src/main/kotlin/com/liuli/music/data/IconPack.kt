/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "海蓝鲸语" "暖咖手绘" "纸感晴蓝"
 * 【原始类名】com.liuli.music.data.IconPack
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 图标包风格（原 `IconPack`，`@W3.e` 即 [Serializable]）。
 * 原枚举仅含 `label` 一个构造参数；合成成员已删除。
 */
@Serializable
enum class IconPack(
    /** 图标包界面展示名 */
    val label: String,
) {
    GLASS("海蓝鲸语"),
    CREAM("暖咖手绘"),
    LINE("纸感晴蓝"),
    NEON("灰白涂鸦"),
    BEAR("奶油小熊"),
}
