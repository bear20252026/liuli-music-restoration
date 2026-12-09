package androidx.compose.ui.focus;

import B3.c;
import C3.l;
import Z.n;
import e0.C0658a;
import y0.Q;

/* loaded from: classes.dex */
final class FocusChangedElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8442b;

    public FocusChangedElement(c cVar) {
        this.f8442b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && l.a(this.f8442b, ((FocusChangedElement) obj).f8442b);
    }

    public final int hashCode() {
        return this.f8442b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e0.a, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f9196A = this.f8442b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C0658a) nVar).f9196A = this.f8442b;
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f8442b + ')';
    }
}
