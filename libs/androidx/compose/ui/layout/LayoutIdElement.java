package androidx.compose.ui.layout;

import C3.l;
import Z.n;
import w0.C1651u;
import y0.Q;

/* loaded from: classes.dex */
final class LayoutIdElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final Object f8486b;

    public LayoutIdElement(Object obj) {
        this.f8486b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && l.a(this.f8486b, ((LayoutIdElement) obj).f8486b);
    }

    public final int hashCode() {
        return this.f8486b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [w0.u, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f16090A = this.f8486b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C1651u) nVar).f16090A = this.f8486b;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f8486b + ')';
    }
}
