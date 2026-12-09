package m0;

import N.C0346d;
import N.C0351f0;
import N.C0357i0;
import N.V;
import f0.C0702f;
import f1.AbstractC0703a;
import g0.C0735l;
import h1.C0792h;
import i0.InterfaceC0811d;
import l0.AbstractC0944b;

/* renamed from: m0.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1019H extends AbstractC0944b {

    /* renamed from: r, reason: collision with root package name */
    public final C0357i0 f11677r;

    /* renamed from: s, reason: collision with root package name */
    public final C0357i0 f11678s;

    /* renamed from: t, reason: collision with root package name */
    public final C1015D f11679t;

    /* renamed from: u, reason: collision with root package name */
    public final C0351f0 f11680u;

    /* renamed from: v, reason: collision with root package name */
    public float f11681v;

    /* renamed from: w, reason: collision with root package name */
    public C0735l f11682w;

    /* renamed from: x, reason: collision with root package name */
    public int f11683x;

    public C1019H(C1022b c1022b) {
        C0702f c0702f = new C0702f(0L);
        V v4 = V.f5595s;
        this.f11677r = C0346d.Q(c0702f, v4);
        this.f11678s = C0346d.Q(Boolean.FALSE, v4);
        C1015D c1015d = new C1015D(c1022b);
        c1015d.f11658f = new A.b(27, this);
        this.f11679t = c1015d;
        this.f11680u = C0346d.O(0);
        this.f11681v = 1.0f;
        this.f11683x = -1;
    }

    @Override // l0.AbstractC0944b
    public final void c(float f5) {
        this.f11681v = f5;
    }

    @Override // l0.AbstractC0944b
    public final void e(C0735l c0735l) {
        this.f11682w = c0735l;
    }

    @Override // l0.AbstractC0944b
    public final long h() {
        return ((C0702f) this.f11677r.getValue()).f9529a;
    }

    @Override // l0.AbstractC0944b
    public final void i(InterfaceC0811d interfaceC0811d) {
        C0735l c0735l = this.f11682w;
        C1015D c1015d = this.f11679t;
        if (c0735l == null) {
            c0735l = (C0735l) c1015d.f11659g.getValue();
        }
        if (((Boolean) this.f11678s.getValue()).booleanValue() && interfaceC0811d.getLayoutDirection() == T0.k.f7206o) {
            long Y4 = interfaceC0811d.Y();
            B2.C H = interfaceC0811d.H();
            long P4 = H.P();
            H.I().n();
            try {
                ((C0792h) H.f450o).v(-1.0f, 1.0f, Y4);
                c1015d.e(interfaceC0811d, this.f11681v, c0735l);
            } finally {
                AbstractC0703a.o(H, P4);
            }
        } else {
            c1015d.e(interfaceC0811d, this.f11681v, c0735l);
        }
        this.f11683x = this.f11680u.j();
    }
}
