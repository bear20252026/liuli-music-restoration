package z0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import f0.C0698b;
import f0.C0699c;
import g0.AbstractC0727d;
import g0.C0741s;
import j0.C0839b;

/* loaded from: classes.dex */
public final class E0 implements y0.d0 {

    /* renamed from: n, reason: collision with root package name */
    public final C1842s f17350n;

    /* renamed from: o, reason: collision with root package name */
    public B3.e f17351o;

    /* renamed from: p, reason: collision with root package name */
    public B3.a f17352p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17353q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17355s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f17356t;

    /* renamed from: u, reason: collision with root package name */
    public x1.q f17357u;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC1825j0 f17361y;

    /* renamed from: z, reason: collision with root package name */
    public int f17362z;

    /* renamed from: r, reason: collision with root package name */
    public final C1851w0 f17354r = new C1851w0();

    /* renamed from: v, reason: collision with root package name */
    public final F1.L f17358v = new F1.L(C1813d0.f17509q);

    /* renamed from: w, reason: collision with root package name */
    public final C0741s f17359w = new C0741s();

    /* renamed from: x, reason: collision with root package name */
    public long f17360x = g0.X.f9651b;

    public E0(C1842s c1842s, B3.e eVar, B3.a aVar) {
        this.f17350n = c1842s;
        this.f17351o = eVar;
        this.f17352p = aVar;
        InterfaceC1825j0 c02 = Build.VERSION.SDK_INT >= 29 ? new C0() : new A0(c1842s);
        c02.J();
        c02.x(false);
        this.f17361y = c02;
    }

    @Override // y0.d0
    public final long a(long j5, boolean z4) {
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        F1.L l5 = this.f17358v;
        if (!z4) {
            return g0.E.b(j5, l5.c(interfaceC1825j0));
        }
        float[] b5 = l5.b(interfaceC1825j0);
        if (b5 != null) {
            return g0.E.b(j5, b5);
        }
        return 9187343241974906880L;
    }

    @Override // y0.d0
    public final void b(long j5) {
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        float b5 = g0.X.b(this.f17360x) * i5;
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        interfaceC1825j0.w(b5);
        interfaceC1825j0.A(g0.X.c(this.f17360x) * i6);
        if (interfaceC1825j0.y(interfaceC1825j0.v(), interfaceC1825j0.u(), interfaceC1825j0.v() + i5, interfaceC1825j0.u() + i6)) {
            interfaceC1825j0.H(this.f17354r.b());
            if (!this.f17353q && !this.f17355s) {
                this.f17350n.invalidate();
                m(true);
            }
            this.f17358v.d();
        }
    }

    @Override // y0.d0
    public final void c(float[] fArr) {
        g0.E.g(fArr, this.f17358v.c(this.f17361y));
    }

    @Override // y0.d0
    public final void d(g0.r rVar, C0839b c0839b) {
        Canvas a5 = AbstractC0727d.a(rVar);
        boolean isHardwareAccelerated = a5.isHardwareAccelerated();
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        if (isHardwareAccelerated) {
            i();
            boolean z4 = interfaceC1825j0.L() > 0.0f;
            this.f17356t = z4;
            if (z4) {
                rVar.s();
            }
            interfaceC1825j0.t(a5);
            if (this.f17356t) {
                rVar.p();
                return;
            }
            return;
        }
        float v4 = interfaceC1825j0.v();
        float u4 = interfaceC1825j0.u();
        float C4 = interfaceC1825j0.C();
        float q5 = interfaceC1825j0.q();
        if (interfaceC1825j0.a() < 1.0f) {
            x1.q qVar = this.f17357u;
            if (qVar == null) {
                qVar = g0.L.g();
                this.f17357u = qVar;
            }
            qVar.h(interfaceC1825j0.a());
            a5.saveLayer(v4, u4, C4, q5, (Paint) qVar.f16700o);
        } else {
            rVar.n();
        }
        rVar.j(v4, u4);
        rVar.r(this.f17358v.c(interfaceC1825j0));
        if (interfaceC1825j0.D() || interfaceC1825j0.s()) {
            this.f17354r.a(rVar);
        }
        B3.e eVar = this.f17351o;
        if (eVar != null) {
            eVar.invoke(rVar, null);
        }
        rVar.m();
        m(false);
    }

