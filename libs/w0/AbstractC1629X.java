package w0;

import N.C0346d;
import N.C0364m;
import N.C0368o;
import N.C0372q;
import N.C0374r0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0700d;
import f0.C0702f;
import f1.AbstractC0703a;
import p3.C1305m;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* renamed from: w0.X, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1629X {

    /* renamed from: a, reason: collision with root package name */
    public static final C1619M f16047a = new C1619M(4);

    public static final long a(float f5, float f6) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32);
        int i5 = AbstractC1628W.f16046b;
        return floatToRawIntBits;
    }

    public static final void b(Z.o oVar, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1298353104);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(oVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(eVar) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            Object N4 = c0372q.N();
            if (N4 == C0364m.f5651a) {
                N4 = new a0(C1619M.f16027o);
                c0372q.h0(N4);
            }
            c((a0) N4, oVar, eVar, c0372q, (i6 << 3) & 1008);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new G.L(oVar, eVar, i5, 2);
        }
    }

    public static final void c(a0 a0Var, Z.o oVar, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-511989831);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(a0Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(oVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(eVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            int i7 = c0372q.f5679P;
            C0368o T3 = C0346d.T(c0372q);
            Z.o d5 = Z.a.d(c0372q, oVar);
            InterfaceC0365m0 n5 = c0372q.n();
            C1761n c1761n = C1761n.f17183q;
            if (!(c0372q.f5680a instanceof InterfaceC0348e)) {
                C0346d.K();
                throw null;
            }
            c0372q.b0();
            if (c0372q.f5678O) {
                c0372q.m(c1761n);
            } else {
                c0372q.k0();
            }
            C0346d.Y(a0Var.f16053c, c0372q, a0Var);
            C0346d.Y(a0Var.f16054d, c0372q, T3);
            C0346d.Y(a0Var.f16055e, c0372q, eVar);
            InterfaceC1757j.f17178l.getClass();
            C0346d.Y(C1756i.f17173d, c0372q, n5);
            C0346d.Y(C1756i.f17172c, c0372q, d5);
            C1755h c1755h = C1756i.f17175f;
            if (c0372q.f5678O || !C3.l.a(c0372q.N(), Integer.valueOf(i7))) {
                AbstractC0703a.l(i7, c0372q, i7, c1755h);
            }
            c0372q.q(true);
            if (c0372q.D()) {
                c0372q.X(-26502501);
                c0372q.q(false);
            } else {
                c0372q.X(-26580342);
                boolean i8 = c0372q.i(a0Var);
                Object N4 = c0372q.N();
                if (i8 || N4 == C0364m.f5651a) {
                    N4 = new C1305m(8, a0Var);
                    c0372q.h0(N4);
                }
                C0346d.g((B3.a) N4, c0372q);
                c0372q.q(false);
            }
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C.K(a0Var, oVar, eVar, i5, 7);
        }
    }

    public static final C0700d d(InterfaceC1650t interfaceC1650t) {
        InterfaceC1650t i5 = interfaceC1650t.i();
        return i5 != null ? i5.N(interfaceC1650t, true) : new C0700d(0.0f, 0.0f, (int) (interfaceC1650t.X() >> 32), (int) (interfaceC1650t.X() & 4294967295L));
    }

    public static final C0700d e(InterfaceC1650t interfaceC1650t) {
        InterfaceC1650t g5 = g(interfaceC1650t);
        float X3 = (int) (g5.X() >> 32);
        float X4 = (int) (g5.X() & 4294967295L);
        C0700d N4 = g(interfaceC1650t).N(interfaceC1650t, true);
        float f5 = N4.f9517a;
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > X3) {
            f5 = X3;
        }
        float f6 = N4.f9518b;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f6 > X4) {
            f6 = X4;
        }
        float f7 = N4.f9519c;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        if (f7 <= X3) {
            X3 = f7;
        }
        float f8 = N4.f9520d;
        float f9 = f8 >= 0.0f ? f8 : 0.0f;
        if (f9 <= X4) {
            X4 = f9;
        }
        if (f5 == X3 || f6 == X4) {
            return C0700d.f9516e;
        }
        long g6 = g5.g(e3.d.r(f5, f6));
        long g7 = g5.g(e3.d.r(X3, f6));
        long g8 = g5.g(e3.d.r(X3, X4));
        long g9 = g5.g(e3.d.r(f5, X4));
        float d5 = C0699c.d(g6);
        float d6 = C0699c.d(g7);
        float d7 = C0699c.d(g9);
        float d8 = C0699c.d(g8);
        float min = Math.min(d5, Math.min(d6, Math.min(d7, d8)));
        float max = Math.max(d5, Math.max(d6, Math.max(d7, d8)));
        float e5 = C0699c.e(g6);
        float e6 = C0699c.e(g7);
        float e7 = C0699c.e(g9);
        float e8 = C0699c.e(g8);
        return new C0700d(min, Math.min(e5, Math.min(e6, Math.min(e7, e8))), max, Math.max(e5, Math.max(e6, Math.max(e7, e8))));
    }

    public static final boolean f(int i5, int i6) {
        return i5 == i6;
    }

    public static final InterfaceC1650t g(InterfaceC1650t interfaceC1650t) {
        InterfaceC1650t interfaceC1650t2;
        InterfaceC1650t i5 = interfaceC1650t.i();
        while (true) {
            InterfaceC1650t interfaceC1650t3 = i5;
            interfaceC1650t2 = interfaceC1650t;
            interfaceC1650t = interfaceC1650t3;
            if (interfaceC1650t == null) {
                break;
            }
            i5 = interfaceC1650t.i();
        }
        y0.Y y2 = interfaceC1650t2 instanceof y0.Y ? (y0.Y) interfaceC1650t2 : null;
        if (y2 == null) {
            return interfaceC1650t2;
        }
        y0.Y y4 = y2.f17112B;
        while (true) {
            y0.Y y5 = y4;
            y0.Y y6 = y2;
            y2 = y5;
            if (y2 == null) {
                return y6;
            }
            y4 = y2.f17112B;
        }
    }

    public static final y0.N h(y0.N n5) {
        y0.D d5 = n5.f17069y.f17128y;
        while (true) {
            y0.D s5 = d5.s();
            y0.D d6 = null;
            if ((s5 != null ? s5.f16967p : null) == null) {
                y0.N V0 = ((y0.Y) d5.I.f5731d).V0();
                C3.l.c(V0);
                return V0;
            }
            y0.D s6 = d5.s();
            if (s6 != null) {
                d6 = s6.f16967p;
            }
            C3.l.c(d6);
            y0.D s7 = d5.s();
            C3.l.c(s7);
            d5 = s7.f16967p;
            C3.l.c(d5);
        }
    }

    public static final long i(long j5, long j6) {
        float d5 = C0702f.d(j5);
        long j7 = AbstractC1628W.f16045a;
        if (j6 == j7) {
            e3.d.Y("ScaleFactor is unspecified");
            throw null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32)) * d5;
        float b5 = C0702f.b(j5);
        if (j6 != j7) {
            return AbstractC0691c.i(intBitsToFloat, Float.intBitsToFloat((int) (j6 & 4294967295L)) * b5);
        }
        e3.d.Y("ScaleFactor is unspecified");
        throw null;
    }
}
