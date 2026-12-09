/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LyricText
 */
package com.liuli.music.data;

import C3.l;

/* loaded from: classes.dex */
public final class LyricText {
    public static final int $stable = 0;
    private final String lrc;
    private final String tlrc;

    public LyricText(String str, String str2) {
        this.lrc = str;
        this.tlrc = str2;
    }

    public static /* synthetic */ LyricText copy$default(LyricText lyricText, String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = lyricText.lrc;
        }
        if ((i5 & 2) != 0) {
            str2 = lyricText.tlrc;
        }
        return lyricText.copy(str, str2);
    }

    public final String component1() {
        return this.lrc;
    }

    public final String component2() {
        return this.tlrc;
    }

    public final LyricText copy(String str, String str2) {
        return new LyricText(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LyricText)) {
            return false;
        }
        LyricText lyricText = (LyricText) obj;
        return l.a(this.lrc, lyricText.lrc) && l.a(this.tlrc, lyricText.tlrc);
    }

    public final String getLrc() {
        return this.lrc;
    }

    public final String getTlrc() {
        return this.tlrc;
    }

    public int hashCode() {
        String str = this.lrc;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tlrc;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LyricText(lrc=" + this.lrc + ", tlrc=" + this.tlrc + ")";
    }

    public /* synthetic */ LyricText(String str, String str2, int i5, C3.g gVar) {
        this(str, (i5 & 2) != 0 ? null : str2);
    }
}
