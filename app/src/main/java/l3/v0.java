/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.v0
 */
package l3;

import com.liuli.music.data.PlayerStyle;
import com.liuli.music.data.RepeatMode;

/* loaded from: classes.dex */
public abstract /* synthetic */ class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11361a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f11362b;

    static {
        int[] iArr = new int[PlayerStyle.values().length];
        try {
            iArr[PlayerStyle.VINYL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PlayerStyle.CARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PlayerStyle.PULSE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PlayerStyle.CASSETTE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PlayerStyle.CD_CASE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[PlayerStyle.WAVEFORM.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[PlayerStyle.POSTER.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[PlayerStyle.LYRIC.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        f11361a = iArr;
        int[] iArr2 = new int[RepeatMode.values().length];
        try {
            iArr2[RepeatMode.LIST.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[RepeatMode.ONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[RepeatMode.SHUFFLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        f11362b = iArr2;
    }
}
