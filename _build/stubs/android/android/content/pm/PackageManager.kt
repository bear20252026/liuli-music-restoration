// stub for android.content.pm.PackageManager（仅签名，供类型检查）
package android.content.pm

import android.content.ComponentName

abstract class PackageManager {
    abstract fun setComponentEnabledSetting(componentName: ComponentName, newState: Int, flags: Int)
}
