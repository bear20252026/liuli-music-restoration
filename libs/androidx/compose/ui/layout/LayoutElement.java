package androidx.compose.ui.layout;

import B3.f;
import C3.l;
import Z.n;
import w0.C1653w;
import y0.Q;

/* loaded from: classes.dex */
final class LayoutElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final f f8485b;

    public LayoutElement(f fVar) {
        this.f8485b = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && l.a(this.f8485b, ((LayoutElement) obj).f8485b);
    }

    public final int hashCode() {
        return this.f8485b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [w0.w, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f16091A = this.f8485b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C1653w) nVar).f16091A = this.f8485b;
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f8485b + ')';
    }
}
