/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "标准" "较高" "极高"
 * 【原始类名】com.liuli.music.data.Quality
 */
package com.liuli.music.data;

import K3.v;
import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class Quality extends Enum<Quality> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ Quality[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String defaultExt;
    private final String desc;
    private final String label;
    private final int rank;
    public static final Quality STANDARD = new Quality("STANDARD", 0, "标准", "128kbps · MP3", "mp3", 0);
    public static final Quality HIGH = new Quality("HIGH", 1, "较高", "192kbps · MP3", "mp3", 1);
    public static final Quality EXHIGH = new Quality("EXHIGH", 2, "极高", "320kbps · MP3", "mp3", 2);
    public static final Quality LOSSLESS = new Quality("LOSSLESS", 3, "无损", "16bit · FLAC", "flac", 3);
    public static final Quality HIRES = new Quality("HIRES", 4, "Hi-Res", "24bit · FLAC", "flac", 4);

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) Quality.$cachedSerializer$delegate.getValue();
        }

        public final Quality fromBitrate(long j5, String str) {
            return (!v.Z(true, str, "flac") || j5 <= 1500000) ? (v.Z(true, str, "flac") || v.Z(true, str, "ape") || v.Z(true, str, "wav")) ? Quality.LOSSLESS : j5 >= 300000 ? Quality.EXHIGH : j5 >= 180000 ? Quality.HIGH : Quality.STANDARD : Quality.HIRES;
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ Quality[] $values() {
        return new Quality[]{STANDARD, HIGH, EXHIGH, LOSSLESS, HIRES};
    }

    static {
        Quality[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(10));
    }

    private Quality(String str, int i5, String str2, String str3, String str4, int i6) {
        super(str, i5);
        this.label = str2;
        this.desc = str3;
        this.defaultExt = str4;
        this.rank = i6;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.Quality", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static Quality valueOf(String str) {
        return (Quality) Enum.valueOf(Quality.class, str);
    }

    public static Quality[] values() {
        return (Quality[]) $VALUES.clone();
    }

    public final String getDefaultExt() {
        return this.defaultExt;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getRank() {
        return this.rank;
    }
}
