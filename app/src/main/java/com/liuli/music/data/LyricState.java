/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.LyricState
 */
package com.liuli.music.data;

import C3.l;
import f1.AbstractC0703a;
import java.util.List;
import p3.AbstractC1307o;
import p3.C1314v;

/* loaded from: classes.dex */
public final class LyricState {
    public static final int $stable = 8;
    private final List<LyricLine> lines;
    private final boolean loading;
    private final boolean plainText;
    private final String songKey;

    public LyricState() {
        this(null, null, false, false, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LyricState copy$default(LyricState lyricState, String str, List list, boolean z4, boolean z5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = lyricState.songKey;
        }
        if ((i5 & 2) != 0) {
            list = lyricState.lines;
        }
        if ((i5 & 4) != 0) {
            z4 = lyricState.loading;
        }
        if ((i5 & 8) != 0) {
            z5 = lyricState.plainText;
        }
        return lyricState.copy(str, list, z4, z5);
    }

    public final String component1() {
        return this.songKey;
    }

    public final List<LyricLine> component2() {
        return this.lines;
    }

    public final boolean component3() {
        return this.loading;
    }

    public final boolean component4() {
        return this.plainText;
    }

    public final LyricState copy(String str, List<LyricLine> list, boolean z4, boolean z5) {
        l.f(list, "lines");
        return new LyricState(str, list, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LyricState)) {
            return false;
        }
        LyricState lyricState = (LyricState) obj;
        return l.a(this.songKey, lyricState.songKey) && l.a(this.lines, lyricState.lines) && this.loading == lyricState.loading && this.plainText == lyricState.plainText;
    }

    public final List<LyricLine> getLines() {
        return this.lines;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final boolean getPlainText() {
        return this.plainText;
    }

    public final String getSongKey() {
        return this.songKey;
    }

    public int hashCode() {
        String str = this.songKey;
        return Boolean.hashCode(this.plainText) + AbstractC0703a.d(AbstractC0703a.c((str == null ? 0 : str.hashCode()) * 31, 31, this.lines), 31, this.loading);
    }

    public final int indexAt(long j5) {
        int i5 = -1;
        if (!this.lines.isEmpty() && !this.plainText) {
            int V4 = AbstractC1307o.V(this.lines);
            int i6 = 0;
            while (i6 <= V4) {
                int i7 = (i6 + V4) >>> 1;
                if (this.lines.get(i7).getTimeMs() <= 150 + j5) {
                    i6 = i7 + 1;
                    i5 = i7;
                } else {
                    V4 = i7 - 1;
                }
            }
        }
        return i5;
    }

    public String toString() {
        return "LyricState(songKey=" + this.songKey + ", lines=" + this.lines + ", loading=" + this.loading + ", plainText=" + this.plainText + ")";
    }

    public LyricState(String str, List<LyricLine> list, boolean z4, boolean z5) {
        l.f(list, "lines");
        this.songKey = str;
        this.lines = list;
        this.loading = z4;
        this.plainText = z5;
    }

    public /* synthetic */ LyricState(String str, List list, boolean z4, boolean z5, int i5, C3.g gVar) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? C1314v.f13647n : list, (i5 & 4) != 0 ? false : z4, (i5 & 8) != 0 ? false : z5);
    }
}
