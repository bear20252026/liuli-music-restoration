package androidx.compose.ui.draw;

import B3.c;
import C3.l;
import Z.n;
import d0.g;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class DrawWithContentElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8430b;

    public DrawWithContentElement(c cVar) {
        this.f8430b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && l.a(this.f8430b, ((DrawWithContentElement) obj).f8430b);
    }

    public final int hashCode() {
        return this.f8430b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Z.n, d0.g] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f9154A = this.f8430b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        ((g) nVar).f9154A = this.f8430b;
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f8430b + ')';
    }
}
