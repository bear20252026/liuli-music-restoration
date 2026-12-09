// 本目录为类型检查专用最小 stub：仅声明 data 层真正用到的 android.* 签名，不含实现。
// 签名依据 Android SDK 34 公开 API（android.content.*），仅用于无 android.jar 环境下的符号解析。
package android.content

import android.content.pm.PackageManager
import android.content.res.Resources
import android.net.Uri
import java.io.File
import java.io.OutputStream

// stub for android.content.Context（仅签名，供类型检查）
abstract class Context {
    abstract val contentResolver: ContentResolver
    abstract val filesDir: File
    abstract val cacheDir: File
    abstract val packageManager: PackageManager
    abstract val resources: Resources
    abstract val packageName: String
    abstract fun getSharedPreferences(name: String, mode: Int): SharedPreferences
    abstract fun getExternalFilesDir(type: String?): File?
    abstract fun getSystemService(name: String): Any?

    companion object {
        const val MODE_PRIVATE: Int = 0
    }
}

// stub for android.content.ContentResolver（仅签名，供类型检查）
abstract class ContentResolver {
    abstract fun delete(uri: Uri, where: String?, selectionArgs: Array<String>?): Int
    abstract fun insert(uri: Uri, values: ContentValues): Uri?
    abstract fun openOutputStream(uri: Uri): OutputStream?
}

// stub for android.content.ContentValues（仅签名，供类型检查）
class ContentValues {
    fun put(key: String, value: String?) {}
    fun put(key: String, value: Int) {}
}

// stub for android.content.SharedPreferences（仅签名，供类型检查）
interface SharedPreferences {
    fun getString(key: String, defValue: String?): String?
    fun edit(): Editor

    interface Editor {
        fun putString(key: String, value: String?): Editor
        fun apply()
    }
}

// stub for android.content.ClipboardManager（仅签名，供类型检查）
abstract class ClipboardManager {
    abstract fun setPrimaryClip(clip: ClipData)
}

// stub for android.content.ClipData（仅签名，供类型检查）
class ClipData {
    companion object {
        fun newPlainText(label: CharSequence?, text: CharSequence?): ClipData = ClipData()
    }
}

// stub for android.content.ComponentName（仅签名，供类型检查）
class ComponentName(context: Context, cls: String)
