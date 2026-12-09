package g0;

/* loaded from: classes.dex */
public final class O implements T0.b {

    /* renamed from: A, reason: collision with root package name */
    public long f9605A;

    /* renamed from: B, reason: collision with root package name */
    public S f9606B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f9607C;

    /* renamed from: D, reason: collision with root package name */
    public int f9608D;

    /* renamed from: E, reason: collision with root package name */
    public long f9609E;

    /* renamed from: F, reason: collision with root package name */
    public T0.b f9610F;

    /* renamed from: G, reason: collision with root package name */
    public T0.k f9611G;
    public M H;
    public I I;

    /* renamed from: n, reason: collision with root package name */
    public int f9612n;

    /* renamed from: o, reason: collision with root package name */
    public float f9613o;

    /* renamed from: p, reason: collision with root package name */
    public float f9614p;

    /* renamed from: q, reason: collision with root package name */
    public float f9615q;

    /* renamed from: r, reason: collision with root package name */
    public float f9616r;

    /* renamed from: s, reason: collision with root package name */
    public float f9617s;

    /* renamed from: t, reason: collision with root package name */
    public float f9618t;

    /* renamed from: u, reason: collision with root package name */
    public long f9619u;

    /* renamed from: v, reason: collision with root package name */
    public long f9620v;

    /* renamed from: w, reason: collision with root package name */
    public float f9621w;

    /* renamed from: x, reason: collision with root package name */
    public float f9622x;

    /* renamed from: y, reason: collision with root package name */
    public float f9623y;

    /* renamed from: z, reason: collision with root package name */
    public float f9624z;

    @Override // T0.b
    public final float a() {
        return this.f9610F.a();
    }

    public final void b(float f5) {
        if (this.f9615q == f5) {
            return;
        }
        this.f9612n |= 4;
        this.f9615q = f5;
    }

    public final void c(long j5) {
        if (C0743u.d(this.f9619u, j5)) {
            return;
        }
        this.f9612n |= 64;
        this.f9619u = j5;
    }

    public final void e(boolean z4) {
        if (this.f9607C != z4) {
            this.f9612n |= 16384;
            this.f9607C = z4;
        }
    }

    public final void f(int i5) {
        if (L.q(this.f9608D, i5)) {
            return;
        }
        this.f9612n |= 32768;
        this.f9608D = i5;
    }

    public final void g(M m2) {
        if (C3.l.a(this.H, m2)) {
            return;
        }
        this.f9612n |= 131072;
        this.H = m2;
    }

    public final void h(float f5) {
        if (this.f9623y == f5) {
            return;
        }
        this.f9612n |= 1024;
        this.f9623y = f5;
    }

    public final void i(float f5) {
        if (this.f9613o == f5) {
            return;
        }
        this.f9612n |= 1;
        this.f9613o = f5;
    }

    public final void k(float f5) {
        if (this.f9614p == f5) {
            return;
        }
        this.f9612n |= 2;
        this.f9614p = f5;
    }

    public final void m(float f5) {
        if (this.f9618t == f5) {
            return;
        }
        this.f9612n |= 32;
        this.f9618t = f5;
    }

    public final void n(S s5) {
        if (C3.l.a(this.f9606B, s5)) {
            return;
        }
        this.f9612n |= 8192;
        this.f9606B = s5;
    }

    public final void o(long j5) {
        if (C0743u.d(this.f9620v, j5)) {
            return;
        }
        this.f9612n |= 128;
        this.f9620v = j5;
    }

    public final void q(long j5) {
        if (X.a(this.f9605A, j5)) {
            return;
        }
        this.f9612n |= 4096;
        this.f9605A = j5;
    }

    @Override // T0.b
    public final float r() {
        return this.f9610F.r();
    }

    public final void v(float f5) {
        if (this.f9617s == f5) {
            return;
        }
        this.f9612n |= 16;
        this.f9617s = f5;
    }
}
