/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "玻璃一体" "悬浮卡片" "极简直条"
 * 【原始类名】com.liuli.music.data.NavStyle
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class NavStyle extends Enum<NavStyle> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ NavStyle[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String label;
    public static final NavStyle GLASS = new NavStyle("GLASS", 0, "玻璃一体");
    public static final NavStyle FLOAT = new NavStyle("FLOAT", 1, "悬浮卡片");
    public static final NavStyle MINIMAL = new NavStyle("MINIMAL", 2, "极简直条");
    public static final NavStyle PILL = new NavStyle("PILL", 3, "胶囊指示");
    public static final NavStyle RETRO = new NavStyle("RETRO", 4, "复古");
    public static final NavStyle MODERN = new NavStyle("MODERN", 5, "现代");
    public static final NavStyle TECH = new NavStyle("TECH", 6, "科技");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) NavStyle.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ NavStyle[] $values() {
        return new NavStyle[]{GLASS, FLOAT, MINIMAL, PILL, RETRO, MODERN, TECH};
    }

    static {
        NavStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(6));
    }

    private NavStyle(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.NavStyle", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static NavStyle valueOf(String str) {
        return (NavStyle) Enum.valueOf(NavStyle.class, str);
    }

    public static NavStyle[] values() {
        return (NavStyle[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
