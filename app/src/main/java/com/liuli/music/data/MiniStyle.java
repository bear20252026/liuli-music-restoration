/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "圆润条" "方形条" "悬浮条"
 * 【原始类名】com.liuli.music.data.MiniStyle
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class MiniStyle extends Enum<MiniStyle> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ MiniStyle[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String label;
    public static final MiniStyle ROUND = new MiniStyle("ROUND", 0, "圆润条");
    public static final MiniStyle RECT = new MiniStyle("RECT", 1, "方形条");
    public static final MiniStyle FLOAT = new MiniStyle("FLOAT", 2, "悬浮条");
    public static final MiniStyle COMPACT = new MiniStyle("COMPACT", 3, "紧凑条");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) MiniStyle.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ MiniStyle[] $values() {
        return new MiniStyle[]{ROUND, RECT, FLOAT, COMPACT};
    }

    static {
        MiniStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(5));
    }

    private MiniStyle(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.MiniStyle", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static MiniStyle valueOf(String str) {
        return (MiniStyle) Enum.valueOf(MiniStyle.class, str);
    }

    public static MiniStyle[] values() {
        return (MiniStyle[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
