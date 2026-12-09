package androidx.compose.ui.focus;

import C3.l;
import Z.n;
import e0.o;
import e0.q;
import y0.Q;

/* loaded from: classes.dex */
final class FocusRequesterElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final o f8445b;

    public FocusRequesterElement(o oVar) {
        this.f8445b = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && l.a(this.f8445b, ((FocusRequesterElement) obj).f8445b);
    }

    public final int hashCode() {
        return this.f8445b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e0.q, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f9233A = this.f8445b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        q qVar = (q) nVar;
        qVar.f9233A.f9232a.m(qVar);
        o oVar = this.f8445b;
        qVar.f9233A = oVar;
        oVar.f9232a.b(qVar);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f8445b + ')';
    }
}
