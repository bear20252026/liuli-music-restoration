/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.ResolvedUrl
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 解析后的播放地址（原 `ResolvedUrl`，无 `@W3.e`）。
 *
 * 构造参数顺序：url / ext / quality / from / trial / headers。
 * url、ext、quality、from、headers 在主构造均有 `l.f` 非空校验；trial 为布尔，
 * 合成默认构造（bit 16）缺省为 false；headers 缺省为 `p3.C1315w.f13648n` 空 Map 单例。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class ResolvedUrl(
    val url: String,
    val ext: String,
    val quality: Quality,
    val from: Source,
    val trial: Boolean = false,
    val headers: Map<String, String> = emptyMap(),
)
