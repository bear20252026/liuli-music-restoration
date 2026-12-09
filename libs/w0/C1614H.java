package w0;

import f0.C0699c;
import f0.C0700d;

/* renamed from: w0.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1614H implements InterfaceC1650t {

    /* renamed from: n, reason: collision with root package name */
    public final y0.N f16026n;

    public C1614H(y0.N n5) {
        this.f16026n = n5;
    }

    @Override // w0.InterfaceC1650t
    public final long C(long j5) {
        return C0699c.h(this.f16026n.f17069y.C(j5), a());
    }

    @Override // w0.InterfaceC1650t
    public final boolean J() {
        return this.f16026n.f17069y.X0().f7945z;
    }

    @Override // w0.InterfaceC1650t
    public final void M(float[] fArr) {
        this.f16026n.f17069y.M(fArr);
    }

    @Override // w0.InterfaceC1650t
    public final C0700d N(InterfaceC1650t interfaceC1650t, boolean z4) {
        return this.f16026n.f17069y.N(interfaceC1650t, z4);
    }

    @Override // w0.InterfaceC1650t
    public final long X() {
        y0.N n5 = this.f16026n;
        return q0.c.d(n5.f16034n, n5.f16035o);
    }

    @Override // w0.InterfaceC1650t
    public final long Z(long j5) {
        return this.f16026n.f17069y.Z(C0699c.h(j5, a()));
    }

    public final long a() {
        y0.N n5 = this.f16026n;
        y0.N h5 = AbstractC1629X.h(n5);
        return C0699c.g(b(h5.f17066B, 0L), n5.f17069y.f1(h5.f17069y, 0L));
    }

    public final long b(InterfaceC1650t interfaceC1650t, long j5) {
        boolean z4 = interfaceC1650t instanceof C1614H;
        y0.N n5 = this.f16026n;
        if (!z4) {
            y0.N h5 = AbstractC1629X.h(n5);
            long b5 = b(h5.f17066B, j5);
            y0.Y y2 = h5.f17069y;
            y2.getClass();
            return C0699c.h(b5, y2.f1(interfaceC1650t, 0L));
        }
        y0.N n6 = ((C1614H) interfaceC1650t).f16026n;
        n6.f17069y.g1();
        y0.N V0 = n5.f17069y.T0(n6.f17069y).V0();
        if (V0 != null) {
            long b6 = T0.h.b(T0.h.c(n6.O0(V0, false), m4.l.H(j5)), n5.O0(V0, false));
            return e3.d.r((int) (b6 >> 32), (int) (b6 & 4294967295L));
        }
        y0.N h6 = AbstractC1629X.h(n6);
        long c5 = T0.h.c(T0.h.c(n6.O0(h6, false), h6.f17070z), m4.l.H(j5));
        y0.N h7 = AbstractC1629X.h(n5);
        long b7 = T0.h.b(c5, T0.h.c(n5.O0(h7, false), h7.f17070z));
        long r5 = e3.d.r((int) (b7 >> 32), (int) (b7 & 4294967295L));
        y0.Y y4 = h7.f17069y.f17112B;
        C3.l.c(y4);
        y0.Y y5 = h6.f17069y.f17112B;
        C3.l.c(y5);
        return y4.f1(y5, r5);
    }

    @Override // w0.InterfaceC1650t
    public final void e(InterfaceC1650t interfaceC1650t, float[] fArr) {
        this.f16026n.f17069y.e(interfaceC1650t, fArr);
    }

    @Override // w0.InterfaceC1650t
    public final long f(long j5) {
        return C0699c.h(this.f16026n.f17069y.f(j5), a());
    }

    @Override // w0.InterfaceC1650t
    public final long g(long j5) {
        return this.f16026n.f17069y.g(C0699c.h(j5, a()));
    }

    @Override // w0.InterfaceC1650t
    public final InterfaceC1650t i() {
        y0.N V0;
        if (!J()) {
            e3.d.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        y0.Y y2 = ((y0.Y) this.f16026n.f17069y.f17128y.I.f5731d).f17112B;
        if (y2 == null || (V0 = y2.V0()) == null) {
            return null;
        }
        return V0.f17066B;
    }

    @Override // w0.InterfaceC1650t
    public final long o(InterfaceC1650t interfaceC1650t, long j5) {
        return b(interfaceC1650t, j5);
    }
}
