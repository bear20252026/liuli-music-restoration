/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "列表循环" "单曲循环" "随机播放"
 * 【原始类名】com.liuli.music.data.RepeatMode
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class RepeatMode extends Enum<RepeatMode> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ RepeatMode[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    public static final RepeatMode LIST = new RepeatMode("LIST", 0, "列表循环");
    public static final RepeatMode ONE = new RepeatMode("ONE", 1, "单曲循环");
    public static final RepeatMode SHUFFLE = new RepeatMode("SHUFFLE", 2, "随机播放");
    private final String label;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) RepeatMode.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ RepeatMode[] $values() {
        return new RepeatMode[]{LIST, ONE, SHUFFLE};
    }

    static {
        RepeatMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(11));
    }

    private RepeatMode(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.RepeatMode", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static RepeatMode valueOf(String str) {
        return (RepeatMode) Enum.valueOf(RepeatMode.class, str);
    }

    public static RepeatMode[] values() {
        return (RepeatMode[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
