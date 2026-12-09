package androidx.compose.ui.focus;

import C3.l;
import Z.n;
import e0.C0669l;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class FocusPropertiesElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final C0669l f8444b;

    public FocusPropertiesElement(C0669l c0669l) {
        this.f8444b = c0669l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && l.a(this.f8444b, ((FocusPropertiesElement) obj).f8444b);
    }

    public final int hashCode() {
        return this.f8444b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e0.n, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f9229A = this.f8444b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((e0.n) nVar).f9229A = this.f8444b;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f8444b + ')';
    }
}
