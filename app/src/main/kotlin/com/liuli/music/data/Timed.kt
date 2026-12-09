/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.Timed
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 带时间戳的泛型包装（原 `Timed<T>`，`@W3.e` 即 [Serializable]）。
 *
 * 字段顺序与 `Timed$$serializer` 描述符一致：time / data，二者均为 `false`（必填）。
 * 原 `Companion.serializer(typeSerial0)` 与 `Timed$$serializer` 已删除，
 * 泛型序列化器由 `@Serializable` 自动生成（`Timed.serializer(typeSerial0)`）。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class Timed<T>(
    @SerialName("time") val time: Long,
    @SerialName("data") val data: T,
)
