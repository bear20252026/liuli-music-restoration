/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "等待中" "下载中" "已完成"
 * 【原始类名】com.liuli.music.data.DlState
 */
package com.liuli.music.data;

import v3.InterfaceC1591a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DlState {
    private static final /* synthetic */ InterfaceC1591a $ENTRIES;
    private static final /* synthetic */ DlState[] $VALUES;
    private final String label;
    public static final DlState QUEUED = new DlState("QUEUED", 0, "等待中");
    public static final DlState RUNNING = new DlState("RUNNING", 1, "下载中");
    public static final DlState DONE = new DlState("DONE", 2, "已完成");
    public static final DlState FAILED = new DlState("FAILED", 3, "失败");

    private static final /* synthetic */ DlState[] $values() {
        return new DlState[]{QUEUED, RUNNING, DONE, FAILED};
    }

    static {
        DlState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e3.f.s($values);
    }

    private DlState(String str, int i5, String str2) {
        this.label = str2;
    }

    public static InterfaceC1591a getEntries() {
        return $ENTRIES;
    }

    public static DlState valueOf(String str) {
        return (DlState) Enum.valueOf(DlState.class, str);
    }

    public static DlState[] values() {
        return (DlState[]) $VALUES.clone();
    }

    public final String getLabel() {
        return this.label;
    }
}
