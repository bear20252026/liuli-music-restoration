/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LyricText
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 歌词原文/译文文本对（原 `LyricText`，无 `@W3.e`）。
 *
 * 构造参数顺序：lrc / tlrc。主构造对两者均无 `l.f` 非空校验，且 hashCode 对 null 做了
 * 判空处理，故二者均为可空；合成默认构造（bit 2）在缺省时把 tlrc 置 null，故
 * `tlrc` 默认 null。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class LyricText(
    val lrc: String?,
    val tlrc: String? = null,
)
