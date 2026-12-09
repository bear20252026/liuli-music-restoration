package androidx.compose.ui.graphics;

import B3.c;
import C3.l;
import Z.n;
import g0.C0737n;
import y0.AbstractC1753f;
import y0.Q;
import y0.Y;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class BlockGraphicsLayerElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8456b;

    public BlockGraphicsLayerElement(c cVar) {
        this.f8456b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && l.a(this.f8456b, ((BlockGraphicsLayerElement) obj).f8456b);
    }

    public final int hashCode() {
        return this.f8456b.hashCode();
    }

    @Override // y0.Q
    public final n j() {
        return new C0737n(this.f8456b);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C0737n c0737n = (C0737n) nVar;
        c0737n.f9675A = this.f8456b;
        Y y2 = AbstractC1753f.r(c0737n, 2).f17111A;
        if (y2 != null) {
            y2.t1(c0737n.f9675A, true);
        }
    }

    public final String toString() {
        return "BlockGraphicsLayerElement(block=" + this.f8456b + ')';
    }
}
