/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】音源枚举：网易云/QQ/酷狗/酷我/B站/咪咕/5sing/千千/汽水/本地
 * 【判断依据】界面文案 "网易云音乐" "网易" "QQ音乐"
 * 【原始类名】com.liuli.music.data.Source
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 音源平台（原 `Source`，`@W3.e` 即 [Serializable]）。
 *
 * 原枚举含 `label` / `short` / `searchable` 三个构造参数；
 * `short` 字段因 Java 关键字被 jadx 重命名为 `f0short`，getter 为 `getShort()`，
 * Kotlin 中 `short` 非关键字，属性名保留为 [short]。合成成员已删除。
 */
@Serializable
enum class Source(
    /** 平台全称，如 "网易云音乐" */
    val label: String,
    /** 平台短名，如 "网易" */
    val short: String,
    /** 是否支持搜索 */
    val searchable: Boolean,
) {
    NETEASE("网易云音乐", "网易", true),
    QQ("QQ音乐", "QQ", true),
    KUGOU("酷狗音乐", "酷狗", true),
    KUWO("酷我音乐", "酷我", true),
    BILIBILI("B站音乐", "B站", true),
    MIGU("咪咕音乐", "咪咕", true),
    FIVESING("5sing原创", "5sing", true),
    QIANQIAN("千千音乐", "千千", true),
    QISHUI("汽水音乐", "汽水", false),
    LOCAL("本地", "本地", false),
}
