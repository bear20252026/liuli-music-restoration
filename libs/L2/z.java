package L2;

import N.C0346d;
import N.C0349e0;
import N.C0351f0;
import N.C0357i0;
import N.V;
import android.os.SystemClock;
import e4.AbstractC0691c;
import f0.C0702f;
import g0.C0735l;
import h1.C0792h;
import i0.InterfaceC0811d;
import l0.AbstractC0944b;
import w0.AbstractC1629X;
import w0.InterfaceC1642l;

/* loaded from: classes.dex */
public final class z extends AbstractC0944b {

    /* renamed from: r, reason: collision with root package name */
    public AbstractC0944b f4983r;

    /* renamed from: s, reason: collision with root package name */
    public final AbstractC0944b f4984s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1642l f4985t;

    /* renamed from: u, reason: collision with root package name */
    public final int f4986u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f4987v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f4988w;

    /* renamed from: z, reason: collision with root package name */
    public boolean f4991z;

    /* renamed from: x, reason: collision with root package name */
    public final C0351f0 f4989x = C0346d.O(0);

    /* renamed from: y, reason: collision with root package name */
    public long f4990y = -1;

    /* renamed from: A, reason: collision with root package name */
    public final C0349e0 f4981A = C0346d.N(1.0f);

    /* renamed from: B, reason: collision with root package name */
    public final C0357i0 f4982B = C0346d.Q(null, V.f5595s);

    public z(AbstractC0944b abstractC0944b, AbstractC0944b abstractC0944b2, InterfaceC1642l interfaceC1642l, int i5, boolean z4, boolean z5) {
        this.f4983r = abstractC0944b;
        this.f4984s = abstractC0944b2;
        this.f4985t = interfaceC1642l;
        this.f4986u = i5;
        this.f4987v = z4;
        this.f4988w = z5;
    }

    @Override // l0.AbstractC0944b
    public final void c(float f5) {
        this.f4981A.k(f5);
    }

    @Override // l0.AbstractC0944b
    public final void e(C0735l c0735l) {
        this.f4982B.setValue(c0735l);
    }

    @Override // l0.AbstractC0944b
    public final long h() {
        AbstractC0944b abstractC0944b = this.f4983r;
        long h5 = abstractC0944b != null ? abstractC0944b.h() : 0L;
        AbstractC0944b abstractC0944b2 = this.f4984s;
        long h6 = abstractC0944b2 != null ? abstractC0944b2.h() : 0L;
        boolean z4 = h5 != 9205357640488583168L;
        boolean z5 = h6 != 9205357640488583168L;
        if (z4 && z5) {
            return AbstractC0691c.i(Math.max(C0702f.d(h5), C0702f.d(h6)), Math.max(C0702f.b(h5), C0702f.b(h6)));
        }
        if (this.f4988w) {
            if (z4) {
                return h5;
            }
            if (z5) {
                return h6;
            }
        }
        return 9205357640488583168L;
    }

    @Override // l0.AbstractC0944b
    public final void i(InterfaceC0811d interfaceC0811d) {
        boolean z4 = this.f4991z;
        C0349e0 c0349e0 = this.f4981A;
        AbstractC0944b abstractC0944b = this.f4984s;
        if (z4) {
            j(interfaceC0811d, abstractC0944b, c0349e0.j());
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f4990y == -1) {
            this.f4990y = uptimeMillis;
        }
        float f5 = ((float) (uptimeMillis - this.f4990y)) / this.f4986u;
        float j5 = c0349e0.j() * m4.d.p(f5, 0.0f, 1.0f);
        float j6 = this.f4987v ? c0349e0.j() - j5 : c0349e0.j();
        this.f4991z = f5 >= 1.0f;
        j(interfaceC0811d, this.f4983r, j6);
        j(interfaceC0811d, abstractC0944b, j5);
        if (this.f4991z) {
            this.f4983r = null;
        } else {
            C0351f0 c0351f0 = this.f4989x;
            c0351f0.k(c0351f0.j() + 1);
        }
    }

    public final void j(InterfaceC0811d interfaceC0811d, AbstractC0944b abstractC0944b, float f5) {
        if (abstractC0944b == null || f5 <= 0.0f) {
            return;
        }
        long d5 = interfaceC0811d.d();
        long h5 = abstractC0944b.h();
        long i5 = (h5 == 9205357640488583168L || C0702f.e(h5) || d5 == 9205357640488583168L || C0702f.e(d5)) ? d5 : AbstractC1629X.i(h5, this.f4985t.a(h5, d5));
        C0357i0 c0357i0 = this.f4982B;
        if (d5 == 9205357640488583168L || C0702f.e(d5)) {
            abstractC0944b.g(interfaceC0811d, i5, f5, (C0735l) c0357i0.getValue());
            return;
        }
        float f6 = 2;
        float d6 = (C0702f.d(d5) - C0702f.d(i5)) / f6;
        float b5 = (C0702f.b(d5) - C0702f.b(i5)) / f6;
        ((C0792h) interfaceC0811d.H().f450o).q(d6, b5, d6, b5);
        abstractC0944b.g(interfaceC0811d, i5, f5, (C0735l) c0357i0.getValue());
        float f7 = -d6;
        float f8 = -b5;
        ((C0792h) interfaceC0811d.H().f450o).q(f7, f8, f7, f8);
    }
}
