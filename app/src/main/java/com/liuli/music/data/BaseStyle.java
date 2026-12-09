/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "默认" "纯黑" "暖调"
 * 【原始类名】com.liuli.music.data.BaseStyle
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class BaseStyle extends Enum<BaseStyle> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ BaseStyle[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String label;
    public static final BaseStyle DEFAULT = new BaseStyle("DEFAULT", 0, "默认");
    public static final BaseStyle PURE_BLACK = new BaseStyle("PURE_BLACK", 1, "纯黑");
    public static final BaseStyle WARM = new BaseStyle("WARM", 2, "暖调");
    public static final BaseStyle PAPER = new BaseStyle("PAPER", 3, "纸白");
    public static final BaseStyle BEAR = new BaseStyle("BEAR", 4, "奶油暖白");
    public static final BaseStyle CAT = new BaseStyle("CAT", 5, "灰白涂鸦");
    public static final BaseStyle WHALE = new BaseStyle("WHALE", 6, "海蓝鲸语");
    public static final BaseStyle RAGDOLL = new BaseStyle("RAGDOLL", 7, "暖咖手绘");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) BaseStyle.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ BaseStyle[] $values() {
        return new BaseStyle[]{DEFAULT, PURE_BLACK, WARM, PAPER, BEAR, CAT, WHALE, RAGDOLL};
    }

    static {
        BaseStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(1));
    }

    private BaseStyle(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.BaseStyle", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static BaseStyle valueOf(String str) {
        return (BaseStyle) Enum.valueOf(BaseStyle.class, str);
    }

    public static BaseStyle[] values() {
        return (BaseStyle[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
