/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "黑胶唱片" "唱针 + 旋转黑胶唱片" "封面卡片"
 * 【原始类名】com.liuli.music.data.PlayerStyle
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 播放器样式（原 `PlayerStyle`，`@W3.e` 即 [Serializable]）。
 * 原枚举含 `label` / `desc` 两个构造参数；合成成员已删除。
 */
@Serializable
enum class PlayerStyle(
    /** 样式界面展示名 */
    val label: String,
    /** 样式界面副标题/描述 */
    val desc: String,
) {
    VINYL("黑胶唱片", "唱针 + 旋转黑胶唱片"),
    CARD("封面卡片", "大封面卡片，暂停时轻微收缩"),
    PULSE("律动光环", "圆形旋转封面 + 呼吸扩散光环"),
    CASSETTE("复古磁带", "半透卡带外壳 + 双卷轴同步旋转"),
    CD_CASE("透明 CD 盒", "亚克力唱片盒 + 半露光盘流光旋转"),
    WAVEFORM("律动频谱", "柔和封面卡 + 实时跳跃均衡音浪"),
    POSTER("极简画报", "画廊留白相框 + 唱片信息铭牌"),
    LYRIC("沉浸歌词", "满屏滚动歌词，封面作柔和背景"),
}
