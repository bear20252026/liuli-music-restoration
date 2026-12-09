/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DailyData
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 每日推荐数据（原 `DailyData`，`@W3.e` 即 [Serializable]）。
 *
 * 字段顺序与 `DailyData$$serializer` 描述符一致：date / songs / basedOn，
 * 三个字段在描述符里均为 `false`（无默认值、必填非空）；songs 为 `List<Song>`。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class DailyData(
    @SerialName("date") val date: String,
    @SerialName("songs") val songs: List<Song>,
    @SerialName("basedOn") val basedOn: String,
)
