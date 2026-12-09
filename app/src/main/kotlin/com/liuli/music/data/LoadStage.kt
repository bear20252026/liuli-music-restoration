/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "正在翻开你的收藏夹" "正在读取上次的缓存" "正在挂上首页的小横幅"
 * 【原始类名】com.liuli.music.data.LoadStage
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 首页加载阶段提示（原 `LoadStage`，反编译时枚举修饰符被移除，按枚举还原）。
 * 原枚举仅含 `text` 一个构造参数；合成成员已删除。
 */
enum class LoadStage(
    /** 加载阶段界面提示文案 */
    val text: String,
) {
    LIBRARY("正在翻开你的收藏夹"),
    CACHE("正在读取上次的缓存"),
    BANNER("正在挂上首页的小横幅"),
    PLAYLISTS("正在挑选推荐歌单"),
    TOPLIST("正在刷新排行榜"),
    DAILY("正在为你挑每日 30 首"),
    DONE("准备好啦"),
}
