/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "未测试"
 * 【原始类名】com.liuli.music.data.CookieAccount
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 账号 Cookie 记录（原 `CookieAccount`，`@W3.e` 即 [Serializable]）。
 *
 * 字段顺序与 `CookieAccount$$serializer` 描述符一致：
 * id / label / cookie 必填（`u4.m(..., false)`）；status 默认 "未测试"、lastTest 默认 0L
 * （`u4.m(..., true)`，合成构造里的默认值）。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class CookieAccount(
    @SerialName("id") val id: String,
    @SerialName("label") val label: String,
    @SerialName("cookie") val cookie: String,
    @SerialName("status") val status: String = "未测试",
    @SerialName("lastTest") val lastTest: Long = 0L,
)
