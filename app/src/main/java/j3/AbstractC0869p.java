/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】j3.AbstractC0869p
 */
package j3;

import com.liuli.music.data.RepeatMode;

/* renamed from: j3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0869p {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10457a;

    static {
        int[] iArr = new int[RepeatMode.values().length];
        try {
            iArr[RepeatMode.LIST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RepeatMode.ONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RepeatMode.SHUFFLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f10457a = iArr;
    }
}
