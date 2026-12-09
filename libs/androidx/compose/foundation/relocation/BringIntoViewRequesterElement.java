package androidx.compose.foundation.relocation;

import C3.l;
import Z.n;
import y0.Q;
import z.C1780c;
import z.C1781d;

/* loaded from: classes.dex */
final class BringIntoViewRequesterElement extends Q {

    /* renamed from: b, reason: collision with root package name */
    public final C1780c f8382b;

    public BringIntoViewRequesterElement(C1780c c1780c) {
        this.f8382b = c1780c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BringIntoViewRequesterElement) {
                if (l.a(this.f8382b, ((BringIntoViewRequesterElement) obj).f8382b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f8382b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [z.d, Z.n] */
    @Override // y0.Q
    public final n j() {
        ?? nVar = new n();
        nVar.f17275A = this.f8382b;
        return nVar;
    }

    @Override // y0.Q
    public final void k(n nVar) {
        C1781d c1781d = (C1781d) nVar;
        C1780c c1780c = c1781d.f17275A;
        if (c1780c instanceof C1780c) {
            l.d(c1780c, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            c1780c.f17274a.m(c1781d);
        }
        C1780c c1780c2 = this.f8382b;
        if (c1780c2 instanceof C1780c) {
            c1780c2.f17274a.b(c1781d);
        }
        c1781d.f17275A = c1780c2;
    }
}
