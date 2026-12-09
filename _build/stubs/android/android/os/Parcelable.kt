// stub for android.os.Parcelable（仅签名，供类型检查）
// 背景：classpath 未含 android.jar，生成的 Java 桩 N.C0349e0 / N.C0351f0 implements android.os.Parcelable，
// B2.M 含 Parcelable[] 字段；f.kt:112 访问 N.C0349e0 时 kotlinc 需加载该超类型，缺失即报
// "cannot access 'android.os.Parcelable' which is a supertype of 'N.C0349e0'"。
// 仅补签名，方法体不提供实现（由生成的 Java 桩以空体实现），不返回假值。
package android.os

interface Parcelable {
    interface Creator<T> {
        fun createFromParcel(source: Parcel): T
        fun newArray(size: Int): Array<T?>
    }

    fun describeContents(): Int
    fun writeToParcel(dest: Parcel, flags: Int)
}
