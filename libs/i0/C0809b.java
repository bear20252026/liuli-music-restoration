package i0;

import B2.C;
import C3.l;
import T0.k;
import android.graphics.Paint;
import android.graphics.Shader;
import f0.AbstractC0697a;
import f0.C0699c;
import f0.C0702f;
import g0.AbstractC0739p;
import g0.C0730g;
import g0.C0735l;
import g0.C0743u;
import g0.J;
import g0.L;
import g0.P;
import g0.V;
import g0.r;
import x1.q;

/* renamed from: i0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0809b implements InterfaceC0811d {

    /* renamed from: n, reason: collision with root package name */
    public final C0808a f9973n;

    /* renamed from: o, reason: collision with root package name */
    public final C f9974o;

    /* renamed from: p, reason: collision with root package name */
    public q f9975p;

    /* renamed from: q, reason: collision with root package name */
    public q f9976q;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i0.a] */
    /* JADX WARN: Type inference failed for: r3v0, types: [g0.r, java.lang.Object] */
    public C0809b() {
        T0.c cVar = AbstractC0810c.f9977a;
        k kVar = k.f7205n;
        ?? obj = new Object();
        ?? obj2 = new Object();
        obj2.f9969a = cVar;
        obj2.f9970b = kVar;
        obj2.f9971c = obj;
        obj2.f9972d = 0L;
        this.f9973n = obj2;
        this.f9974o = new C(this);
    }

    public static q b(C0809b c0809b, long j5, AbstractC0812e abstractC0812e, float f5, C0735l c0735l, int i5) {
        q e5 = c0809b.e(abstractC0812e);
        if (f5 != 1.0f) {
            j5 = C0743u.c(C0743u.e(j5) * f5, j5);
        }
        if (!C0743u.d(L.c(((Paint) e5.f16700o).getColor()), j5)) {
            e5.j(j5);
        }
        if (((Shader) e5.f16701p) != null) {
            e5.o(null);
        }
        if (!l.a((C0735l) e5.f16702q, c0735l)) {
            e5.k(c0735l);
        }
        if (!L.p(e5.f16699n, i5)) {
            e5.i(i5);
        }
        if (!L.r(((Paint) e5.f16700o).isFilterBitmap() ? 1 : 0, 1)) {
            e5.n(1);
        }
        return e5;
    }

    @Override // i0.InterfaceC0811d
    public final void F(C0730g c0730g, long j5, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.o(c0730g, j5, c(null, abstractC0812e, f5, c0735l, i5, 1));
    }

    @Override // i0.InterfaceC0811d
    public final void G(P p4, float f5, long j5, float f6, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.k(f5, j5, c(p4, abstractC0812e, f6, c0735l, i5, 1));
    }

    @Override // i0.InterfaceC0811d
    public final C H() {
        return this.f9974o;
    }

    @Override // i0.InterfaceC0811d
    public final void I(long j5, long j6, long j7, float f5, int i5, float f6, C0735l c0735l, int i6) {
        r rVar = this.f9973n.f9971c;
        q qVar = this.f9976q;
        if (qVar == null) {
            qVar = L.g();
            qVar.s(1);
            this.f9976q = qVar;
        }
        q qVar2 = qVar;
        long c5 = f6 == 1.0f ? j5 : C0743u.c(C0743u.e(j5) * f6, j5);
        if (!C0743u.d(L.c(((Paint) qVar2.f16700o).getColor()), c5)) {
            qVar2.j(c5);
        }
        if (((Shader) qVar2.f16701p) != null) {
            qVar2.o(null);
        }
        if (!l.a((C0735l) qVar2.f16702q, c0735l)) {
            qVar2.k(c0735l);
        }
        if (!L.p(qVar2.f16699n, i6)) {
            qVar2.i(i6);
        }
        Paint paint = (Paint) qVar2.f16700o;
        if (paint.getStrokeWidth() != f5) {
            qVar2.r(f5);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) qVar2.f16700o).setStrokeMiter(4.0f);
        }
        if (!L.s(qVar2.f(), i5)) {
            qVar2.p(i5);
        }
        if (!L.t(qVar2.g(), 0)) {
            qVar2.q(0);
        }
        if (!l.a(null, null)) {
            ((Paint) qVar2.f16700o).setPathEffect(null);
        }
        if (!L.r(paint.isFilterBitmap() ? 1 : 0, 1)) {
            qVar2.n(1);
        }
        rVar.u(j6, j7, qVar2);
    }

    @Override // i0.InterfaceC0811d
    public final void O(J j5, AbstractC0739p abstractC0739p, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.b(j5, c(abstractC0739p, abstractC0812e, f5, c0735l, i5, 1));
    }

    @Override // i0.InterfaceC0811d
    public final void R(long j5, float f5, long j6, float f6, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.k(f5, j6, b(this, j5, abstractC0812e, f6, c0735l, i5));
    }

    @Override // i0.InterfaceC0811d
    public final void V(J j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.b(j5, b(this, j6, abstractC0812e, f5, c0735l, i5));
    }

    @Override // i0.InterfaceC0811d
    public final void W(V v4, long j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.t(C0699c.d(j5), C0699c.e(j5), C0702f.d(j6) + C0699c.d(j5), C0702f.b(j6) + C0699c.e(j5), 0.0f, 360.0f, true, c(v4, abstractC0812e, f5, c0735l, i5, 1));
    }

    @Override // T0.b
    public final float a() {
        return this.f9973n.f9969a.a();
    }

    public final q c(AbstractC0739p abstractC0739p, AbstractC0812e abstractC0812e, float f5, C0735l c0735l, int i5, int i6) {
        q e5 = e(abstractC0812e);
        if (abstractC0739p != null) {
            abstractC0739p.a(f5, d(), e5);
        } else {
            if (((Shader) e5.f16701p) != null) {
                e5.o(null);
            }
            long c5 = L.c(((Paint) e5.f16700o).getColor());
            long j5 = C0743u.f9682b;
            if (!C0743u.d(c5, j5)) {
                e5.j(j5);
            }
            if (((Paint) e5.f16700o).getAlpha() / 255.0f != f5) {
                e5.h(f5);
            }
        }
        if (!l.a((C0735l) e5.f16702q, c0735l)) {
            e5.k(c0735l);
        }
        if (!L.p(e5.f16699n, i5)) {
            e5.i(i5);
        }
        if (!L.r(((Paint) e5.f16700o).isFilterBitmap() ? 1 : 0, i6)) {
            e5.n(i6);
        }
        return e5;
    }

    public final q e(AbstractC0812e abstractC0812e) {
        if (l.a(abstractC0812e, C0814g.f9978a)) {
            q qVar = this.f9975p;
            if (qVar != null) {
                return qVar;
            }
            q g5 = L.g();
            g5.s(0);
            this.f9975p = g5;
            return g5;
        }
        if (!(abstractC0812e instanceof C0815h)) {
            throw new RuntimeException();
        }
        q qVar2 = this.f9976q;
        if (qVar2 == null) {
            qVar2 = L.g();
            qVar2.s(1);
            this.f9976q = qVar2;
        }
        Paint paint = (Paint) qVar2.f16700o;
        float strokeWidth = paint.getStrokeWidth();
        C0815h c0815h = (C0815h) abstractC0812e;
        float f5 = c0815h.f9979a;
        if (strokeWidth != f5) {
            qVar2.r(f5);
        }
        int f6 = qVar2.f();
        int i5 = c0815h.f9981c;
        if (!L.s(f6, i5)) {
            qVar2.p(i5);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f7 = c0815h.f9980b;
        if (strokeMiter != f7) {
            ((Paint) qVar2.f16700o).setStrokeMiter(f7);
        }
        int g6 = qVar2.g();
        int i6 = c0815h.f9982d;
        if (!L.t(g6, i6)) {
            qVar2.q(i6);
        }
        if (!l.a(null, null)) {
            ((Paint) qVar2.f16700o).setPathEffect(null);
        }
        return qVar2;
    }

    @Override // i0.InterfaceC0811d
    public final k getLayoutDirection() {
        return this.f9973n.f9970b;
    }

    @Override // i0.InterfaceC0811d
    public final void j(AbstractC0739p abstractC0739p, long j5, long j6, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.g(C0699c.d(j5), C0699c.e(j5), C0702f.d(j6) + C0699c.d(j5), C0702f.b(j6) + C0699c.e(j5), c(abstractC0739p, abstractC0812e, f5, c0735l, i5, 1));
    }

    @Override // i0.InterfaceC0811d
    public final void m0(long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.q(C0699c.d(j6), C0699c.e(j6), C0702f.d(j7) + C0699c.d(j6), C0702f.b(j7) + C0699c.e(j6), b(this, j5, abstractC0812e, f5, c0735l, i5));
    }

    @Override // i0.InterfaceC0811d
    public final void o0(long j5, float f5, float f6, long j6, long j7, float f7, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.t(C0699c.d(j6), C0699c.e(j6), C0702f.d(j7) + C0699c.d(j6), C0702f.b(j7) + C0699c.e(j6), f5, f6, false, b(this, j5, abstractC0812e, f7, c0735l, i5));
    }

    @Override // i0.InterfaceC0811d
    public final void p(long j5, long j6, long j7, long j8, AbstractC0812e abstractC0812e, float f5, C0735l c0735l, int i5) {
        this.f9973n.f9971c.d(C0699c.d(j6), C0699c.e(j6), C0702f.d(j7) + C0699c.d(j6), C0702f.b(j7) + C0699c.e(j6), AbstractC0697a.b(j8), AbstractC0697a.c(j8), b(this, j5, abstractC0812e, f5, c0735l, i5));
    }

    @Override // T0.b
    public final float r() {
        return this.f9973n.f9969a.r();
    }

    @Override // i0.InterfaceC0811d
    public final void r0(long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.g(C0699c.d(j6), C0699c.e(j6), C0702f.d(j7) + C0699c.d(j6), C0702f.b(j7) + C0699c.e(j6), b(this, j5, abstractC0812e, f5, c0735l, i5));
    }

    @Override // i0.InterfaceC0811d
    public final void t(AbstractC0739p abstractC0739p, long j5, long j6, long j7, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5) {
        this.f9973n.f9971c.d(C0699c.d(j5), C0699c.e(j5), C0702f.d(j6) + C0699c.d(j5), C0702f.b(j6) + C0699c.e(j5), AbstractC0697a.b(j7), AbstractC0697a.c(j7), c(abstractC0739p, abstractC0812e, f5, c0735l, i5, 1));
    }

    @Override // i0.InterfaceC0811d
    public final void u(C0730g c0730g, long j5, long j6, long j7, long j8, float f5, AbstractC0812e abstractC0812e, C0735l c0735l, int i5, int i6) {
        this.f9973n.f9971c.f(c0730g, j5, j6, j7, j8, c(null, abstractC0812e, f5, c0735l, i5, i6));
    }
}
