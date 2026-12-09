/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LyricLine
 */
package com.liuli.music.data;

import B1.s;
import C3.l;

/* loaded from: classes.dex */
public final class LyricLine {
    public static final int $stable = 0;
    private final String text;
    private final long timeMs;
    private final String trans;

    public LyricLine(long j5, String str, String str2) {
        l.f(str, "text");
        this.timeMs = j5;
        this.text = str;
        this.trans = str2;
    }

    public static /* synthetic */ LyricLine copy$default(LyricLine lyricLine, long j5, String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j5 = lyricLine.timeMs;
        }
        if ((i5 & 2) != 0) {
            str = lyricLine.text;
        }
        if ((i5 & 4) != 0) {
            str2 = lyricLine.trans;
        }
        return lyricLine.copy(j5, str, str2);
    }

    public final long component1() {
        return this.timeMs;
    }

    public final String component2() {
        return this.text;
    }

    public final String component3() {
        return this.trans;
    }

    public final LyricLine copy(long j5, String str, String str2) {
        l.f(str, "text");
        return new LyricLine(j5, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LyricLine)) {
            return false;
        }
        LyricLine lyricLine = (LyricLine) obj;
        return this.timeMs == lyricLine.timeMs && l.a(this.text, lyricLine.text) && l.a(this.trans, lyricLine.trans);
    }

    public final String getText() {
        return this.text;
    }

    public final long getTimeMs() {
        return this.timeMs;
    }

    public final String getTrans() {
        return this.trans;
    }

    public int hashCode() {
        int a5 = s.a(Long.hashCode(this.timeMs) * 31, 31, this.text);
        String str = this.trans;
        return a5 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LyricLine(timeMs=" + this.timeMs + ", text=" + this.text + ", trans=" + this.trans + ")";
    }

    public /* synthetic */ LyricLine(long j5, String str, String str2, int i5, C3.g gVar) {
        this(j5, str, (i5 & 4) != 0 ? null : str2);
    }
}
