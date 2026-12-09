package q;

import w0.InterfaceC1650t;
import y0.AbstractC1753f;
import y0.InterfaceC1763p;

/* loaded from: classes.dex */
public final class M extends Z.n implements y0.o0, InterfaceC1763p {

    /* renamed from: C, reason: collision with root package name */
    public static final r0 f13714C = new r0(5);

    /* renamed from: A, reason: collision with root package name */
    public boolean f13715A;

    /* renamed from: B, reason: collision with root package name */
    public InterfaceC1650t f13716B;

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // y0.InterfaceC1763p
    public final void J(y0.Y y2) {
        N P02;
        this.f13716B = y2;
        if (this.f13715A) {
            if (!y2.X0().f7945z) {
                N P03 = P0();
                if (P03 != null) {
                    P03.P0(null);
                    return;
                }
                return;
            }
            InterfaceC1650t interfaceC1650t = this.f13716B;
            if (interfaceC1650t == null || !interfaceC1650t.J() || (P02 = P0()) == null) {
                return;
            }
            P02.P0(this.f13716B);
        }
    }

    public final N P0() {
        if (!this.f7945z) {
            return null;
        }
        y0.o0 j5 = AbstractC1753f.j(this, N.f13717B);
        if (j5 instanceof N) {
            return (N) j5;
        }
        return null;
    }

    @Override // y0.o0
    public final Object v() {
        return f13714C;
    }
}
