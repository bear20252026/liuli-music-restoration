/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.UserPlaylist
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 用户自建歌单（原 `UserPlaylist`，`@W3.e` 即 [Serializable]）。
 *
 * 字段顺序与 `UserPlaylist$$serializer` 描述符一致：
 * id / name 必填（`false`）；desc 默认 ""、coverUrl 可空默认 null、songs 默认空列表
 * （原合成构造默认值为 `p3.C1314v.f13647n` 空 List 单例）、createdAt 默认
 * `System.currentTimeMillis()`、importedFrom 默认 ""（均为 `true`）。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class UserPlaylist(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("desc") val desc: String = "",
    @SerialName("coverUrl") val coverUrl: String? = null,
    @SerialName("songs") val songs: List<Song> = emptyList(),
    @SerialName("createdAt") val createdAt: Long = System.currentTimeMillis(),
    @SerialName("importedFrom") val importedFrom: String = "",
)
