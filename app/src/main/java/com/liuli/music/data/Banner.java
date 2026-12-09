/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.Banner
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import a4.S;
import a4.b0;
import p.AbstractC1254i;

@W3.e
/* loaded from: classes.dex */
public final class Banner {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String imageUrl;
    private final String targetId;
    private final int targetType;
    private final String title;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return Banner$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public /* synthetic */ Banner(int i5, String str, String str2, int i6, String str3, b0 b0Var) {
        if (15 != (i5 & 15)) {
            S.g(i5, 15, Banner$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.imageUrl = str;
        this.title = str2;
        this.targetType = i6;
        this.targetId = str3;
    }

    public static /* synthetic */ Banner copy$default(Banner banner, String str, String str2, int i5, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = banner.imageUrl;
        }
        if ((i6 & 2) != 0) {
            str2 = banner.title;
        }
        if ((i6 & 4) != 0) {
            i5 = banner.targetType;
        }
        if ((i6 & 8) != 0) {
            str3 = banner.targetId;
        }
        return banner.copy(str, str2, i5, str3);
    }

    public static final /* synthetic */ void write$Self$app_release(Banner banner, Z3.b bVar, Y3.g gVar) {
        J2.a aVar = (J2.a) bVar;
        aVar.Z(gVar, 0, banner.imageUrl);
        aVar.Z(gVar, 1, banner.title);
        aVar.W(2, banner.targetType, gVar);
        aVar.Z(gVar, 3, banner.targetId);
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final String component2() {
        return this.title;
    }

    public final int component3() {
        return this.targetType;
    }

    public final String component4() {
        return this.targetId;
    }

    public final Banner copy(String str, String str2, int i5, String str3) {
        l.f(str, "imageUrl");
        l.f(str2, "title");
        l.f(str3, "targetId");
        return new Banner(str, str2, i5, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Banner)) {
            return false;
        }
        Banner banner = (Banner) obj;
        return l.a(this.imageUrl, banner.imageUrl) && l.a(this.title, banner.title) && this.targetType == banner.targetType && l.a(this.targetId, banner.targetId);
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getTargetId() {
        return this.targetId;
    }

    public final int getTargetType() {
        return this.targetType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.targetId.hashCode() + AbstractC1254i.a(this.targetType, s.a(this.imageUrl.hashCode() * 31, 31, this.title), 31);
    }

    public String toString() {
        return "Banner(imageUrl=" + this.imageUrl + ", title=" + this.title + ", targetType=" + this.targetType + ", targetId=" + this.targetId + ")";
    }

    public Banner(String str, String str2, int i5, String str3) {
        l.f(str, "imageUrl");
        l.f(str2, "title");
        l.f(str3, "targetId");
        this.imageUrl = str;
        this.title = str2;
        this.targetType = i5;
        this.targetId = str3;
    }
}
