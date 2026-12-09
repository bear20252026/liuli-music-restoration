/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.AbstractC1065a1
 */
package m3;

import com.liuli.music.data.PlayerShortcut;

/* renamed from: m3.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1065a1 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12275a;

    static {
        int[] iArr = new int[PlayerShortcut.values().length];
        try {
            iArr[PlayerShortcut.LIKE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PlayerShortcut.DOWNLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PlayerShortcut.COLLECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PlayerShortcut.LYRICS_TOGGLE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PlayerShortcut.SPEED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[PlayerShortcut.VOLUME.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[PlayerShortcut.SLEEP.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[PlayerShortcut.EQUALIZER.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[PlayerShortcut.DESKTOP_LYRICS.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[PlayerShortcut.LYRIC_LOCK.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[PlayerShortcut.QUALITY.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[PlayerShortcut.STYLE.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[PlayerShortcut.COVER_HD.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[PlayerShortcut.SHARE.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        f12275a = iArr;
    }
}
