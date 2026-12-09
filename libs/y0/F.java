package y0;

import android.graphics.Paint;
import g0.AbstractC0739p;
import g0.C0730g;
import g0.C0735l;
import i0.AbstractC0812e;
import i0.C0809b;
import i0.InterfaceC0811d;
import j0.C0839b;
import z0.C1842s;

/* loaded from: classes.dex */
public final class F implements InterfaceC0811d {

    /* renamed from: n, reason: collision with root package name */
    public final C0809b f16988n = new C0809b();

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC1762o f16989o;

    @Override // T0.b
    public final long A(long j5) {
        return this.f16988n.A(j5);
    }

    @Override // T0.b
    public final float B(float f5) {
        return this.f16988n.a() * f5;
    }

    @Override // i0.InterfaceC0811d
    public final void F(C0730g c0730g, long j5, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.F(c0730g, j5, f5, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final void G(g0.P p4, float f5, long j5, float f6, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.G(p4, f5, j5, f6, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final B2.C H() {
        return this.f16988n.f9974o;
    }

    @Override // i0.InterfaceC0811d
    public final void I(long j5, long j6, long j7, float f5, int i5, float f6, C0735l c0735l, int i6) {
        this.f16988n.I(j5, j6, j7, f5, i5, f6, c0735l, i6);
    }

    @Override // T0.b
    public final float L(long j5) {
        return this.f16988n.L(j5);
    }

    @Override // i0.InterfaceC0811d
    public final void O(g0.J j5, AbstractC0739p abstractC0739p, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.O(j5, abstractC0739p, f5, abstractC0812e, c0735l, i5);
    }

    @Override // T0.b
    public final int Q(float f5) {
        return this.f16988n.Q(f5);
    }

    @Override // i0.InterfaceC0811d
    public final void R(long j5, float f5, long j6, float f6, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.R(j5, f5, j6, f6, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final void V(g0.J j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.V(j5, j6, f5, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final void W(g0.V v4, long j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.W(v4, j5, j6, f5, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final long Y() {
        return this.f16988n.Y();
    }

    @Override // T0.b
    public final float a() {
        return this.f16988n.a();
    }

    public final void b() {
        C0809b c0809b = this.f16988n;
        g0.r I = c0809b.f9974o.I();
        InterfaceC1759l interfaceC1759l = this.f16989o;
        C3.l.c(interfaceC1759l);
        Z.n nVar = (Z.n) interfaceC1759l;
        Z.n nVar2 = nVar.f7933n.f7938s;
        if (nVar2 != null && (nVar2.f7936q & 4) != 0) {
            while (nVar2 != null) {
                int i5 = nVar2.f7935p;
                if ((i5 & 2) != 0) {
                    break;
                } else if ((i5 & 4) != 0) {
                    break;
                } else {
                    nVar2 = nVar2.f7938s;
                }
            }
        }
        nVar2 = null;
        if (nVar2 == null) {
            Y r5 = AbstractC1753f.r(interfaceC1759l, 4);
            if (r5.X0() == nVar.f7933n) {
                r5 = r5.f17111A;
                C3.l.c(r5);
            }
            r5.j1(I, (C0839b) c0809b.f9974o.f451p);
            return;
        }
        P.d dVar = null;
        while (nVar2 != null) {
            if (nVar2 instanceof InterfaceC1762o) {
                InterfaceC1762o interfaceC1762o = (InterfaceC1762o) nVar2;
                C0839b c0839b = (C0839b) c0809b.f9974o.f451p;
                Y r6 = AbstractC1753f.r(interfaceC1762o, 4);
                long U4 = q0.c.U(r6.f16036p);
                D d5 = r6.f17128y;
                d5.getClass();
                ((C1842s) G.a(d5)).getSharedDrawScope().c(I, U4, r6, interfaceC1762o, c0839b);
            } else if ((nVar2.f7935p & 4) != 0 && (nVar2 instanceof AbstractC1760m)) {
                int i6 = 0;
                for (Z.n nVar3 = ((AbstractC1760m) nVar2).f17180B; nVar3 != null; nVar3 = nVar3.f7938s) {
                    if ((nVar3.f7935p & 4) != 0) {
                        i6++;
                        if (i6 == 1) {
                            nVar2 = nVar3;
                        } else {
                            if (dVar == null) {
                                dVar = new P.d(new Z.n[16]);
                            }
                            if (nVar2 != null) {
                                dVar.b(nVar2);
                                nVar2 = null;
                            }
                            dVar.b(nVar3);
                        }
                    }
                }
                if (i6 == 1) {
                }
            }
            nVar2 = AbstractC1753f.f(dVar);
        }
    }

    public final void c(g0.r rVar, long j5, Y y2, InterfaceC1762o interfaceC1762o, C0839b c0839b) {
        InterfaceC1762o interfaceC1762o2 = this.f16989o;
        this.f16989o = interfaceC1762o;
        T0.k kVar = y2.f17128y.f16952E;
        C0809b c0809b = this.f16988n;
        T0.b M4 = c0809b.f9974o.M();
        B2.C c5 = c0809b.f9974o;
        T0.k O4 = c5.O();
        g0.r I = c5.I();
        long P4 = c5.P();
        C0839b c0839b2 = (C0839b) c5.f451p;
        c5.X(y2);
        c5.Z(kVar);
        c5.W(rVar);
        c5.b0(j5);
        c5.f451p = c0839b;
        rVar.n();
        try {
            interfaceC1762o.g(this);
            rVar.m();
            c5.X(M4);
            c5.Z(O4);
            c5.W(I);
            c5.b0(P4);
            c5.f451p = c0839b2;
            this.f16989o = interfaceC1762o2;
        } catch (Throwable th) {
            rVar.m();
            c5.X(M4);
            c5.Z(O4);
            c5.W(I);
            c5.b0(P4);
            c5.f451p = c0839b2;
            throw th;
        }
    }

    @Override // i0.InterfaceC0811d
    public final long d() {
        return this.f16988n.d();
    }

    @Override // T0.b
    public final long d0(long j5) {
        return this.f16988n.d0(j5);
    }

    public final void e(AbstractC0739p abstractC0739p, long j5, long j6, float f5, int i5, float f6, C0735l c0735l, int i6) {
        C0809b c0809b = this.f16988n;
        g0.r rVar = c0809b.f9973n.f9971c;
        x1.q qVar = c0809b.f9976q;
        if (qVar == null) {
            qVar = g0.L.g();
            qVar.s(1);
            c0809b.f9976q = qVar;
        }
        if (abstractC0739p != null) {
            abstractC0739p.a(f6, c0809b.d(), qVar);
        } else if (((Paint) qVar.f16700o).getAlpha() / 255.0f != f6) {
            qVar.h(f6);
        }
        if (!C3.l.a((C0735l) qVar.f16702q, c0735l)) {
            qVar.k(c0735l);
        }
        if (!g0.L.p(qVar.f16699n, i6)) {
            qVar.i(i6);
        }
        Paint paint = (Paint) qVar.f16700o;
        if (paint.getStrokeWidth() != f5) {
            qVar.r(f5);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) qVar.f16700o).setStrokeMiter(4.0f);
        }
        if (!g0.L.s(qVar.f(), i5)) {
            qVar.p(i5);
        }
        if (!g0.L.t(qVar.g(), 0)) {
            qVar.q(0);
        }
        if (!C3.l.a(null, null)) {
            ((Paint) qVar.f16700o).setPathEffect(null);
        }
        if (!g0.L.r(paint.isFilterBitmap() ? 1 : 0, 1)) {
            qVar.n(1);
        }
        rVar.u(j5, j6, qVar);
    }

    @Override // i0.InterfaceC0811d
    public final T0.k getLayoutDirection() {
        return this.f16988n.f9973n.f9970b;
    }

    @Override // i0.InterfaceC0811d
    public final void j(AbstractC0739p abstractC0739p, long j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.j(abstractC0739p, j5, j6, f5, abstractC0812e, c0735l, i5);
    }

    @Override // T0.b
    public final float j0(long j5) {
        return this.f16988n.j0(j5);
    }

    @Override // i0.InterfaceC0811d
    public final void m0(long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.m0(j5, j6, j7, f5, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final void o0(long j5, float f5, float f6, long j6, long j7, float f7, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.o0(j5, f5, f6, j6, j7, f7, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final void p(long j5, long j6, long j7, long j8, AbstractC0812e abstractC0812e, float f5, C0735l c0735l, int i5) {
        this.f16988n.p(j5, j6, j7, j8, abstractC0812e, f5, c0735l, i5);
    }

    @Override // T0.b
    public final float r() {
        return this.f16988n.r();
    }

    @Override // i0.InterfaceC0811d
    public final void r0(long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.r0(j5, j6, j7, f5, abstractC0812e, c0735l, i5);
    }

    @Override // T0.b
    public final long s0(float f5) {
        return this.f16988n.s0(f5);
    }

    @Override // i0.InterfaceC0811d
    public final void t(AbstractC0739p abstractC0739p, long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f16988n.t(abstractC0739p, j5, j6, j7, f5, abstractC0812e, c0735l, i5);
    }

    @Override // i0.InterfaceC0811d
    public final void u(C0730g c0730g, long j5, long j6, long j7, long j8, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5, int i6) {
        this.f16988n.u(c0730g, j5, j6, j7, j8, f5, abstractC0812e, c0735l, i5, i6);
    }

    @Override // T0.b
    public final float y0(int i5) {
        return this.f16988n.y0(i5);
    }

    @Override // T0.b
    public final long z(float f5) {
        return this.f16988n.z(f5);
    }

    @Override // T0.b
    public final float z0(float f5) {
        return f5 / this.f16988n.a();
    }
}