    @Override // y0.d0
    public final void e(float[] fArr) {
        float[] b5 = this.f17358v.b(this.f17361y);
        if (b5 != null) {
            g0.E.g(fArr, b5);
        }
    }

    @Override // y0.d0
    public final void f() {
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        if (interfaceC1825j0.n()) {
            interfaceC1825j0.h();
        }
        this.f17351o = null;
        this.f17352p = null;
        this.f17355s = true;
        m(false);
        C1842s c1842s = this.f17350n;
        c1842s.f17648L = true;
        c1842s.E(this);
    }

    @Override // y0.d0
    public final void g(C0698b c0698b, boolean z4) {
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        F1.L l5 = this.f17358v;
        if (!z4) {
            g0.E.c(l5.c(interfaceC1825j0), c0698b);
            return;
        }
        float[] b5 = l5.b(interfaceC1825j0);
        if (b5 != null) {
            g0.E.c(b5, c0698b);
            return;
        }
        c0698b.f9511a = 0.0f;
        c0698b.f9512b = 0.0f;
        c0698b.f9513c = 0.0f;
        c0698b.f9514d = 0.0f;
    }

    @Override // y0.d0
    public final void h(long j5) {
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        int v4 = interfaceC1825j0.v();
        int u4 = interfaceC1825j0.u();
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        if (v4 == i5 && u4 == i6) {
            return;
        }
        if (v4 != i5) {
            interfaceC1825j0.p(i5 - v4);
        }
        if (u4 != i6) {
            interfaceC1825j0.E(i6 - u4);
        }
        l1.f17576a.a(this.f17350n);
        this.f17358v.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    @Override // y0.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i() {
        /*
            r5 = this;
            boolean r0 = r5.f17353q
            z0.j0 r1 = r5.f17361y
            if (r0 != 0) goto Lc
            boolean r0 = r1.n()
            if (r0 != 0) goto L34
        Lc:
            boolean r0 = r1.D()
            if (r0 == 0) goto L20
            z0.w0 r0 = r5.f17354r
            boolean r2 = r0.f17711g
            r2 = r2 ^ 1
            if (r2 != 0) goto L20
            r0.d()
            g0.J r0 = r0.f17709e
            goto L21
        L20:
            r0 = 0
        L21:
            B3.e r2 = r5.f17351o
            if (r2 == 0) goto L30
            s.D r3 = new s.D
            r4 = 1
            r3.<init>(r2, r4)
            g0.s r2 = r5.f17359w
            r1.r(r2, r0, r3)
        L30:
            r0 = 0
            r5.m(r0)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.E0.i():void");
    }

    @Override // y0.d0
    public final void invalidate() {
        if (this.f17353q || this.f17355s) {
            return;
        }
        this.f17350n.invalidate();
        m(true);
    }

    @Override // y0.d0
    public final void j(g0.O o5) {
        B3.a aVar;
        int i5 = o5.f9612n | this.f17362z;
        int i6 = i5 & 4096;
        if (i6 != 0) {
            this.f17360x = o5.f9605A;
        }
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        boolean D4 = interfaceC1825j0.D();
        C1851w0 c1851w0 = this.f17354r;
        boolean z4 = false;
        boolean z5 = D4 && !(c1851w0.f17711g ^ true);
        if ((i5 & 1) != 0) {
            interfaceC1825j0.g(o5.f9613o);
        }
        if ((i5 & 2) != 0) {
            interfaceC1825j0.j(o5.f9614p);
        }
        if ((i5 & 4) != 0) {
            interfaceC1825j0.c(o5.f9615q);
        }
        if ((i5 & 8) != 0) {
            interfaceC1825j0.i(o5.f9616r);
        }
        if ((i5 & 16) != 0) {
            interfaceC1825j0.f(o5.f9617s);
        }
        if ((i5 & 32) != 0) {
            interfaceC1825j0.B(o5.f9618t);
        }
        if ((i5 & 64) != 0) {
            interfaceC1825j0.z(g0.L.G(o5.f9619u));
        }
        if ((i5 & 128) != 0) {
            interfaceC1825j0.I(g0.L.G(o5.f9620v));
        }
        if ((i5 & 1024) != 0) {
            interfaceC1825j0.e(o5.f9623y);
        }
        if ((i5 & 256) != 0) {
            interfaceC1825j0.o(o5.f9621w);
        }
        if ((i5 & 512) != 0) {
            interfaceC1825j0.b(o5.f9622x);
        }
        if ((i5 & 2048) != 0) {
            interfaceC1825j0.m(o5.f9624z);
        }
        if (i6 != 0) {
            interfaceC1825j0.w(g0.X.b(this.f17360x) * interfaceC1825j0.l());
            interfaceC1825j0.A(g0.X.c(this.f17360x) * interfaceC1825j0.d());
        }
        boolean z6 = o5.f9607C;
        d.F f5 = g0.L.f9599a;
        boolean z7 = z6 && o5.f9606B != f5;
        if ((i5 & 24576) != 0) {
            interfaceC1825j0.F(z7);
            interfaceC1825j0.x(o5.f9607C && o5.f9606B == f5);
        }
        if ((131072 & i5) != 0) {
            interfaceC1825j0.k(o5.H);
        }
        if ((32768 & i5) != 0) {
            interfaceC1825j0.G(o5.f9608D);
        }
        boolean c5 = this.f17354r.c(o5.I, o5.f9615q, z7, o5.f9618t, o5.f9609E);
        if (c1851w0.f17710f) {
            interfaceC1825j0.H(c1851w0.b());
        }
        if (z7 && !(!c1851w0.f17711g)) {
            z4 = true;
        }
        C1842s c1842s = this.f17350n;
        if (z5 == z4 && (!z4 || !c5)) {
            l1.f17576a.a(c1842s);
        } else if (!this.f17353q && !this.f17355s) {
            c1842s.invalidate();
            m(true);
        }
        if (!this.f17356t && interfaceC1825j0.L() > 0.0f && (aVar = this.f17352p) != null) {
            aVar.a();
        }
        if ((i5 & 7963) != 0) {
            this.f17358v.d();
        }
        this.f17362z = o5.f9612n;
    }

    @Override // y0.d0
    public final boolean k(long j5) {
        g0.I i5;
        float d5 = C0699c.d(j5);
        float e5 = C0699c.e(j5);
        InterfaceC1825j0 interfaceC1825j0 = this.f17361y;
        if (interfaceC1825j0.s()) {
            return 0.0f <= d5 && d5 < ((float) interfaceC1825j0.l()) && 0.0f <= e5 && e5 < ((float) interfaceC1825j0.d());
        }
        if (!interfaceC1825j0.D()) {
            return true;
        }
        C1851w0 c1851w0 = this.f17354r;
        if (c1851w0.f17717m && (i5 = c1851w0.f17707c) != null) {
            return AbstractC1798K.s(i5, C0699c.d(j5), C0699c.e(j5), null, null);
        }
        return true;
    }

    @Override // y0.d0
    public final void l(B3.e eVar, B3.a aVar) {
        m(false);
        this.f17355s = false;
        this.f17356t = false;
        int i5 = g0.X.f9652c;
        this.f17360x = g0.X.f9651b;
        this.f17351o = eVar;
        this.f17352p = aVar;
    }

    public final void m(boolean z4) {
        if (z4 != this.f17353q) {
            this.f17353q = z4;
            this.f17350n.w(this, z4);
        }
    }
}
