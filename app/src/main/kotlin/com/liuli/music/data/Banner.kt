/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.Banner
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 首页轮播位（原 `Banner`，`@W3.e` 即 [Serializable]）。
 *
 * 字段顺序与 `Banner$$serializer` 描述符一致：imageUrl / title / targetType / targetId；
 * 四个字段在原合成构造里都是必填（`if (15 != (i5 & 15)) throw`），因此均非空。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class Banner(
    @SerialName("imageUrl") val imageUrl: String,
    @SerialName("title") val title: String,
    @SerialName("targetType") val targetType: Int,
    @SerialName("targetId") val targetId: String,
)
