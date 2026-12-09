/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "等待中" "下载中" "已完成"
 * 【原始类名】com.liuli.music.data.DlState
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 下载任务状态（原 `DlState`，反编译时枚举修饰符被移除，按枚举还原）。
 * 原枚举仅含 `label` 一个构造参数；合成成员已删除。
 */
enum class DlState(
    /** 状态界面展示名 */
    val label: String,
) {
    QUEUED("等待中"),
    RUNNING("下载中"),
    DONE("已完成"),
    FAILED("失败"),
}
