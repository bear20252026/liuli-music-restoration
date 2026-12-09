package q;

import N3.AbstractC0419y;
import N3.C0414t;

/* loaded from: classes.dex */
public final class I extends Z.n {

    /* renamed from: A, reason: collision with root package name */
    public u.l f13701A;

    /* renamed from: B, reason: collision with root package name */
    public u.f f13702B;

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    public final void P0(u.l lVar, u.k kVar) {
        if (!this.f7945z) {
            lVar.b(kVar);
            return;
        }
        N3.Y y2 = (N3.Y) ((S3.c) D0()).f7141n.i(C0414t.f6098o);
        AbstractC0419y.s(D0(), null, null, new H(lVar, kVar, y2 != null ? y2.B(new r(lVar, 2, kVar)) : null, null), 3);
    }
}
