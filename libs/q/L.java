package q;

import C.C0074g;
import x.C1683D;
import y0.AbstractC1753f;
import y0.InterfaceC1758k;

/* loaded from: classes.dex */
public final class L extends Z.n implements InterfaceC1758k, y0.a0 {

    /* renamed from: A, reason: collision with root package name */
    public C1683D f13712A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f13713B;

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // Z.n
    public final void J0() {
        C1683D c1683d = this.f13712A;
        if (c1683d != null) {
            c1683d.c();
        }
        this.f13712A = null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [C3.w, java.lang.Object] */
    @Override // y0.a0
    public final void M() {
        ?? obj = new Object();
        AbstractC1753f.q(this, new C0074g(obj, 9, this));
        C1683D c1683d = (C1683D) obj.f1301n;
        if (this.f13713B) {
            C1683D c1683d2 = this.f13712A;
            if (c1683d2 != null) {
                c1683d2.c();
            }
            if (c1683d != null) {
                c1683d.b();
            } else {
                c1683d = null;
            }
            this.f13712A = c1683d;
        }
    }
}
