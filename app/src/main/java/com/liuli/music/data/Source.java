/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】音源枚举：网易云/QQ/酷狗/酷我/B站/咪咕/5sing/千千/汽水/本地
 * 【判断依据】界面文案 "网易云音乐" "网易" "QQ音乐"
 * 【原始类名】com.liuli.music.data.Source
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class Source extends Enum<Source> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ Source[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String label;
    private final boolean searchable;

    /* renamed from: short */
    private final String f0short;
    public static final Source NETEASE = new Source("NETEASE", 0, "网易云音乐", "网易", true);
    public static final Source QQ = new Source("QQ", 1, "QQ音乐", "QQ", true);
    public static final Source KUGOU = new Source("KUGOU", 2, "酷狗音乐", "酷狗", true);
    public static final Source KUWO = new Source("KUWO", 3, "酷我音乐", "酷我", true);
    public static final Source BILIBILI = new Source("BILIBILI", 4, "B站音乐", "B站", true);
    public static final Source MIGU = new Source("MIGU", 5, "咪咕音乐", "咪咕", true);
    public static final Source FIVESING = new Source("FIVESING", 6, "5sing原创", "5sing", true);
    public static final Source QIANQIAN = new Source("QIANQIAN", 7, "千千音乐", "千千", true);
    public static final Source QISHUI = new Source("QISHUI", 8, "汽水音乐", "汽水", false);
    public static final Source LOCAL = new Source("LOCAL", 9, "本地", "本地", false);

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) Source.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ Source[] $values() {
        return new Source[]{NETEASE, QQ, KUGOU, KUWO, BILIBILI, MIGU, FIVESING, QIANQIAN, QISHUI, LOCAL};
    }

    static {
        Source[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(12));
    }

    private Source(String str, int i5, String str2, String str3, boolean z4) {
        super(str, i5);
        this.label = str2;
        this.f0short = str3;
        this.searchable = z4;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.Source", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static Source valueOf(String str) {
        return (Source) Enum.valueOf(Source.class, str);
    }

    public static Source[] values() {
        return (Source[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getSearchable() {
        return this.searchable;
    }

    public final String getShort() {
        return this.f0short;
    }
}
