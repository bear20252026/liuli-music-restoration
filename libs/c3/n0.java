package c3;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class n0 extends d0 implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final d0 f8895n;

    public n0(d0 d0Var) {
        d0Var.getClass();
        this.f8895n = d0Var;
    }

    @Override // c3.d0
    public final d0 a() {
        return this.f8895n;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f8895n.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n0) {
            return this.f8895n.equals(((n0) obj).f8895n);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f8895n.hashCode();
    }

    public final String toString() {
        return this.f8895n + ".reverse()";
    }
}
