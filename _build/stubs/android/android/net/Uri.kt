// stub for android.net.Uri（仅签名，供类型检查）
package android.net

import java.io.File

abstract class Uri {
    abstract val scheme: String?
    abstract val path: String?

    companion object {
        fun parse(uriString: String): Uri = object : Uri() {
            override val scheme: String? = null
            override val path: String? = null
        }
        fun fromFile(file: File): Uri = object : Uri() {
            override val scheme: String? = "file"
            override val path: String? = file.absolutePath
        }
        // WD 批补：android.net.Uri.encode(String): String 为真实公开 API（URL 编码）。
        // 仅签名桩，方法体 TODO()，不返回假常量；data 层 f.kt 以 Uri.encode(targetId/playlistId) 调用。
        fun encode(s: String): String = TODO("android.net.Uri.encode 仅签名桩，无运行时实现")
    }
}
