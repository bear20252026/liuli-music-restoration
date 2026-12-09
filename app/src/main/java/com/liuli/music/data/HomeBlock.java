/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "轮播横幅" "快捷入口" "每日推荐"
 * 【原始类名】com.liuli.music.data.HomeBlock
 */
package com.liuli.music.data;

import a4.S;
import p3.AbstractC1291E;
import v3.InterfaceC1591a;

@W3.e
/* loaded from: classes.dex */
public final class HomeBlock extends Enum<HomeBlock> {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ HomeBlock[] $VALUES;
    private static final o3.g $cachedSerializer$delegate;
    public static final Companion Companion;
    private final String label;
    public static final HomeBlock BANNER = new HomeBlock("BANNER", 0, "轮播横幅");
    public static final HomeBlock ENTRIES = new HomeBlock("ENTRIES", 1, "快捷入口");
    public static final HomeBlock DAILY = new HomeBlock("DAILY", 2, "每日推荐");
    public static final HomeBlock STYLES = new HomeBlock("STYLES", 3, "风格电台");
    public static final HomeBlock PLAYLISTS = new HomeBlock("PLAYLISTS", 4, "歌单广场");
    public static final HomeBlock TOPLISTS = new HomeBlock("TOPLISTS", 5, "排行榜");

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ W3.a get$cachedSerializer() {
            return (W3.a) HomeBlock.$cachedSerializer$delegate.getValue();
        }

        public final W3.a serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    private static final /* synthetic */ HomeBlock[] $values() {
        return new HomeBlock[]{BANNER, ENTRIES, DAILY, STYLES, PLAYLISTS, TOPLISTS};
    }

    static {
        HomeBlock[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
        Companion = new Companion(null);
        $cachedSerializer$delegate = AbstractC1291E.t(o3.h.f13142n, new c(3));
    }

    private HomeBlock(String str, int i5, String str2) {
        super(str, i5);
        this.label = str2;
    }

    public static final /* synthetic */ W3.a _init_$_anonymous_() {
        return S.d("com.liuli.music.data.HomeBlock", values());
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static HomeBlock valueOf(String str) {
        return (HomeBlock) Enum.valueOf(HomeBlock.class, str);
    }

    public static HomeBlock[] values() {
        return (HomeBlock[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
