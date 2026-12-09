/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DownloadTask
 * 【Kotlin 改写】自动
 */
package com.liuli.music.data

/**
 * 下载任务（原 `DownloadTask`，纯 POJO，无序列化器）。
 *
 * 字段顺序与主构造一致：id / song / quality / state / progress / error / result。
 * 原合成构造的默认值：state = [DlState.QUEUED]、progress = 0f、error = null、result = null；
 * id/song/quality 在原构造中有非空校验，故为必填非空。
 * `copy/componentN/equals/hashCode/toString` 由 data class 生成，已删除。
 */
data class DownloadTask(
    /** 任务唯一标识 */
    val id: String,
    /** 待下载歌曲 */
    val song: Song,
    /** 下载音质档位 */
    val quality: Quality,
    /** 下载状态，默认等待中 */
    val state: DlState = DlState.QUEUED,
    /** 下载进度 0f..1f */
    val progress: Float = 0.0f,
    /** 失败原因，成功时为 null */
    val error: String? = null,
    /** 下载结果（本地路径等），未完成时为 null */
    val result: String? = null,
)
