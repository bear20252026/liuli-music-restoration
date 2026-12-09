package androidx.compose.ui.layout;

import B3.c;
import Z.n;
import w0.C1620N;
import y0.Q;

/* loaded from: classes.dex */
final class OnGloballyPositionedElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8487b;

    public OnGloballyPositionedElement(c cVar) {
        this.f8487b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f8487b == ((OnGloballyPositionedElement) obj).f8487b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8487b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, w0.N] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f16029A = this.f8487b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C1620N) nVar).f16029A = this.f8487b;
    }
}
