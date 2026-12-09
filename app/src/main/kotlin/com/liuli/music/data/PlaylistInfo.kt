/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.PlaylistInfo
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 歌单广场条目（原 `PlaylistInfo`，`@W3.e` 即 [Serializable]）。
 *
 * 字段顺序与 `PlaylistInfo$$serializer` 描述符一致：
 * source / id / name 必填（`false`）；coverUrl 可空默认 null、playCount 默认 0L、
 * desc 默认 ""、updateText 默认 ""（均为 `true`，合成构造里的默认值）。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class PlaylistInfo(
    @SerialName("source") val source: Source,
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("coverUrl") val coverUrl: String? = null,
    @SerialName("playCount") val playCount: Long = 0L,
    @SerialName("desc") val desc: String = "",
    @SerialName("updateText") val updateText: String = "",
)
