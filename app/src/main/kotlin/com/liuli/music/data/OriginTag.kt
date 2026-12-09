/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "原唱" "翻唱" "DJ/混音"
 * 【原始类名】com.liuli.music.data.OriginTag
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 歌曲来源标签（原 `OriginTag`，`@W3.e` 即 [Serializable]）。
 *
 * 原枚举含 `label` 构造参数；`Companion.guess` 依据标题正则依次判定
 * 伴奏 → DJ/混音 → Live → 翻唱，均不命中时返回 [UNKNOWN]（原逻辑不会返回 ORIGINAL）。
 * 原 `K3.m` 正则包装还原为 [Regex]，`m.a(str)` 对应 `containsMatchIn`。
 */
@Serializable
enum class OriginTag(
    /** 标签界面展示名，UNKNOWN 为空串 */
    val label: String,
) {
    UNKNOWN(""),
    ORIGINAL("原唱"),
    COVER("翻唱"),
    LIVE("Live"),
    REMIX("DJ/混音"),
    INSTRUMENTAL("伴奏"),
    ;

    companion object {
        private val cover = Regex("(?i)翻唱|翻自|\\bcover\\b|女声版|男声版|合唱版")
        private val inst = Regex("(?i)伴奏|纯音乐版|instrumental|karaoke|off vocal|消音")
        private val live = Regex("(?i)\\(live\\)|（live）|live版|现场|演唱会")
        private val remix = Regex("(?i)\\bdj\\b|remix|抖音|慢摇|加速版|0\\.8x|降调|升调|电音版")

        /** 由歌曲标题猜测来源标签（原 `Companion.guess(String)`） */
        fun guess(title: String): OriginTag = when {
            inst.containsMatchIn(title) -> INSTRUMENTAL
            remix.containsMatchIn(title) -> REMIX
            live.containsMatchIn(title) -> LIVE
            cover.containsMatchIn(title) -> COVER
            else -> UNKNOWN
        }
    }
}
