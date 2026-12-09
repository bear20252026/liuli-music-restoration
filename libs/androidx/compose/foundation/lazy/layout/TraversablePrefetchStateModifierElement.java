package androidx.compose.foundation.lazy.layout;

import C3.l;
import Z.n;
import x.C1687H;
import x.C1699U;
import y0.Q;

/* loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final C1687H f8368b;

    public TraversablePrefetchStateModifierElement(C1687H c1687h) {
        this.f8368b = c1687h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TraversablePrefetchStateModifierElement) && l.a(this.f8368b, ((TraversablePrefetchStateModifierElement) obj).f8368b);
    }

    public final int hashCode() {
        return this.f8368b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, x.U] */
    @Override // y0.Q
    public final n j() {
        C1687H c1687h = this.f8368b;
        ?? nVar = new n();
        nVar.f16574A = c1687h;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C1699U) nVar).f16574A = this.f8368b;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f8368b + ')';
    }
}
