/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.ImportedPlaylist
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 导入歌单的中间模型（原 `ImportedPlaylist`，无 `@W3.e`、无独立 serializer，故不加 `@Serializable`）。
 *
 * 构造参数顺序：name / coverUrl / songs / source。name、songs、source 在构造里有
 * `l.f` 非空校验；coverUrl 无校验且 equals/hashCode 按可空处理，故为 `String?`。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class ImportedPlaylist(
    val name: String,
    val coverUrl: String?,
    val songs: List<Song>,
    val source: Source,
)
