package E;

import C.C0081j0;
import G.P;
import N.C0346d;
import N.C0357i0;
import N.V;
import y0.InterfaceC1758k;
import y0.InterfaceC1759l;
import y0.InterfaceC1763p;
import y0.Y;

/* loaded from: classes.dex */
public final class x extends Z.n implements InterfaceC1758k, InterfaceC1763p, InterfaceC1759l {

    /* renamed from: A, reason: collision with root package name */
    public C0146f f1839A;

    /* renamed from: B, reason: collision with root package name */
    public C0081j0 f1840B;

    /* renamed from: C, reason: collision with root package name */
    public P f1841C;

    /* renamed from: D, reason: collision with root package name */
    public final C0357i0 f1842D = C0346d.Q(null, V.f5595s);

    public x(C0146f c0146f, C0081j0 c0081j0, P p4) {
        this.f1839A = c0146f;
        this.f1840B = c0081j0;
        this.f1841C = p4;
    }

    @Override // Z.n
    public final void H0() {
        C0146f c0146f = this.f1839A;
        if (c0146f.f1815a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
        }
        c0146f.f1815a = this;
    }

    @Override // Z.n
    public final void I0() {
        this.f1839A.k(this);
    }

    @Override // y0.InterfaceC1763p
    public final void J(Y y2) {
        this.f1842D.setValue(y2);
    }
}
