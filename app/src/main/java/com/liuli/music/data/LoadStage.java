/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "正在翻开你的收藏夹" "正在读取上次的缓存" "正在挂上首页的小横幅"
 * 【原始类名】com.liuli.music.data.LoadStage
 */
package com.liuli.music.data;

import v3.InterfaceC1591a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class LoadStage {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ LoadStage[] $VALUES;
    private final String text;
    public static final LoadStage LIBRARY = new LoadStage("LIBRARY", 0, "正在翻开你的收藏夹");
    public static final LoadStage CACHE = new LoadStage("CACHE", 1, "正在读取上次的缓存");
    public static final LoadStage BANNER = new LoadStage("BANNER", 2, "正在挂上首页的小横幅");
    public static final LoadStage PLAYLISTS = new LoadStage("PLAYLISTS", 3, "正在挑选推荐歌单");
    public static final LoadStage TOPLIST = new LoadStage("TOPLIST", 4, "正在刷新排行榜");
    public static final LoadStage DAILY = new LoadStage("DAILY", 5, "正在为你挑每日 30 首");
    public static final LoadStage DONE = new LoadStage("DONE", 6, "准备好啦");

    private static final /* synthetic */ LoadStage[] $values() {
        return new LoadStage[]{LIBRARY, CACHE, BANNER, PLAYLISTS, TOPLIST, DAILY, DONE};
    }

    static {
        LoadStage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
    }

    private LoadStage(String str, int i5, String str2) {
        this.text = str2;
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static LoadStage valueOf(String str) {
        return (LoadStage) Enum.valueOf(LoadStage.class, str);
    }

    public static LoadStage[] values() {
        return (LoadStage[]) $VALUES.clone();
    }

    public final String getText() {
        return this.text;
    }
}
