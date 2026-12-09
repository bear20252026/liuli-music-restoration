/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.K
 */
package m3;

import com.liuli.music.data.DlState;

/* loaded from: classes.dex */
public abstract /* synthetic */ class K {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12025a;

    static {
        int[] iArr = new int[DlState.values().length];
        try {
            iArr[DlState.DONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[DlState.FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[DlState.RUNNING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[DlState.QUEUED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f12025a = iArr;
    }
}
