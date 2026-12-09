package q;

import f1.AbstractC0703a;
import g0.C0743u;

/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f13891a;

    /* renamed from: b, reason: collision with root package name */
    public final v.L f13892b;

    public s0() {
        long d5 = g0.L.d(4284900966L);
        v.L a5 = androidx.compose.foundation.layout.a.a(0.0f, 3);
        this.f13891a = d5;
        this.f13892b = a5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!s0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        s0 s0Var = (s0) obj;
        return C0743u.d(this.f13891a, s0Var.f13891a) && C3.l.a(this.f13892b, s0Var.f13892b);
    }

    public final int hashCode() {
        int i5 = C0743u.f9688h;
        return this.f13892b.hashCode() + (Long.hashCode(this.f13891a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC0703a.n(this.f13891a, ", drawPadding=", sb);
        sb.append(this.f13892b);
        sb.append(')');
        return sb.toString();
    }
}
