package L2;

import e4.AbstractC0691c;
import f0.C0702f;
import g0.C0735l;
import h1.C0792h;
import l0.AbstractC0944b;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.AbstractC1628W;
import w0.AbstractC1629X;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1642l;
import w0.InterfaceC1647q;
import y0.F;
import y0.InterfaceC1762o;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class y extends Z.n implements InterfaceC1762o, InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public AbstractC0944b f4976A;

    /* renamed from: B, reason: collision with root package name */
    public Z.c f4977B;

    /* renamed from: C, reason: collision with root package name */
    public InterfaceC1642l f4978C;

    /* renamed from: D, reason: collision with root package name */
    public float f4979D;

    /* renamed from: E, reason: collision with root package name */
    public C0735l f4980E;

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    public final long P0(long j5) {
        if (C0702f.e(j5)) {
            return 0L;
        }
        long h5 = this.f4976A.h();
        if (h5 == 9205357640488583168L) {
            return j5;
        }
        float d5 = C0702f.d(h5);
        if (Float.isInfinite(d5) || Float.isNaN(d5)) {
            d5 = C0702f.d(j5);
        }
        float b5 = C0702f.b(h5);
        if (Float.isInfinite(b5) || Float.isNaN(b5)) {
            b5 = C0702f.b(j5);
        }
        long i5 = AbstractC0691c.i(d5, b5);
        long a5 = this.f4978C.a(i5, j5);
        long j6 = AbstractC1628W.f16045a;
        if (a5 == j6) {
            e3.d.Y("ScaleFactor is unspecified");
            throw null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (a5 >> 32));
        if (!Float.isInfinite(intBitsToFloat) && !Float.isNaN(intBitsToFloat)) {
            if (a5 == j6) {
                e3.d.Y("ScaleFactor is unspecified");
                throw null;
            }
            float intBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & a5));
            if (!Float.isInfinite(intBitsToFloat2) && !Float.isNaN(intBitsToFloat2)) {
                return AbstractC1629X.i(i5, a5);
            }
        }
        return j5;
    }

    public final long Q0(long j5) {
        float j6;
        int i5;
        float p4;
        boolean f5 = T0.a.f(j5);
        boolean e5 = T0.a.e(j5);
        if (f5 && e5) {
            return j5;
        }
        boolean z4 = T0.a.d(j5) && T0.a.c(j5);
        long h5 = this.f4976A.h();
        if (h5 == 9205357640488583168L) {
            return z4 ? T0.a.a(j5, T0.a.h(j5), 0, T0.a.g(j5), 0, 10) : j5;
        }
        if (z4 && (f5 || e5)) {
            j6 = T0.a.h(j5);
            i5 = T0.a.g(j5);
        } else {
            float d5 = C0702f.d(h5);
            float b5 = C0702f.b(h5);
            if (Float.isInfinite(d5) || Float.isNaN(d5)) {
                j6 = T0.a.j(j5);
            } else {
                W2.e eVar = E.f4902b;
                j6 = m4.d.p(d5, T0.a.j(j5), T0.a.h(j5));
            }
            if (!Float.isInfinite(b5) && !Float.isNaN(b5)) {
                W2.e eVar2 = E.f4902b;
                p4 = m4.d.p(b5, T0.a.i(j5), T0.a.g(j5));
                long P02 = P0(AbstractC0691c.i(j6, p4));
                return T0.a.a(j5, J2.a.N(j5, E3.a.g0(C0702f.d(P02))), 0, J2.a.M(j5, E3.a.g0(C0702f.b(P02))), 0, 10);
            }
            i5 = T0.a.i(j5);
        }
        p4 = i5;
        long P022 = P0(AbstractC0691c.i(j6, p4));
        return T0.a.a(j5, J2.a.N(j5, E3.a.g0(C0702f.d(P022))), 0, J2.a.M(j5, E3.a.g0(C0702f.b(P022))), 0, 10);
    }

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (this.f4976A.h() == 9205357640488583168L) {
            return interfaceC1615I.c(i5);
        }
        int c5 = interfaceC1615I.c(T0.a.h(Q0(J2.a.t(i5, 0, 13))));
        return Math.max(E3.a.g0(C0702f.b(P0(AbstractC0691c.i(i5, c5)))), c5);
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (this.f4976A.h() == 9205357640488583168L) {
            return interfaceC1615I.e0(i5);
        }
        int e02 = interfaceC1615I.e0(T0.a.g(Q0(J2.a.t(0, i5, 7))));
        return Math.max(E3.a.g0(C0702f.d(P0(AbstractC0691c.i(e02, i5)))), e02);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(Q0(j5));
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new v(b5, 1));
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (this.f4976A.h() == 9205357640488583168L) {
            return interfaceC1615I.g0(i5);
        }
        int g02 = interfaceC1615I.g0(T0.a.h(Q0(J2.a.t(i5, 0, 13))));
        return Math.max(E3.a.g0(C0702f.b(P0(AbstractC0691c.i(i5, g02)))), g02);
    }

    @Override // y0.InterfaceC1762o
    public final void g(F f5) {
        long P02 = P0(f5.f16988n.d());
        Z.c cVar = this.f4977B;
        W2.e eVar = E.f4902b;
        long d5 = q0.c.d(E3.a.g0(C0702f.d(P02)), E3.a.g0(C0702f.b(P02)));
        long d6 = f5.f16988n.d();
        long a5 = cVar.a(d5, q0.c.d(E3.a.g0(C0702f.d(d6)), E3.a.g0(C0702f.b(d6))), f5.getLayoutDirection());
        float f6 = (int) (a5 >> 32);
        float f7 = (int) (a5 & 4294967295L);
        ((C0792h) f5.f16988n.f9974o.f450o).y(f6, f7);
        this.f4976A.g(f5, P02, this.f4979D, this.f4980E);
        ((C0792h) f5.f16988n.f9974o.f450o).y(-f6, -f7);
        f5.b();
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        if (this.f4976A.h() == 9205357640488583168L) {
            return interfaceC1615I.a0(i5);
        }
        int a02 = interfaceC1615I.a0(T0.a.g(Q0(J2.a.t(0, i5, 7))));
        return Math.max(E3.a.g0(C0702f.d(P0(AbstractC0691c.i(a02, i5)))), a02);
    }
}
