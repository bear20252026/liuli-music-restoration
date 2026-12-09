/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "喜欢" "下载" "本地下载"
 * 【原始类名】com.liuli.music.data.PlayerShortcut
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 播放器快捷操作项（原 `PlayerShortcut`，`@W3.e` 即 [Serializable]）。
 * 原枚举含 `shortLabel` / `fullLabel` 两个构造参数；合成成员已删除。
 */
@Serializable
enum class PlayerShortcut(
    /** 快捷条短标签 */
    val shortLabel: String,
    /** 长按/详情中的完整标签 */
    val fullLabel: String,
) {
    LIKE("喜欢", "喜欢"),
    DOWNLOAD("下载", "本地下载"),
    COLLECT("收藏", "收藏到歌单"),
    LYRICS_TOGGLE("歌词", "歌词/封面"),
    SPEED("倍速", "倍速"),
    VOLUME("音量", "音量"),
    SLEEP("定时", "定时关闭"),
    EQUALIZER("均衡器", "均衡器"),
    DESKTOP_LYRICS("桌面歌词", "桌面歌词"),
    LYRIC_LOCK("歌词锁", "歌词锁定"),
    QUALITY("音质", "播放音质"),
    STYLE("样式", "播放器样式"),
    COVER_HD("封面原图", "封面原图"),
    SHARE("分享", "分享"),
}
