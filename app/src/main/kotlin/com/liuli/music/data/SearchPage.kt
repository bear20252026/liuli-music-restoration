/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.SearchPage
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 搜索分页结果（原 `SearchPage`，无 `@W3.e`）。
 *
 * 构造参数顺序（即 component 顺序）：songs / total / page / hasMore。
 * songs 有 `l.f` 非空校验；total、page 为计数 Int，hasMore 为布尔。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class SearchPage(
    val songs: List<Song>,
    val total: Int,
    val page: Int,
    val hasMore: Boolean,
)
