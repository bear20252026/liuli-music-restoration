package q;

import K.C0254k0;
import e1.AbstractC0672c;
import e4.AbstractC0691c;
import f0.AbstractC0697a;
import f0.C0700d;
import f0.C0701e;
import f0.C0702f;
import g0.AbstractC0739p;
import g0.C0743u;
import i0.C0814g;
import i0.InterfaceC0811d;
import y0.AbstractC1753f;
import y0.InterfaceC1762o;

/* renamed from: q.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1346o extends Z.n implements InterfaceC1762o, y0.a0 {

    /* renamed from: A, reason: collision with root package name */
    public long f13846A;

    /* renamed from: B, reason: collision with root package name */
    public AbstractC0739p f13847B;

    /* renamed from: C, reason: collision with root package name */
    public float f13848C;

    /* renamed from: D, reason: collision with root package name */
    public g0.S f13849D;

    /* renamed from: E, reason: collision with root package name */
    public long f13850E;

    /* renamed from: F, reason: collision with root package name */
    public T0.k f13851F;

    /* renamed from: G, reason: collision with root package name */
    public g0.I f13852G;
    public g0.S H;

    @Override // y0.a0
    public final void M() {
        this.f13850E = 9205357640488583168L;
        this.f13851F = null;
        this.f13852G = null;
        this.H = null;
        AbstractC1753f.m(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [C3.w, java.lang.Object] */
    @Override // y0.InterfaceC1762o
    public final void g(y0.F f5) {
        g0.J j5;
        if (this.f13849D == g0.L.f9599a) {
            if (!C0743u.d(this.f13846A, C0743u.f9687g)) {
                InterfaceC0811d.c0(f5, this.f13846A, 0L, 0L, 0.0f, 126);
            }
            AbstractC0739p abstractC0739p = this.f13847B;
            if (abstractC0739p != null) {
                InterfaceC0811d.t0(f5, abstractC0739p, 0L, 0L, this.f13848C, null, 0, 118);
            }
        } else {
            ?? obj = new Object();
            if (C0702f.a(f5.f16988n.d(), this.f13850E) && f5.getLayoutDirection() == this.f13851F && C3.l.a(this.H, this.f13849D)) {
                g0.I i5 = this.f13852G;
                C3.l.c(i5);
                obj.f1301n = i5;
            } else {
                AbstractC1753f.q(this, new C0254k0((Object) obj, this, f5, 4));
            }
            this.f13852G = (g0.I) obj.f1301n;
            this.f13850E = f5.f16988n.d();
            this.f13851F = f5.getLayoutDirection();
            this.H = this.f13849D;
            Object obj2 = obj.f1301n;
            C3.l.c(obj2);
            g0.I i6 = (g0.I) obj2;
            if (!C0743u.d(this.f13846A, C0743u.f9687g)) {
                g0.L.n(f5, i6, this.f13846A);
            }
            AbstractC0739p abstractC0739p2 = this.f13847B;
            if (abstractC0739p2 != null) {
                float f6 = this.f13848C;
                C0814g c0814g = C0814g.f9978a;
                if (i6 instanceof g0.G) {
                    C0700d c0700d = ((g0.G) i6).f9592a;
                    f5.j(abstractC0739p2, e3.d.r(c0700d.f9517a, c0700d.f9518b), AbstractC0691c.i(c0700d.d(), c0700d.c()), f6, c0814g, null, 3);
                } else {
                    if (i6 instanceof g0.H) {
                        g0.H h5 = (g0.H) i6;
                        j5 = h5.f9594b;
                        if (j5 == null) {
                            C0701e c0701e = h5.f9593a;
                            float b5 = AbstractC0697a.b(c0701e.f9528h);
                            f5.t(abstractC0739p2, e3.d.r(c0701e.f9521a, c0701e.f9522b), AbstractC0691c.i(c0701e.b(), c0701e.a()), AbstractC0672c.b(b5, b5), f6, c0814g, null, 3);
                        }
                    } else {
                        if (!(i6 instanceof g0.F)) {
                            throw new RuntimeException();
                        }
                        j5 = ((g0.F) i6).f9591a;
                    }
                    f5.O(j5, abstractC0739p2, f6, c0814g, null, 3);
                }
            }
        }
        f5.b();
    }
}
