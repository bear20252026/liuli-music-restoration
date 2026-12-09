/**
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "标准" "较高" "极高"
 * 【原始类名】com.liuli.music.data.Quality
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data

import kotlinx.serialization.Serializable

/**
 * 音质档位。
 *
 * 原类为 `Enum<Quality>` + `$VALUES` / `$ENTRIES` / `values()` / `valueOf()` / `getEntries()`
 * 等编译器合成成员，此处还原为 Kotlin 枚举；`@W3.e` 对应 [Serializable]。
 */
@Serializable
enum class Quality(
    /** 界面展示名，如 "极高" */
    val label: String,
    /** 界面副标题，如 "320kbps · MP3" */
    val desc: String,
    /** 该档位默认文件后缀，用于下载命名 */
    val defaultExt: String,
    /** 档位排序值，数值越大音质越高 */
    val rank: Int,
) {
    STANDARD("标准", "128kbps · MP3", "mp3", 0),
    HIGH("较高", "192kbps · MP3", "mp3", 1),
    EXHIGH("极高", "320kbps · MP3", "mp3", 2),
    LOSSLESS("无损", "16bit · FLAC", "flac", 3),
    HIRES("Hi-Res", "24bit · FLAC", "flac", 4),
    ;

    companion object {
        /**
         * 由「码率 + 后缀」反推档位（原 `Companion.fromBitrate(long, String)`）。
         *
         * 原字节码为嵌套三元表达式：
         * `if (!equals(ext,"flac",true) || bitrate <= 1500000) { ... } else HIRES`，
         * 内层再判断 `flac/ape/wav` → LOSSLESS，否则按 300000 / 180000 阈值分档。
         */
        fun fromBitrate(bitrate: Long, ext: String): Quality = when {
            ext == "flac" && bitrate > 1_500_000L -> HIRES
            ext == "flac" || ext == "ape" || ext == "wav" -> LOSSLESS
            bitrate >= 300_000L -> EXHIGH
            bitrate >= 180_000L -> HIGH
            else -> STANDARD
        }
    }
}
