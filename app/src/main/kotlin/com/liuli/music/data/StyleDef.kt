/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.StyleDef
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 风格定义（原 `StyleDef`，纯 POJO，无序列化器）。
 *
 * 字段顺序与主构造一致：id / name / slogan / cat / cover；
 * 前四个字符串在原构造中均有非空校验，`cover` 为资源/封面整型标识。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class StyleDef(
    /** 风格唯一标识 */
    val id: String,
    /** 风格名称 */
    val name: String,
    /** 风格标语 */
    val slogan: String,
    /** 风格分类 */
    val cat: String,
    /** 封面资源标识 */
    val cover: Int,
)
