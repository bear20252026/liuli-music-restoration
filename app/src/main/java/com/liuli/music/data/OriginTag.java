/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "原唱" "翻唱" "DJ/混音"
 * 【原始类名】com.liuli.music.data.OriginTag
 */
package com.liuli.music.data;

import C3.l;
import K3.m;
import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class OriginTag extends Enum<OriginTag> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ OriginTag[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private static final m cover;
    private static final m inst;
    private static final m live;
    private static final m remix;
    private final String label;
    public static final OriginTag UNKNOWN = new OriginTag("UNKNOWN", 0, "");
    public static final OriginTag ORIGINAL = new OriginTag("ORIGINAL", 1, "原唱");
    public static final OriginTag COVER = new OriginTag("COVER", 2, "翻唱");
    public static final OriginTag LIVE = new OriginTag("LIVE", 3, "Live");
    public static final OriginTag REMIX = new OriginTag("REMIX", 4, "DJ/混音");
    public static final OriginTag INSTRUMENTAL = new OriginTag("INSTRUMENTAL", 5, "伴奏");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) OriginTag.$cachedSerializer$delegate.getValue();
        }

        public final OriginTag guess(String str) {
            l.f(str, "title");
            return OriginTag.inst.a(str) ? OriginTag.INSTRUMENTAL : OriginTag.remix.a(str) ? OriginTag.REMIX : OriginTag.live.a(str) ? OriginTag.LIVE : OriginTag.cover.a(str) ? OriginTag.COVER : OriginTag.UNKNOWN;
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ OriginTag[] $values() {
        return new OriginTag[]{UNKNOWN, ORIGINAL, COVER, LIVE, REMIX, INSTRUMENTAL};
    }

    static {
        OriginTag[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        live = new m("(?i)\\(live\\)|（live）|live版|现场|演唱会");
        cover = new m("(?i)翻唱|翻自|\\bcover\\b|女声版|男声版|合唱版");
        inst = new m("(?i)伴奏|纯音乐版|instrumental|karaoke|off vocal|消音");
        remix = new m("(?i)\\bdj\\b|remix|抖音|慢摇|加速版|0\\.8x|降调|升调|电音版");
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(7));
    }

    private OriginTag(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.OriginTag", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static OriginTag valueOf(String str) {
        return (OriginTag) Enum.valueOf(OriginTag.class, str);
    }

    public static OriginTag[] values() {
        return (OriginTag[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
