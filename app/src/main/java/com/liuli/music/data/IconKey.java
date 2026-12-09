/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.IconKey
 */
package com.liuli.music.data;

import v3.InterfaceC1591a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class IconKey {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ IconKey[] $VALUES;
    public static final IconKey DAILY = new IconKey("DAILY", 0);
    public static final IconKey RADIO = new IconKey("RADIO", 1);
    public static final IconKey CHART = new IconKey("CHART", 2);
    public static final IconKey IMPORT = new IconKey("IMPORT", 3);
    public static final IconKey DOWNLOAD = new IconKey("DOWNLOAD", 4);
    public static final IconKey HISTORY = new IconKey("HISTORY", 5);
    public static final IconKey FAVORITE = new IconKey("FAVORITE", 6);
    public static final IconKey TASK = new IconKey("TASK", 7);
    public static final IconKey AVATAR = new IconKey("AVATAR", 8);
    public static final IconKey EDIT = new IconKey("EDIT", 9);
    public static final IconKey SETTINGS = new IconKey("SETTINGS", 10);

    private static final /* synthetic */ IconKey[] $values() {
        return new IconKey[]{DAILY, RADIO, CHART, IMPORT, DOWNLOAD, HISTORY, FAVORITE, TASK, AVATAR, EDIT, SETTINGS};
    }

    static {
        IconKey[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
    }

    private IconKey(String str, int i5) {
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static IconKey valueOf(String str) {
        return (IconKey) Enum.valueOf(IconKey.class, str);
    }

    public static IconKey[] values() {
        return (IconKey[]) $VALUES.clone();
    }
}
