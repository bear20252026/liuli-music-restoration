/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "蓝鲸头像" "暖咖猫头像" "涂鸦猫头像"
 * 【原始类名】com.liuli.music.data.AppIconPack
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class AppIconPack extends Enum<AppIconPack> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ AppIconPack[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String label;
    public static final AppIconPack GLASS = new AppIconPack("GLASS", 0, "蓝鲸头像");
    public static final AppIconPack CREAM = new AppIconPack("CREAM", 1, "暖咖猫头像");
    public static final AppIconPack NEON = new AppIconPack("NEON", 2, "涂鸦猫头像");
    public static final AppIconPack MONO = new AppIconPack("MONO", 3, "极简留声");
    public static final AppIconPack BEAR = new AppIconPack("BEAR", 4, "奶油熊头像");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) AppIconPack.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ AppIconPack[] $values() {
        return new AppIconPack[]{GLASS, CREAM, NEON, MONO, BEAR};
    }

    static {
        AppIconPack[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(0));
    }

    private AppIconPack(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.AppIconPack", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static AppIconPack valueOf(String str) {
        return (AppIconPack) Enum.valueOf(AppIconPack.class, str);
    }

    public static AppIconPack[] values() {
        return (AppIconPack[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
