/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "蓝鲸头像" "暖咖猫头像" "涂鸦猫头像"
 * 【原始类名】com.liuli.music.data.AppIconPack
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 应用图标包（原 `AppIconPack`，`@W3.e` 即 [Serializable]）。
 * 原枚举仅含 `label` 一个构造参数；合成的枚举数组、条目表与 values/valueOf/getEntries 已删除。
 */
@Serializable
enum class AppIconPack(
    /** 图标包界面展示名 */
    val label: String,
) {
    GLASS("蓝鲸头像"),
    CREAM("暖咖猫头像"),
    NEON("涂鸦猫头像"),
    MONO("极简留声"),
    BEAR("奶油熊头像"),
}
