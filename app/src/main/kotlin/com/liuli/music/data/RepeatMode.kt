/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "列表循环" "单曲循环" "随机播放"
 * 【原始类名】com.liuli.music.data.RepeatMode
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 播放循环模式（原 `RepeatMode`，`@W3.e` 即 [Serializable]）。
 * 原枚举仅含 `label` 一个构造参数；合成成员已删除。
 */
@Serializable
enum class RepeatMode(
    /** 模式界面展示名 */
    val label: String,
) {
    LIST("列表循环"),
    ONE("单曲循环"),
    SHUFFLE("随机播放"),
}
