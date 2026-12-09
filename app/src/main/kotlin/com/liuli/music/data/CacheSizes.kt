/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.CacheSizes
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 缓存占用统计（原 `CacheSizes`，纯 POJO，无序列化器）。
 *
 * 字段顺序与主构造一致：audio / image / data，均为字节数；
 * 原无参构造等价于三者全为 0 的默认值。`total` 由 `getTotal()` 还原为只读属性。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class CacheSizes(
    /** 歌曲音频缓存字节数 */
    val audio: Long = 0L,
    /** 封面图片缓存字节数 */
    val image: Long = 0L,
    /** 数据/其它缓存字节数 */
    val data: Long = 0L,
) {
    /** 三类缓存合计字节数（原 `getTotal()`） */
    val total: Long
        get() = audio + image + data
}
