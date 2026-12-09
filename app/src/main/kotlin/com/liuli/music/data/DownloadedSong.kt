/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DownloadedSong
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 已下载歌曲记录（原 `DownloadedSong`，`@W3.e` 即 [Serializable]）。
 *
 * 字段顺序与 `DownloadedSong$$serializer` 描述符一致：
 * song / uri / quality / ext / size / time 必填（`false`）；
 * lyric / tlyric 为可空字符串，默认 null（`true`，合成构造中 bit 64/128 置 null）。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
@Serializable
data class DownloadedSong(
    @SerialName("song") val song: Song,
    @SerialName("uri") val uri: String,
    @SerialName("quality") val quality: Quality,
    @SerialName("ext") val ext: String,
    @SerialName("size") val size: Long,
    @SerialName("time") val time: Long,
    @SerialName("lyric") val lyric: String? = null,
    @SerialName("tlyric") val tlyric: String? = null,
)
