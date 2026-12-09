/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.BilibiliSource$resolveUrl$Cand
 */
package com.liuli.music.data.source;

import B1.s;
import C3.l;
import com.liuli.music.data.Quality;

/* loaded from: classes.dex */
public final class BilibiliSource$resolveUrl$Cand {
    private final String ext;
    private final int id;

    /* renamed from: q, reason: collision with root package name */
    private final Quality f9032q;
    private final String url;

    public BilibiliSource$resolveUrl$Cand(String str, String str2, Quality quality, int i5) {
        l.f(str, "url");
        l.f(str2, "ext");
        l.f(quality, "q");
        this.url = str;
        this.ext = str2;
        this.f9032q = quality;
        this.id = i5;
    }

    public static /* synthetic */ BilibiliSource$resolveUrl$Cand copy$default(BilibiliSource$resolveUrl$Cand bilibiliSource$resolveUrl$Cand, String str, String str2, Quality quality, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = bilibiliSource$resolveUrl$Cand.url;
        }
        if ((i6 & 2) != 0) {
            str2 = bilibiliSource$resolveUrl$Cand.ext;
        }
        if ((i6 & 4) != 0) {
            quality = bilibiliSource$resolveUrl$Cand.f9032q;
        }
        if ((i6 & 8) != 0) {
            i5 = bilibiliSource$resolveUrl$Cand.id;
        }
        return bilibiliSource$resolveUrl$Cand.copy(str, str2, quality, i5);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.ext;
    }

    public final Quality component3() {
        return this.f9032q;
    }

    public final int component4() {
        return this.id;
    }

    public final BilibiliSource$resolveUrl$Cand copy(String str, String str2, Quality quality, int i5) {
        l.f(str, "url");
        l.f(str2, "ext");
        l.f(quality, "q");
        return new BilibiliSource$resolveUrl$Cand(str, str2, quality, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BilibiliSource$resolveUrl$Cand)) {
            return false;
        }
        BilibiliSource$resolveUrl$Cand bilibiliSource$resolveUrl$Cand = (BilibiliSource$resolveUrl$Cand) obj;
        return l.a(this.url, bilibiliSource$resolveUrl$Cand.url) && l.a(this.ext, bilibiliSource$resolveUrl$Cand.ext) && this.f9032q == bilibiliSource$resolveUrl$Cand.f9032q && this.id == bilibiliSource$resolveUrl$Cand.id;
    }

    public final String getExt() {
        return this.ext;
    }

    public final int getId() {
        return this.id;
    }

    public final Quality getQ() {
        return this.f9032q;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Integer.hashCode(this.id) + ((this.f9032q.hashCode() + s.a(this.url.hashCode() * 31, 31, this.ext)) * 31);
    }

    public String toString() {
        return "Cand(url=" + this.url + ", ext=" + this.ext + ", q=" + this.f9032q + ", id=" + this.id + ")";
    }
}
