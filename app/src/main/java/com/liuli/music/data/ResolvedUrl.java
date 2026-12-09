/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.ResolvedUrl
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import f1.AbstractC0703a;
import java.util.Map;
import p3.C1315w;

/* loaded from: classes.dex */
public final class ResolvedUrl {
    public static final int $stable = 8;
    private final String ext;
    private final Source from;
    private final Map<String, String> headers;
    private final Quality quality;
    private final boolean trial;
    private final String url;

    public ResolvedUrl(String str, String str2, Quality quality, Source source, boolean z4, Map<String, String> map) {
        l.f(str, "url");
        l.f(str2, "ext");
        l.f(quality, "quality");
        l.f(source, "from");
        l.f(map, "headers");
        this.url = str;
        this.ext = str2;
        this.quality = quality;
        this.from = source;
        this.trial = z4;
        this.headers = map;
    }

    public static /* synthetic */ ResolvedUrl copy$default(ResolvedUrl resolvedUrl, String str, String str2, Quality quality, Source source, boolean z4, Map map, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = resolvedUrl.url;
        }
        if ((i5 & 2) != 0) {
            str2 = resolvedUrl.ext;
        }
        String str3 = str2;
        if ((i5 & 4) != 0) {
            quality = resolvedUrl.quality;
        }
        Quality quality2 = quality;
        if ((i5 & 8) != 0) {
            source = resolvedUrl.from;
        }
        Source source2 = source;
        if ((i5 & 16) != 0) {
            z4 = resolvedUrl.trial;
        }
        boolean z5 = z4;
        if ((i5 & 32) != 0) {
            map = resolvedUrl.headers;
        }
        return resolvedUrl.copy(str, str3, quality2, source2, z5, map);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.ext;
    }

    public final Quality component3() {
        return this.quality;
    }

    public final Source component4() {
        return this.from;
    }

    public final boolean component5() {
        return this.trial;
    }

    public final Map<String, String> component6() {
        return this.headers;
    }

    public final ResolvedUrl copy(String str, String str2, Quality quality, Source source, boolean z4, Map<String, String> map) {
        l.f(str, "url");
        l.f(str2, "ext");
        l.f(quality, "quality");
        l.f(source, "from");
        l.f(map, "headers");
        return new ResolvedUrl(str, str2, quality, source, z4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolvedUrl)) {
            return false;
        }
        ResolvedUrl resolvedUrl = (ResolvedUrl) obj;
        return l.a(this.url, resolvedUrl.url) && l.a(this.ext, resolvedUrl.ext) && this.quality == resolvedUrl.quality && this.from == resolvedUrl.from && this.trial == resolvedUrl.trial && l.a(this.headers, resolvedUrl.headers);
    }

    public final String getExt() {
        return this.ext;
    }

    public final Source getFrom() {
        return this.from;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final Quality getQuality() {
        return this.quality;
    }

    public final boolean getTrial() {
        return this.trial;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.headers.hashCode() + AbstractC0703a.d((this.from.hashCode() + ((this.quality.hashCode() + s.a(this.url.hashCode() * 31, 31, this.ext)) * 31)) * 31, 31, this.trial);
    }

    public String toString() {
        return "ResolvedUrl(url=" + this.url + ", ext=" + this.ext + ", quality=" + this.quality + ", from=" + this.from + ", trial=" + this.trial + ", headers=" + this.headers + ")";
    }

    public /* synthetic */ ResolvedUrl(String str, String str2, Quality quality, Source source, boolean z4, Map map, int i5, C3.g gVar) {
        this(str, str2, quality, source, (i5 & 16) != 0 ? false : z4, (i5 & 32) != 0 ? C1315w.f13648n : map);
    }
}
