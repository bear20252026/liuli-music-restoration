package androidx.compose.ui.draw;

import B3.c;
import C3.l;
import Z.n;
import d0.C0637c;
import d0.C0638d;
import y0.Q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class DrawWithCacheElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final c f8429b;

    public DrawWithCacheElement(c cVar) {
        this.f8429b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && l.a(this.f8429b, ((DrawWithCacheElement) obj).f8429b);
    }

    public final int hashCode() {
        return this.f8429b.hashCode();
    }

    @Override // y0.Q
    public final n j() {
        return new C0637c(new C0638d(), this.f8429b);
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C0637c c0637c = (C0637c) nVar;
        c0637c.f9150C = this.f8429b;
        c0637c.P0();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f8429b + ')';
    }
}
