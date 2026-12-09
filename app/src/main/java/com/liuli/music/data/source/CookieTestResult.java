/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.CookieTestResult
 */
package com.liuli.music.data.source;

import B1.s;
import C3.l;

/* loaded from: classes.dex */
public final class CookieTestResult {
    public static final int $stable = 0;
    private final String detail;
    private final boolean ok;
    private final String title;

    public CookieTestResult(boolean z4, String str, String str2) {
        l.f(str, "title");
        l.f(str2, "detail");
        this.ok = z4;
        this.title = str;
        this.detail = str2;
    }

    public static /* synthetic */ CookieTestResult copy$default(CookieTestResult cookieTestResult, boolean z4, String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = cookieTestResult.ok;
        }
        if ((i5 & 2) != 0) {
            str = cookieTestResult.title;
        }
        if ((i5 & 4) != 0) {
            str2 = cookieTestResult.detail;
        }
        return cookieTestResult.copy(z4, str, str2);
    }

    public final boolean component1() {
        return this.ok;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.detail;
    }

    public final CookieTestResult copy(boolean z4, String str, String str2) {
        l.f(str, "title");
        l.f(str2, "detail");
        return new CookieTestResult(z4, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CookieTestResult)) {
            return false;
        }
        CookieTestResult cookieTestResult = (CookieTestResult) obj;
        return this.ok == cookieTestResult.ok && l.a(this.title, cookieTestResult.title) && l.a(this.detail, cookieTestResult.detail);
    }

    public final String getDetail() {
        return this.detail;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.detail.hashCode() + s.a(Boolean.hashCode(this.ok) * 31, 31, this.title);
    }

    public String toString() {
        boolean z4 = this.ok;
        String str = this.title;
        String str2 = this.detail;
        StringBuilder sb = new StringBuilder("CookieTestResult(ok=");
        sb.append(z4);
        sb.append(", title=");
        sb.append(str);
        sb.append(", detail=");
        return s.l(sb, str2, ")");
    }
}
