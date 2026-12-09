package k3;

import m0.C1025e;

/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f10938a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10939b;

    /* renamed from: c, reason: collision with root package name */
    public final C1025e f10940c;

    public u0(String str, String str2, C1025e c1025e) {
        this.f10938a = str;
        this.f10939b = str2;
        this.f10940c = c1025e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return C3.l.a(this.f10938a, u0Var.f10938a) && C3.l.a(this.f10939b, u0Var.f10939b) && C3.l.a(this.f10940c, u0Var.f10940c);
    }

    public final int hashCode() {
        return this.f10940c.hashCode() + B1.s.a(this.f10938a.hashCode() * 31, 31, this.f10939b);
    }

    public final String toString() {
        return "Tab(route=" + this.f10938a + ", label=" + this.f10939b + ", icon=" + this.f10940c + ")";
    }
}
