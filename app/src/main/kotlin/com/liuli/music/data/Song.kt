/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌曲模型（可序列化）：源、id、标题、歌手、封面、时长、extra
 * 【原始类名】com.liuli.music.data.Song
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * 歌曲模型（原 `Song`，`@W3.e` 即 [Serializable]）。
 *
 * 字段名与顺序以序列化器描述符为准（共 10 项）：
 * source / id / title / artist / album / durationMs / coverUrl / extra / origin / vip。
 * 描述符中 `false`（无默认值）的 source/id/title/artist 为必填非空；
 * 其余 `true` 字段的默认值取自原合成构造：album=""、durationMs=0、coverUrl=null、
 * extra=空 Map、origin=[OriginTag.UNKNOWN]、vip=false。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，序列化器与 Companion 已删除。
 */
@Serializable
data class Song(
    @SerialName("source") val source: Source,
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("artist") val artist: String,
    @SerialName("album") val album: String = "",
    @SerialName("durationMs") val durationMs: Long = 0L,
    @SerialName("coverUrl") val coverUrl: String? = null,
    @SerialName("extra") val extra: Map<String, String> = emptyMap(),
    @SerialName("origin") val origin: OriginTag = OriginTag.UNKNOWN,
    @SerialName("vip") val vip: Boolean = false,
) {
    /**
     * 第一歌手（原 `getFirstArtist()`）：按 `/`、`、`、`&`、`,`、`，` 拆分后取首段并 trim。
     * 原字节码为 `o.N0(AbstractC1306n.m0(o.E0(artist, 分隔符)))`，即 split → first → trim。
     */
    val firstArtist: String
        get() = artist.split('/', '、', '&', ',', '，').first().trim()

    /** 去重键（原 `getKey()`）：`source.name:id` */
    val key: String
        get() = "${source.name}:$id"
}
