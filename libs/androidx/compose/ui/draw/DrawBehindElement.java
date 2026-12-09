package androidx.compose.ui.draw;

import B3.c;
import C3.l;
import Z.n;
import d0.C0639e;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class DrawBehindElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8428b;

    public DrawBehindElement(c cVar) {
        this.f8428b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && l.a(this.f8428b, ((DrawBehindElement) obj).f8428b);
    }

    public final int hashCode() {
        return this.f8428b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, d0.e] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f9153A = this.f8428b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((C0639e) nVar).f9153A = this.f8428b;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f8428b + ')';
    }
}
