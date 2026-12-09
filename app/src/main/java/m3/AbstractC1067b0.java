/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.AbstractC1067b0
 */
package m3;

import com.liuli.music.data.HomeBlock;

/* renamed from: m3.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1067b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12285a;

    static {
        int[] iArr = new int[HomeBlock.values().length];
        try {
            iArr[HomeBlock.BANNER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[HomeBlock.ENTRIES.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[HomeBlock.DAILY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[HomeBlock.STYLES.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[HomeBlock.PLAYLISTS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[HomeBlock.TOPLISTS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f12285a = iArr;
    }
}
