// stub for android.provider.MediaStore（仅签名，供类型检查）
package android.provider

import android.net.Uri

class MediaStore {
    object Audio {
        object Media {
            fun getContentUri(volumeName: String): Uri = Uri.parse("content://media/external/audio/media")
        }
    }
}
