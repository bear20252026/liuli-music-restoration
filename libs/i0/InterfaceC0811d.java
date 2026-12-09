package i0;

import B2.C;
import T0.k;
import e4.AbstractC0691c;
import f0.C0699c;
import f0.C0702f;
import g0.AbstractC0739p;
import g0.C0730g;
import g0.C0732i;
import g0.C0735l;
import g0.J;
import g0.P;
import g0.V;

/* renamed from: i0.d */
/* loaded from: classes.dex */
public interface InterfaceC0811d extends T0.b {
    static void A0(InterfaceC0811d interfaceC0811d, C0730g c0730g, long j5, long j6, long j7, float f5, C0735l c0735l, int i5, int i6) {
        interfaceC0811d.u(c0730g, (i6 & 2) != 0 ? 0L : j5, j6, 0L, (i6 & 16) != 0 ? j6 : j7, (i6 & 32) != 0 ? 1.0f : f5, C0814g.f9978a, c0735l, 3, (i6 & 512) != 0 ? 1 : i5);
    }

    static long B0(long j5, long j6) {
        return AbstractC0691c.i(C0702f.d(j5) - C0699c.d(j6), C0702f.b(j5) - C0699c.e(j6));
    }

    static void C0(InterfaceC0811d interfaceC0811d, long j5, long j6, long j7, long j8, int i5) {
        long j9 = (i5 & 2) != 0 ? 0L : j6;
        interfaceC0811d.p(j5, j9, (i5 & 4) != 0 ? B0(interfaceC0811d.d(), j9) : j7, j8, C0814g.f9978a, 1.0f, null, 3);
    }

    static void E(InterfaceC0811d interfaceC0811d, AbstractC0739p abstractC0739p, long j5, long j6, long j7, AbstractC0812e abstractC0812e, int i5) {
        long j8 = (i5 & 2) != 0 ? 0L : j5;
        interfaceC0811d.t(abstractC0739p, j8, (i5 & 4) != 0 ? B0(interfaceC0811d.d(), j8) : j6, j7, 1.0f, (i5 & 32) != 0 ? C0814g.f9978a : abstractC0812e, null, 3);
    }

    static /* synthetic */ void c0(InterfaceC0811d interfaceC0811d, long j5, long j6, long j7, float f5, int i5) {
        long j8 = (i5 & 2) != 0 ? 0L : j6;
        interfaceC0811d.r0(j5, j8, (i5 & 4) != 0 ? B0(interfaceC0811d.d(), j8) : j7, (i5 & 8) != 0 ? 1.0f : f5, C0814g.f9978a, null, (i5 & 64) != 0 ? 3 : 0);
    }

    static /* synthetic */ void f0(InterfaceC0811d interfaceC0811d, P p4, float f5, long j5, int i5) {
        if ((i5 & 2) != 0) {
            f5 = C0702f.c(interfaceC0811d.d()) / 2.0f;
        }
        float f6 = f5;
        if ((i5 & 4) != 0) {
            j5 = interfaceC0811d.Y();
        }
        interfaceC0811d.G(p4, f6, j5, 1.0f, C0814g.f9978a, null, 3);
    }

    static /* synthetic */ void l0(InterfaceC0811d interfaceC0811d, long j5, float f5, long j6, C0815h c0815h, int i5) {
        interfaceC0811d.R(j5, f5, (i5 & 4) != 0 ? interfaceC0811d.Y() : j6, 1.0f, (i5 & 16) != 0 ? C0814g.f9978a : c0815h, null, 3);
    }

    static /* synthetic */ void s(InterfaceC0811d interfaceC0811d, C0732i c0732i, long j5, C0815h c0815h, int i5) {
        AbstractC0812e abstractC0812e = c0815h;
        if ((i5 & 8) != 0) {
            abstractC0812e = C0814g.f9978a;
        }
        interfaceC0811d.V(c0732i, j5, 1.0f, abstractC0812e, null, 3);
    }

    static /* synthetic */ void t0(InterfaceC0811d interfaceC0811d, AbstractC0739p abstractC0739p, long j5, long j6, float f5, AbstractC0812e abstractC0812e, int i5, int i6) {
        long j7 = (i6 & 2) != 0 ? 0L : j5;
        interfaceC0811d.j(abstractC0739p, j7, (i6 & 4) != 0 ? B0(interfaceC0811d.d(), j7) : j6, (i6 & 8) != 0 ? 1.0f : f5, (i6 & 16) != 0 ? C0814g.f9978a : abstractC0812e, null, (i6 & 64) != 0 ? 3 : i5);
    }

    static /* synthetic */ void y(InterfaceC0811d interfaceC0811d, J j5, AbstractC0739p abstractC0739p, float f5, C0815h c0815h, int i5) {
        if ((i5 & 4) != 0) {
            f5 = 1.0f;
        }
        float f6 = f5;
        AbstractC0812e abstractC0812e = c0815h;
        if ((i5 & 8) != 0) {
            abstractC0812e = C0814g.f9978a;
        }
        interfaceC0811d.O(j5, abstractC0739p, f6, abstractC0812e, null, (i5 & 32) != 0 ? 3 : 0);
    }

    void F(C0730g c0730g, long j5, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void G(P p4, float f5, long j5, float f6, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    C H();

    void I(long j5, long j6, long j7, float f5, int i5, float f6, C0735l c0735l, int i6);

    void O(J j5, AbstractC0739p abstractC0739p, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void R(long j5, float f5, long j6, float f6, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void V(J j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void W(V v4, long j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    default long Y() {
        return AbstractC0691c.t(H().P());
    }

    default long d() {
        return H().P();
    }

    k getLayoutDirection();

    void j(AbstractC0739p abstractC0739p, long j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void m0(long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void o0(long j5, float f5, float f6, long j6, long j7, float f7, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void p(long j5, long j6, long j7, long j8, AbstractC0812e abstractC0812e, float f5, C0735l c0735l, int i5);

    void r0(long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void t(AbstractC0739p abstractC0739p, long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5);

    void u(C0730g c0730g, long j5, long j6, long j7, long j8, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5, int i6);
}
