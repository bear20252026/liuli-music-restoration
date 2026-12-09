package o3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class j implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Object f13145n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f13146o;

    public j(Object obj, Object obj2) {
        this.f13145n = obj;
        this.f13146o = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return C3.l.a(this.f13145n, jVar.f13145n) && C3.l.a(this.f13146o, jVar.f13146o);
    }

    public final int hashCode() {
        Object obj = this.f13145n;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f13146o;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f13145n + ", " + this.f13146o + ')';
    }
}
