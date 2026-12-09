/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.AbstractC0981x
 */
package l3;

import com.liuli.music.data.OriginTag;
import com.liuli.music.data.Source;

/* renamed from: l3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0981x {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11371a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f11372b;

    static {
        int[] iArr = new int[OriginTag.values().length];
        try {
            iArr[OriginTag.ORIGINAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[OriginTag.COVER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[OriginTag.LIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f11371a = iArr;
        int[] iArr2 = new int[Source.values().length];
        try {
            iArr2[Source.NETEASE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[Source.QQ.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[Source.KUGOU.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[Source.KUWO.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[Source.BILIBILI.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[Source.MIGU.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[Source.FIVESING.ordinal()] = 7;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[Source.QIANQIAN.ordinal()] = 8;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[Source.QISHUI.ordinal()] = 9;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[Source.LOCAL.ordinal()] = 10;
        } catch (NoSuchFieldError unused13) {
        }
        f11372b = iArr2;
    }
}
