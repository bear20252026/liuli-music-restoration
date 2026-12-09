package o3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class p implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Object f13154n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f13155o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f13156p;

    public p(Object obj, Object obj2, Object obj3) {
        this.f13154n = obj;
        this.f13155o = obj2;
        this.f13156p = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return C3.l.a(this.f13154n, pVar.f13154n) && C3.l.a(this.f13155o, pVar.f13155o) && C3.l.a(this.f13156p, pVar.f13156p);
    }

    public final int hashCode() {
        Object obj = this.f13154n;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f13155o;
        int hashCode2 = (hashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f13156p;
        return hashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f13154n + ", " + this.f13155o + ", " + this.f13156p + ')';
    }
}
