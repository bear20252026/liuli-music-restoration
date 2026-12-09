package z0;

import a.AbstractC0474a;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import e4.AbstractC0691c;
import f0.AbstractC0697a;
import f0.C0698b;
import f0.C0699c;
import f0.C0700d;
import f0.C0701e;
import g0.AbstractC0727d;
import g0.C0732i;
import g0.C0743u;
import g0.InterfaceC0723A;
import i0.C0809b;
import j0.C0839b;
import j0.InterfaceC0841d;
import m.AbstractC0992F;
import m.C0987A;
import r.C1370d;

/* renamed from: z0.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1837p0 implements y0.d0 {

    /* renamed from: A, reason: collision with root package name */
    public int f17595A;

    /* renamed from: C, reason: collision with root package name */
    public g0.I f17597C;

    /* renamed from: D, reason: collision with root package name */
    public C0732i f17598D;

    /* renamed from: E, reason: collision with root package name */
    public x1.q f17599E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f17600F;

    /* renamed from: n, reason: collision with root package name */
    public C0839b f17602n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC0723A f17603o;

    /* renamed from: p, reason: collision with root package name */
    public final C1842s f17604p;

    /* renamed from: q, reason: collision with root package name */
    public B3.e f17605q;

    /* renamed from: r, reason: collision with root package name */
    public B3.a f17606r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f17608t;

    /* renamed from: v, reason: collision with root package name */
    public float[] f17610v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17611w;

    /* renamed from: s, reason: collision with root package name */
    public long f17607s = q0.c.d(Integer.MAX_VALUE, Integer.MAX_VALUE);

    /* renamed from: u, reason: collision with root package name */
    public final float[] f17609u = g0.E.a();

    /* renamed from: x, reason: collision with root package name */
    public T0.b f17612x = AbstractC0474a.a();

    /* renamed from: y, reason: collision with root package name */
    public T0.k f17613y = T0.k.f7205n;

    /* renamed from: z, reason: collision with root package name */
    public final C0809b f17614z = new C0809b();

    /* renamed from: B, reason: collision with root package name */
    public long f17596B = g0.X.f9651b;

    /* renamed from: G, reason: collision with root package name */
    public final C1370d f17601G = new C1370d(14, this);

    public C1837p0(C0839b c0839b, InterfaceC0723A interfaceC0723A, C1842s c1842s, B3.e eVar, B3.a aVar) {
        this.f17602n = c0839b;
        this.f17603o = interfaceC0723A;
        this.f17604p = c1842s;
        this.f17605q = eVar;
        this.f17606r = aVar;
    }

    @Override // y0.d0
    public final long a(long j5, boolean z4) {
        if (!z4) {
            return g0.E.b(j5, n());
        }
        float[] m2 = m();
        if (m2 != null) {
            return g0.E.b(j5, m2);
        }
        return 9187343241974906880L;
    }

    @Override // y0.d0
    public final void b(long j5) {
        if (T0.j.a(j5, this.f17607s)) {
            return;
        }
        this.f17607s = j5;
        if (this.f17611w || this.f17608t) {
            return;
        }
        C1842s c1842s = this.f17604p;
        c1842s.invalidate();
        if (true != this.f17611w) {
            this.f17611w = true;
            c1842s.w(this, true);
        }
    }

    @Override // y0.d0
    public final void c(float[] fArr) {
        g0.E.g(fArr, n());
    }

    @Override // y0.d0
    public final void d(g0.r rVar, C0839b c0839b) {
        boolean z4;
        C0839b c0839b2;
        int i5;
        boolean z5;
        Canvas a5 = AbstractC0727d.a(rVar);
        if (!a5.isHardwareAccelerated()) {
            C0839b c0839b3 = this.f17602n;
            long j5 = c0839b3.f10241s;
            float f5 = (int) (j5 >> 32);
            float f6 = (int) (j5 & 4294967295L);
            long j6 = this.f17607s;
            float f7 = f5 + ((int) (j6 >> 32));
            float f8 = f6 + ((int) (4294967295L & j6));
            if (c0839b3.f10223a.a() < 1.0f) {
                x1.q qVar = this.f17599E;
                if (qVar == null) {
                    qVar = g0.L.g();
                    this.f17599E = qVar;
                }
                qVar.h(this.f17602n.f10223a.a());
                a5.saveLayer(f5, f6, f7, f8, (Paint) qVar.f16700o);
            } else {
                rVar.n();
            }
            rVar.j(f5, f6);
            rVar.r(n());
            C0839b c0839b4 = this.f17602n;
            boolean z6 = c0839b4.f10244v;
            if (z6 && z6) {
                g0.I c5 = c0839b4.c();
                if (c5 instanceof g0.G) {
                    g0.r.v(rVar, ((g0.G) c5).f9592a);
                } else if (c5 instanceof g0.H) {
                    C0732i c0732i = this.f17598D;
                    if (c0732i == null) {
                        c0732i = g0.L.h();
                        this.f17598D = c0732i;
                    }
                    c0732i.f();
                    g0.J.b(c0732i, ((g0.H) c5).f9593a);
                    rVar.h(c0732i, 1);
                } else if (c5 instanceof g0.F) {
                    rVar.h(((g0.F) c5).f9591a, 1);
                }
            }
            B3.e eVar = this.f17605q;
            if (eVar != null) {
                eVar.invoke(rVar, null);
            }
            rVar.m();
            return;
        }
        i();
        this.f17600F = this.f17602n.f10223a.H() > 0.0f;
        C0809b c0809b = this.f17614z;
        B2.C c6 = c0809b.f9974o;
        c6.W(rVar);
        c6.f451p = c0839b;
        C0839b c0839b5 = this.f17602n;
        g0.r I = c0809b.H().I();
        C0839b c0839b6 = (C0839b) c0809b.H().f451p;
        if (c0839b5.f10240r) {
            return;
        }
        c0839b5.a();
        InterfaceC0841d interfaceC0841d = c0839b5.f10223a;
        if (!interfaceC0841d.n()) {
            try {
                c0839b5.e();
            } catch (Throwable unused) {
            }
        }
        boolean z7 = interfaceC0841d.H() > 0.0f;
        if (z7) {
            I.s();
        }
        Canvas a6 = AbstractC0727d.a(I);
        boolean z8 = !a6.isHardwareAccelerated();
        if (z8) {
            a6.save();
            z4 = z7;
            long j7 = c0839b5.f10241s;
            float f9 = (int) (j7 >> 32);
            float f10 = (int) (j7 & 4294967295L);
            long j8 = c0839b5.f10242t;
            c0839b2 = c0839b6;
            float f11 = f9 + ((int) (j8 >> 32));
            float f12 = f10 + ((int) (4294967295L & j8));
            float a7 = interfaceC0841d.a();
            int K4 = interfaceC0841d.K();
            if (a7 < 1.0f || !g0.L.p(K4, 3) || e4.l.z(interfaceC0841d.A(), 1)) {
                x1.q qVar2 = c0839b5.f10237o;
                if (qVar2 == null) {
                    qVar2 = g0.L.g();
                    c0839b5.f10237o = qVar2;
                }
                qVar2.h(a7);
                qVar2.i(K4);
                qVar2.k(null);
                a6.saveLayer(f9, f10, f11, f12, (Paint) qVar2.f16700o);
            } else {
                a6.save();
            }
            a6.translate(f9, f10);
            a6.concat(interfaceC0841d.E());
        } else {
            z4 = z7;
            c0839b2 = c0839b6;
        }
        boolean z9 = z8 && c0839b5.f10244v;
        if (z9) {
            I.n();
            g0.I c7 = c0839b5.c();
            if (c7 instanceof g0.G) {
                g0.r.v(I, c7.a());
            } else if (c7 instanceof g0.H) {
                C0732i c0732i2 = c0839b5.f10235m;
                if (c0732i2 != null) {
                    c0732i2.f9667a.rewind();
                } else {
                    c0732i2 = g0.L.h();
                    c0839b5.f10235m = c0732i2;
                }
                g0.J.b(c0732i2, ((g0.H) c7).f9593a);
                I.h(c0732i2, 1);
            } else if (c7 instanceof g0.F) {
                I.h(((g0.F) c7).f9591a, 1);
            }
        }
        if (c0839b2 != null) {
            J.E e5 = c0839b2.f10239q;
            if (!e5.f3252a) {
                throw new IllegalArgumentException("Only add dependencies during a tracking");
            }
            C0987A c0987a = (C0987A) e5.f3255d;
            if (c0987a != null) {
                c0987a.a(c0839b5);
            } else if (((C0839b) e5.f3253b) != null) {
                int i6 = AbstractC0992F.f11541a;
                C0987A c0987a2 = new C0987A();
                C0839b c0839b7 = (C0839b) e5.f3253b;
                C3.l.c(c0839b7);
                c0987a2.a(c0839b7);
                c0987a2.a(c0839b5);
                e5.f3255d = c0987a2;
                e5.f3253b = null;
            } else {
                e5.f3253b = c0839b5;
            }
            C0987A c0987a3 = (C0987A) e5.f3256e;
            if (c0987a3 != null) {
                boolean j9 = c0987a3.j(c0839b5);
                i5 = 1;
                z5 = !j9;
            } else {
                i5 = 1;
                if (((C0839b) e5.f3254c) != c0839b5) {
                    z5 = true;
                } else {
                    e5.f3254c = null;
                    z5 = false;
                }
            }
            if (z5) {
                c0839b5.f10238p += i5;
            }
        }
        interfaceC0841d.L(I);
        if (z9) {
            I.m();
        }
        if (z4) {
            I.p();
        }
        if (z8) {
            a6.restore();
        }
    }

    @Override // y0.d0
    public final void e(float[] fArr) {
        float[] m2 = m();
        if (m2 != null) {
            g0.E.g(fArr, m2);
        }
    }

    @Override // y0.d0
    public final void f() {
        this.f17605q = null;
        this.f17606r = null;
        this.f17608t = true;
        boolean z4 = this.f17611w;
        C1842s c1842s = this.f17604p;
        if (z4) {
            this.f17611w = false;
            c1842s.w(this, false);
        }
        InterfaceC0723A interfaceC0723A = this.f17603o;
        if (interfaceC0723A != null) {
            interfaceC0723A.a(this.f17602n);
            c1842s.E(this);
        }
    }

    @Override // y0.d0
    public final void g(C0698b c0698b, boolean z4) {
        if (!z4) {
            g0.E.c(n(), c0698b);
            return;
        }
        float[] m2 = m();
        if (m2 != null) {
            g0.E.c(m2, c0698b);
            return;
        }
        c0698b.f9511a = 0.0f;
        c0698b.f9512b = 0.0f;
        c0698b.f9513c = 0.0f;
        c0698b.f9514d = 0.0f;
    }

    @Override // y0.d0
    public final void h(long j5) {
        C0839b c0839b = this.f17602n;
        if (!T0.h.a(c0839b.f10241s, j5)) {
            c0839b.f10241s = j5;
            long j6 = c0839b.f10242t;
            c0839b.f10223a.F((int) (j5 >> 32), (int) (j5 & 4294967295L), j6);
        }
        l1.f17576a.a(this.f17604p);
    }

    @Override // y0.d0
    public final void i() {
        if (this.f17611w) {
            if (!g0.X.a(this.f17596B, g0.X.f9651b) && !T0.j.a(this.f17602n.f10242t, this.f17607s)) {
                C0839b c0839b = this.f17602n;
                long r5 = e3.d.r(g0.X.b(this.f17596B) * ((int) (this.f17607s >> 32)), g0.X.c(this.f17596B) * ((int) (this.f17607s & 4294967295L)));
                if (!C0699c.b(c0839b.f10243u, r5)) {
                    c0839b.f10243u = r5;
                    c0839b.f10223a.M(r5);
                }
            }
            C0839b c0839b2 = this.f17602n;
            T0.b bVar = this.f17612x;
            T0.k kVar = this.f17613y;
            long j5 = this.f17607s;
            boolean a5 = T0.j.a(c0839b2.f10242t, j5);
            InterfaceC0841d interfaceC0841d = c0839b2.f10223a;
            if (!a5) {
                c0839b2.f10242t = j5;
                long j6 = c0839b2.f10241s;
                interfaceC0841d.F((int) (j6 >> 32), (int) (4294967295L & j6), j5);
                if (c0839b2.f10231i == 9205357640488583168L) {
                    c0839b2.f10229g = true;
                    c0839b2.a();
                }
            }
            c0839b2.f10224b = bVar;
            c0839b2.f10225c = kVar;
            c0839b2.f10226d = this.f17601G;
            interfaceC0841d.getClass();
            c0839b2.e();
            if (this.f17611w) {
                this.f17611w = false;
                this.f17604p.w(this, false);
            }
        }
    }

    @Override // y0.d0
    public final void invalidate() {
        if (this.f17611w || this.f17608t) {
            return;
        }
        C1842s c1842s = this.f17604p;
        c1842s.invalidate();
        if (true != this.f17611w) {
            this.f17611w = true;
            c1842s.w(this, true);
        }
    }

    @Override // y0.d0
    public final void j(g0.O o5) {
        B3.a aVar;
        int i5;
        B3.a aVar2;
        int i6 = o5.f9612n | this.f17595A;
        this.f17613y = o5.f9611G;
        this.f17612x = o5.f9610F;
        int i7 = i6 & 4096;
        if (i7 != 0) {
            this.f17596B = o5.f9605A;
        }
        if ((i6 & 1) != 0) {
            C0839b c0839b = this.f17602n;
            float f5 = o5.f9613o;
            InterfaceC0841d interfaceC0841d = c0839b.f10223a;
            if (interfaceC0841d.p() != f5) {
                interfaceC0841d.g(f5);
            }
        }
        if ((i6 & 2) != 0) {
            C0839b c0839b2 = this.f17602n;
            float f6 = o5.f9614p;
            InterfaceC0841d interfaceC0841d2 = c0839b2.f10223a;
            if (interfaceC0841d2.I() != f6) {
                interfaceC0841d2.j(f6);
            }
        }
        if ((i6 & 4) != 0) {
            this.f17602n.f(o5.f9615q);
        }
        if ((i6 & 8) != 0) {
            C0839b c0839b3 = this.f17602n;
            float f7 = o5.f9616r;
            InterfaceC0841d interfaceC0841d3 = c0839b3.f10223a;
            if (interfaceC0841d3.y() != f7) {
                interfaceC0841d3.i(f7);
            }
        }
        if ((i6 & 16) != 0) {
            C0839b c0839b4 = this.f17602n;
            float f8 = o5.f9617s;
            InterfaceC0841d interfaceC0841d4 = c0839b4.f10223a;
            if (interfaceC0841d4.r() != f8) {
                interfaceC0841d4.f(f8);
            }
        }
        boolean z4 = true;
        if ((i6 & 32) != 0) {
            C0839b c0839b5 = this.f17602n;
            float f9 = o5.f9618t;
            InterfaceC0841d interfaceC0841d5 = c0839b5.f10223a;
            if (interfaceC0841d5.H() != f9) {
                interfaceC0841d5.q(f9);
                c0839b5.f10229g = true;
                c0839b5.a();
            }
            if (o5.f9618t > 0.0f && !this.f17600F && (aVar2 = this.f17606r) != null) {
                aVar2.a();
            }
        }
        if ((i6 & 64) != 0) {
            C0839b c0839b6 = this.f17602n;
            long j5 = o5.f9619u;
            InterfaceC0841d interfaceC0841d6 = c0839b6.f10223a;
            if (!C0743u.d(j5, interfaceC0841d6.N())) {
                interfaceC0841d6.u(j5);
            }
        }
        if ((i6 & 128) != 0) {
            C0839b c0839b7 = this.f17602n;
            long j6 = o5.f9620v;
            InterfaceC0841d interfaceC0841d7 = c0839b7.f10223a;
            if (!C0743u.d(j6, interfaceC0841d7.t())) {
                interfaceC0841d7.D(j6);
            }
        }
        if ((i6 & 1024) != 0) {
            C0839b c0839b8 = this.f17602n;
            float f10 = o5.f9623y;
            InterfaceC0841d interfaceC0841d8 = c0839b8.f10223a;
            if (interfaceC0841d8.J() != f10) {
                interfaceC0841d8.e(f10);
            }
        }
        if ((i6 & 256) != 0) {
            C0839b c0839b9 = this.f17602n;
            float f11 = o5.f9621w;
            InterfaceC0841d interfaceC0841d9 = c0839b9.f10223a;
            if (interfaceC0841d9.B() != f11) {
                interfaceC0841d9.o(f11);
            }
        }
        if ((i6 & 512) != 0) {
            C0839b c0839b10 = this.f17602n;
            float f12 = o5.f9622x;
            InterfaceC0841d interfaceC0841d10 = c0839b10.f10223a;
            if (interfaceC0841d10.G() != f12) {
                interfaceC0841d10.b(f12);
            }
        }
        if ((i6 & 2048) != 0) {
            C0839b c0839b11 = this.f17602n;
            float f13 = o5.f9624z;
            InterfaceC0841d interfaceC0841d11 = c0839b11.f10223a;
            if (interfaceC0841d11.w() != f13) {
                interfaceC0841d11.m(f13);
            }
        }
        if (i7 != 0) {
            if (g0.X.a(this.f17596B, g0.X.f9651b)) {
                C0839b c0839b12 = this.f17602n;
                if (!C0699c.b(c0839b12.f10243u, 9205357640488583168L)) {
                    c0839b12.f10243u = 9205357640488583168L;
                    c0839b12.f10223a.M(9205357640488583168L);
                }
            } else {
                C0839b c0839b13 = this.f17602n;
                long r5 = e3.d.r(g0.X.b(this.f17596B) * ((int) (this.f17607s >> 32)), g0.X.c(this.f17596B) * ((int) (this.f17607s & 4294967295L)));
                if (!C0699c.b(c0839b13.f10243u, r5)) {
                    c0839b13.f10243u = r5;
                    c0839b13.f10223a.M(r5);
                }
            }
        }
        if ((i6 & 16384) != 0) {
            C0839b c0839b14 = this.f17602n;
            boolean z5 = o5.f9607C;
            if (c0839b14.f10244v != z5) {
                c0839b14.f10244v = z5;
                c0839b14.f10229g = true;
                c0839b14.a();
            }
        }
        if ((131072 & i6) != 0) {
            C0839b c0839b15 = this.f17602n;
            g0.M m2 = o5.H;
            InterfaceC0841d interfaceC0841d12 = c0839b15.f10223a;
            if (!C3.l.a(interfaceC0841d12.s(), m2)) {
                interfaceC0841d12.k(m2);
            }
        }
        if ((32768 & i6) != 0) {
            C0839b c0839b16 = this.f17602n;
            int i8 = o5.f9608D;
            if (g0.L.q(i8, 0)) {
                i5 = 0;
            } else if (g0.L.q(i8, 1)) {
                i5 = 1;
            } else {
                i5 = 2;
                if (!g0.L.q(i8, 2)) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            InterfaceC0841d interfaceC0841d13 = c0839b16.f10223a;
            if (!e4.l.z(interfaceC0841d13.A(), i5)) {
                interfaceC0841d13.C(i5);
            }
        }
        if (C3.l.a(this.f17597C, o5.I)) {
            z4 = false;
        } else {
            g0.I i9 = o5.I;
            this.f17597C = i9;
            if (i9 != null) {
                C0839b c0839b17 = this.f17602n;
                if (i9 instanceof g0.G) {
                    C0700d c0700d = ((g0.G) i9).f9592a;
                    c0839b17.g(e3.d.r(c0700d.f9517a, c0700d.f9518b), AbstractC0691c.i(c0700d.d(), c0700d.c()), 0.0f);
                } else if (i9 instanceof g0.F) {
                    c0839b17.f10233k = null;
                    c0839b17.f10231i = 9205357640488583168L;
                    c0839b17.f10230h = 0L;
                    c0839b17.f10232j = 0.0f;
                    c0839b17.f10229g = true;
                    c0839b17.f10236n = false;
                    c0839b17.f10234l = ((g0.F) i9).f9591a;
                    c0839b17.a();
                } else if (i9 instanceof g0.H) {
                    g0.H h5 = (g0.H) i9;
                    C0732i c0732i = h5.f9594b;
                    if (c0732i != null) {
                        c0839b17.f10233k = null;
                        c0839b17.f10231i = 9205357640488583168L;
                        c0839b17.f10230h = 0L;
                        c0839b17.f10232j = 0.0f;
                        c0839b17.f10229g = true;
                        c0839b17.f10236n = false;
                        c0839b17.f10234l = c0732i;
                        c0839b17.a();
                    } else {
                        C0701e c0701e = h5.f9593a;
                        c0839b17.g(e3.d.r(c0701e.f9521a, c0701e.f9522b), AbstractC0691c.i(c0701e.b(), c0701e.a()), AbstractC0697a.b(c0701e.f9528h));
                    }
                }
                if ((i9 instanceof g0.F) && Build.VERSION.SDK_INT < 33 && (aVar = this.f17606r) != null) {
                    aVar.a();
                }
            }
        }
        this.f17595A = o5.f9612n;
        if (i6 != 0 || z4) {
            l1.f17576a.a(this.f17604p);
        }
    }

    @Override // y0.d0
    public final boolean k(long j5) {
        float d5 = C0699c.d(j5);
        float e5 = C0699c.e(j5);
        C0839b c0839b = this.f17602n;
        if (c0839b.f10244v) {
            return AbstractC1798K.s(c0839b.c(), d5, e5, null, null);
        }
        return true;
    }

    @Override // y0.d0
    public final void l(B3.e eVar, B3.a aVar) {
        InterfaceC0723A interfaceC0723A = this.f17603o;
        if (interfaceC0723A == null) {
            throw new IllegalArgumentException("currently reuse is only supported when we manage the layer lifecycle".toString());
        }
        if (!this.f17602n.f10240r) {
            throw new IllegalArgumentException("layer should have been released before reuse".toString());
        }
        this.f17602n = interfaceC0723A.b();
        this.f17608t = false;
        this.f17605q = eVar;
        this.f17606r = aVar;
        int i5 = g0.X.f9652c;
        this.f17596B = g0.X.f9651b;
        this.f17600F = false;
        this.f17607s = q0.c.d(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f17597C = null;
        this.f17595A = 0;
    }

    public final float[] m() {
        float[] n5 = n();
        float[] fArr = this.f17610v;
        if (fArr == null) {
            fArr = g0.E.a();
            this.f17610v = fArr;
        }
        if (AbstractC1798K.q(n5, fArr)) {
            return fArr;
        }
        return null;
    }

    public final float[] n() {
        C0839b c0839b = this.f17602n;
        long t4 = e3.d.Q(c0839b.f10243u) ? AbstractC0691c.t(q0.c.U(this.f17607s)) : c0839b.f10243u;
        float[] fArr = this.f17609u;
        g0.E.d(fArr);
        float[] a5 = g0.E.a();
        g0.E.h(-C0699c.d(t4), -C0699c.e(t4), 0.0f, a5);
        g0.E.g(fArr, a5);
        float[] a6 = g0.E.a();
        InterfaceC0841d interfaceC0841d = c0839b.f10223a;
        g0.E.h(interfaceC0841d.y(), interfaceC0841d.r(), 0.0f, a6);
        double B4 = (interfaceC0841d.B() * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(B4);
        float sin = (float) Math.sin(B4);
        float f5 = a6[1];
        float f6 = a6[2];
        float f7 = a6[5];
        float f8 = a6[6];
        float f9 = a6[9];
        float f10 = a6[10];
        float f11 = a6[13];
        float f12 = a6[14];
        a6[1] = (f5 * cos) - (f6 * sin);
        a6[2] = (f6 * cos) + (f5 * sin);
        a6[5] = (f7 * cos) - (f8 * sin);
        a6[6] = (f8 * cos) + (f7 * sin);
        a6[9] = (f9 * cos) - (f10 * sin);
        a6[10] = (f10 * cos) + (f9 * sin);
        a6[13] = (f11 * cos) - (f12 * sin);
        a6[14] = (f12 * cos) + (f11 * sin);
        double G4 = (interfaceC0841d.G() * 3.141592653589793d) / 180.0d;
        float cos2 = (float) Math.cos(G4);
        float sin2 = (float) Math.sin(G4);
        float f13 = a6[0];
        float f14 = a6[2];
        float f15 = a6[4];
        float f16 = a6[6];
        float f17 = (f16 * sin2) + (f15 * cos2);
        float f18 = (f16 * cos2) + ((-f15) * sin2);
        float f19 = a6[8];
        float f20 = a6[10];
        float f21 = a6[12];
        float f22 = a6[14];
        a6[0] = (f14 * sin2) + (f13 * cos2);
        a6[2] = (f14 * cos2) + ((-f13) * sin2);
        a6[4] = f17;
        a6[6] = f18;
        a6[8] = (f20 * sin2) + (f19 * cos2);
        a6[10] = (f20 * cos2) + ((-f19) * sin2);
        a6[12] = (f22 * sin2) + (f21 * cos2);
        a6[14] = (f22 * cos2) + ((-f21) * sin2);
        g0.E.e(a6, interfaceC0841d.J());
        g0.E.f(interfaceC0841d.p(), interfaceC0841d.I(), 1.0f, a6);
        g0.E.g(fArr, a6);
        float[] a7 = g0.E.a();
        g0.E.h(C0699c.d(t4), C0699c.e(t4), 0.0f, a7);
        g0.E.g(fArr, a7);
        return fArr;
    }
}
