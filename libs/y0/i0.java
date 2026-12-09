package y0;

import w0.InterfaceC1617K;

/* loaded from: classes.dex */
public final class i0 implements f0 {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1617K f17176n;

    /* renamed from: o, reason: collision with root package name */
    public final M f17177o;

    public i0(InterfaceC1617K interfaceC1617K, M m2) {
        this.f17176n = interfaceC1617K;
        this.f17177o = m2;
    }

    @Override // y0.f0
    public final boolean D() {
        return this.f17177o.D0().J();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return C3.l.a(this.f17176n, i0Var.f17176n) && C3.l.a(this.f17177o, i0Var.f17177o);
    }

    public final int hashCode() {
        return this.f17177o.hashCode() + (this.f17176n.hashCode() * 31);
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f17176n + ", placeable=" + this.f17177o + ')';
    }
}
