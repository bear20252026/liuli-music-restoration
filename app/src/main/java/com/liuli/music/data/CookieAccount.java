/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "未测试"
 * 【原始类名】com.liuli.music.data.CookieAccount
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import a4.S;
import a4.b0;

@W3.e
/* loaded from: classes.dex */
public final class CookieAccount {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final String cookie;
    private final String id;
    private final String label;
    private final long lastTest;
    private final String status;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return CookieAccount$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public /* synthetic */ CookieAccount(int i5, String str, String str2, String str3, String str4, long j5, b0 b0Var) {
        if (7 != (i5 & 7)) {
            S.g(i5, 7, CookieAccount$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.id = str;
        this.label = str2;
        this.cookie = str3;
        if ((i5 & 8) == 0) {
            this.status = "未测试";
        } else {
            this.status = str4;
        }
        if ((i5 & 16) == 0) {
            this.lastTest = 0L;
        } else {
            this.lastTest = j5;
        }
    }

    public static /* synthetic */ CookieAccount copy$default(CookieAccount cookieAccount, String str, String str2, String str3, String str4, long j5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = cookieAccount.id;
        }
        if ((i5 & 2) != 0) {
            str2 = cookieAccount.label;
        }
        String str5 = str2;
        if ((i5 & 4) != 0) {
            str3 = cookieAccount.cookie;
        }
        String str6 = str3;
        if ((i5 & 8) != 0) {
            str4 = cookieAccount.status;
        }
        String str7 = str4;
        if ((i5 & 16) != 0) {
            j5 = cookieAccount.lastTest;
        }
        return cookieAccount.copy(str, str5, str6, str7, j5);
    }

    public static final /* synthetic */ void write$Self$app_release(CookieAccount cookieAccount, Z3.b bVar, Y3.g gVar) {
        J2.a aVar = (J2.a) bVar;
        aVar.Z(gVar, 0, cookieAccount.id);
        aVar.Z(gVar, 1, cookieAccount.label);
        aVar.Z(gVar, 2, cookieAccount.cookie);
        if (aVar.o(gVar) || !l.a(cookieAccount.status, "未测试")) {
            aVar.Z(gVar, 3, cookieAccount.status);
        }
        if (!aVar.o(gVar) && cookieAccount.lastTest == 0) {
            return;
        }
        aVar.X(gVar, 4, cookieAccount.lastTest);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.cookie;
    }

    public final String component4() {
        return this.status;
    }

    public final long component5() {
        return this.lastTest;
    }

    public final CookieAccount copy(String str, String str2, String str3, String str4, long j5) {
        l.f(str, "id");
        l.f(str2, "label");
        l.f(str3, "cookie");
        l.f(str4, "status");
        return new CookieAccount(str, str2, str3, str4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CookieAccount)) {
            return false;
        }
        CookieAccount cookieAccount = (CookieAccount) obj;
        return l.a(this.id, cookieAccount.id) && l.a(this.label, cookieAccount.label) && l.a(this.cookie, cookieAccount.cookie) && l.a(this.status, cookieAccount.status) && this.lastTest == cookieAccount.lastTest;
    }

    public final String getCookie() {
        return this.cookie;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final long getLastTest() {
        return this.lastTest;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Long.hashCode(this.lastTest) + s.a(s.a(s.a(this.id.hashCode() * 31, 31, this.label), 31, this.cookie), 31, this.status);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.label;
        String str3 = this.cookie;
        String str4 = this.status;
        long j5 = this.lastTest;
        StringBuilder sb = new StringBuilder("CookieAccount(id=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", cookie=");
        sb.append(str3);
        sb.append(", status=");
        sb.append(str4);
        sb.append(", lastTest=");
        return s.f(j5, ")", sb);
    }

    public CookieAccount(String str, String str2, String str3, String str4, long j5) {
        l.f(str, "id");
        l.f(str2, "label");
        l.f(str3, "cookie");
        l.f(str4, "status");
        this.id = str;
        this.label = str2;
        this.cookie = str3;
        this.status = str4;
        this.lastTest = j5;
    }

    public /* synthetic */ CookieAccount(String str, String str2, String str3, String str4, long j5, int i5, C3.g gVar) {
        this(str, str2, str3, (i5 & 8) != 0 ? "未测试" : str4, (i5 & 16) != 0 ? 0L : j5);
    }
}
