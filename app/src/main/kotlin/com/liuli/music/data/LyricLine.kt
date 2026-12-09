/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LyricLine
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 单行歌词（原 `LyricLine`，无 `@W3.e`）。
 *
 * 构造参数顺序：timeMs / text / trans。text 有 `l.f` 非空校验；trans 无校验，
 * 合成默认构造（bit 4）在缺省时传 null，故为 `String? = null`。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class LyricLine(
    val timeMs: Long,
    val text: String,
    val trans: String? = null,
)
