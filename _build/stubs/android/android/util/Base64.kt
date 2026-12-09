// stub for android.util.Base64（仅签名，供类型检查）
package android.util

class Base64 {
    companion object {
        const val NO_WRAP: Int = 2
        fun decode(str: String, flags: Int): ByteArray = ByteArray(0)
        fun encodeToString(input: ByteArray, flags: Int): String = ""
    }
}
