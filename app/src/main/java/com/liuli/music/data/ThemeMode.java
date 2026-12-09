/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "深色琉璃" "浅色琉璃" "跟随系统"
 * 【原始类名】com.liuli.music.data.ThemeMode
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class ThemeMode extends Enum<ThemeMode> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ ThemeMode[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final ThemeMode DARK = new ThemeMode("DARK", 0, "深色琉璃");
    public static final ThemeMode LIGHT = new ThemeMode("LIGHT", 1, "浅色琉璃");
    public static final ThemeMode SYSTEM = new ThemeMode("SYSTEM", 2, "跟随系统");
    private final String label;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) ThemeMode.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ ThemeMode[] $values() {
        return new ThemeMode[]{DARK, LIGHT, SYSTEM};
    }

    static {
        ThemeMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(13));
    }

    private ThemeMode(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.ThemeMode", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static ThemeMode valueOf(String str) {
        return (ThemeMode) Enum.valueOf(ThemeMode.class, str);
    }

    public static ThemeMode[] values() {
        return (ThemeMode[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
