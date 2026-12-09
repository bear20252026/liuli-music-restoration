/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "海蓝鲸语" "暖咖手绘" "纸感晴蓝"
 * 【原始类名】com.liuli.music.data.IconPack
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class IconPack extends Enum<IconPack> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ IconPack[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String label;
    public static final IconPack GLASS = new IconPack("GLASS", 0, "海蓝鲸语");
    public static final IconPack CREAM = new IconPack("CREAM", 1, "暖咖手绘");
    public static final IconPack LINE = new IconPack("LINE", 2, "纸感晴蓝");
    public static final IconPack NEON = new IconPack("NEON", 3, "灰白涂鸦");
    public static final IconPack BEAR = new IconPack("BEAR", 4, "奶油小熊");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) IconPack.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ IconPack[] $values() {
        return new IconPack[]{GLASS, CREAM, LINE, NEON, BEAR};
    }

    static {
        IconPack[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(4));
    }

    private IconPack(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.IconPack", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static IconPack valueOf(String str) {
        return (IconPack) Enum.valueOf(IconPack.class, str);
    }

    public static IconPack[] values() {
        return (IconPack[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
