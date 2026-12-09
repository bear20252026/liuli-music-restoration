package y0;

import B2.C0042f;
import j3.C0853D;
import p.AbstractC1254i;
import w0.AbstractC1623Q;
import z0.C1838q;
import z0.C1842s;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public final D f17074a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17076c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17077d;

    /* renamed from: i, reason: collision with root package name */
    public T0.a f17082i;

    /* renamed from: b, reason: collision with root package name */
    public final C0853D f17075b = new C0853D(10);

    /* renamed from: e, reason: collision with root package name */
    public final C0853D f17078e = new C0853D(13);

    /* renamed from: f, reason: collision with root package name */
    public final P.d f17079f = new P.d(new D[16]);

    /* renamed from: g, reason: collision with root package name */
    public final long f17080g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final P.d f17081h = new P.d(new O[16]);

    public P(D d5) {
        this.f17074a = d5;
    }

    public static boolean b(D d5, T0.a aVar) {
        boolean F02;
        D d6 = d5.f16967p;
        if (d6 == null) {
            return false;
        }
        K k5 = d5.f16955J;
        if (aVar != null) {
            if (d6 != null) {
                I i5 = k5.f17055s;
                C3.l.c(i5);
                F02 = i5.F0(aVar.f7189a);
            }
            F02 = false;
        } else {
            I i6 = k5.f17055s;
            T0.a aVar2 = i6 != null ? i6.f17009y : null;
            if (aVar2 != null && d6 != null) {
                C3.l.c(i6);
                F02 = i6.F0(aVar2.f7189a);
            }
            F02 = false;
        }
        D s5 = d5.s();
        if (F02 && s5 != null) {
            if (s5.f16967p == null) {
                D.S(s5, false, 3);
            } else if (d5.q() == 1) {
                D.Q(s5, false, 3);
            } else if (d5.q() == 2) {
                s5.P(false);
            }
        }
        return F02;
    }

    public static boolean c(D d5, T0.a aVar) {
        boolean z4;
        if (aVar != null) {
            if (d5.f16963R == 3) {
                d5.f();
            }
            z4 = d5.f16955J.f17054r.H0(aVar.f7189a);
        } else {
            J j5 = d5.f16955J.f17054r;
            T0.a aVar2 = j5.f17032v ? new T0.a(j5.f16037q) : null;
            if (aVar2 != null) {
                if (d5.f16963R == 3) {
                    d5.f();
                }
                z4 = d5.f16955J.f17054r.H0(aVar2.f7189a);
            } else {
                z4 = false;
            }
        }
        D s5 = d5.s();
        if (z4 && s5 != null) {
            int i5 = d5.f16955J.f17054r.f17034x;
            if (i5 == 1) {
                D.S(s5, false, 3);
            } else if (i5 == 2) {
                s5.R(false);
            }
        }
        return z4;
    }

    public static boolean h(D d5) {
        return d5.f16955J.f17040d && i(d5);
    }

    public static boolean i(D d5) {
        J j5 = d5.f16955J.f17054r;
        return j5.f17034x == 1 || j5.f17017G.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (r4 < r7) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r7) {
        /*
            r6 = this;
            j3.D r0 = r6.f17078e
            r1 = 1
            if (r7 == 0) goto L13
            java.lang.Object r7 = r0.f10393n
            P.d r7 = (P.d) r7
            r7.g()
            y0.D r2 = r6.f17074a
            r7.b(r2)
            r2.f16961P = r1
        L13:
            y0.c0 r7 = y0.c0.f17137o
            java.lang.Object r2 = r0.f10393n
            P.d r2 = (P.d) r2
            r2.p(r7)
            int r7 = r2.f6367p
            java.lang.Object r3 = r0.f10394o
            y0.D[] r3 = (y0.D[]) r3
            if (r3 == 0) goto L27
            int r4 = r3.length
            if (r4 >= r7) goto L2f
        L27:
            r3 = 16
            int r3 = java.lang.Math.max(r3, r7)
            y0.D[] r3 = new y0.D[r3]
        L2f:
            r4 = 0
            r0.f10394o = r4
            r4 = 0
        L33:
            if (r4 >= r7) goto L3e
            java.lang.Object[] r5 = r2.f6365n
            r5 = r5[r4]
            r3[r4] = r5
            int r4 = r4 + 1
            goto L33
        L3e:
            r2.g()
            int r7 = r7 - r1
        L42:
            r1 = -1
            if (r1 >= r7) goto L54
            r1 = r3[r7]
            C3.l.c(r1)
            boolean r2 = r1.f16961P
            if (r2 == 0) goto L51
            j3.C0853D.v(r1)
        L51:
            int r7 = r7 + (-1)
            goto L42
        L54:
            r0.f10394o = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.P.a(boolean):void");
    }

    public final void d() {
        P.d dVar = this.f17081h;
        if (dVar.l()) {
            int i5 = dVar.f6367p;
            if (i5 > 0) {
                Object[] objArr = dVar.f6365n;
                int i6 = 0;
                do {
                    O o5 = (O) objArr[i6];
                    if (o5.f17071a.E()) {
                        boolean z4 = o5.f17072b;
                        boolean z5 = o5.f17073c;
                        D d5 = o5.f17071a;
                        if (z4) {
                            D.Q(d5, z5, 2);
                        } else {
                            D.S(d5, z5, 2);
                        }
                    }
                    i6++;
                } while (i6 < i5);
            }
            dVar.g();
        }
    }

    public final void e(D d5) {
        P.d v4 = d5.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                if (C3.l.a(d6.G(), Boolean.TRUE) && !d6.f16962Q) {
                    if (this.f17075b.t(d6, true)) {
                        d6.H();
                    }
                    e(d6);
                }
                i6++;
            } while (i6 < i5);
        }
    }

    public final void f(D d5, boolean z4) {
        C0853D c0853d = this.f17075b;
        if (((p0) ((C0042f) (z4 ? c0853d.f10393n : c0853d.f10394o)).f583q).isEmpty()) {
            return;
        }
        if (!this.f17076c) {
            e3.d.Y("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (!(z4 ? d5.f16955J.f17043g : d5.f16955J.f17040d)) {
            g(d5, z4);
        } else {
            e3.d.X("node not yet measured");
            throw null;
        }
    }

    public final void g(D d5, boolean z4) {
        I i5;
        E e5;
        P.d v4 = d5.v();
        int i6 = v4.f6367p;
        C0853D c0853d = this.f17075b;
        if (i6 > 0) {
            Object[] objArr = v4.f6365n;
            int i7 = 0;
            do {
                D d6 = (D) objArr[i7];
                if ((!z4 && i(d6)) || (z4 && (d6.q() == 1 || ((i5 = d6.f16955J.f17055s) != null && (e5 = i5.f16997D) != null && e5.f())))) {
                    boolean p4 = AbstractC1753f.p(d6);
                    K k5 = d6.f16955J;
                    if (p4 && !z4) {
                        if (k5.f17043g && c0853d.t(d6, true)) {
                            m(d6, true, false);
                        } else {
                            f(d6, true);
                        }
                    }
                    if ((z4 ? k5.f17043g : k5.f17040d) && c0853d.t(d6, z4)) {
                        m(d6, z4, false);
                    }
                    if (!(z4 ? k5.f17043g : k5.f17040d)) {
                        g(d6, z4);
                    }
                }
                i7++;
            } while (i7 < i6);
        }
        K k6 = d5.f16955J;
        if ((z4 ? k6.f17043g : k6.f17040d) && c0853d.t(d5, z4)) {
            m(d5, z4, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(C1838q c1838q) {
        boolean z4;
        D d5;
        C0853D c0853d = this.f17075b;
        D d6 = this.f17074a;
        if (!d6.E()) {
            e3.d.X("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!d6.F()) {
            e3.d.X("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.f17076c)) {
            e3.d.X("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i5 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (this.f17082i != null) {
            this.f17076c = true;
            this.f17077d = true;
            try {
                if (c0853d.y()) {
                    z4 = false;
                    while (true) {
                        boolean y2 = c0853d.y();
                        C0042f c0042f = (C0042f) c0853d.f10393n;
                        if (!y2) {
                            break;
                        }
                        boolean z5 = !((p0) c0042f.f583q).isEmpty();
                        if (z5) {
                            d5 = (D) ((p0) c0042f.f583q).first();
                        } else {
                            c0042f = (C0042f) c0853d.f10394o;
                            d5 = (D) ((p0) c0042f.f583q).first();
                        }
                        c0042f.o(d5);
                        boolean m2 = m(d5, z5, true);
                        if (d5 == d6 && m2) {
                            z4 = true;
                        }
                    }
                    if (c1838q != null) {
                        c1838q.a();
                    }
                } else {
                    z4 = false;
                }
            } finally {
                this.f17076c = false;
                this.f17077d = false;
            }
        } else {
            z4 = false;
        }
        P.d dVar = this.f17079f;
        int i6 = dVar.f6367p;
        if (i6 > 0) {
            Object[] objArr3 = dVar.f6365n;
            do {
                ((D) objArr3[i5]).K();
                i5++;
            } while (i5 < i6);
        }
        dVar.g();
        return z4;
    }

    public final void k(D d5, long j5) {
        if (d5.f16962Q) {
            return;
        }
        D d6 = this.f17074a;
        if (!(!d5.equals(d6))) {
            e3.d.X("measureAndLayout called on root");
            throw null;
        }
        if (!d6.E()) {
            e3.d.X("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!d6.F()) {
            e3.d.X("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.f17076c)) {
            e3.d.X("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i5 = 0;
        if (this.f17082i != null) {
            this.f17076c = true;
            this.f17077d = false;
            try {
                C0853D c0853d = this.f17075b;
                ((C0042f) c0853d.f10393n).o(d5);
                ((C0042f) c0853d.f10394o).o(d5);
                boolean b5 = b(d5, new T0.a(j5));
                K k5 = d5.f16955J;
                if ((b5 || k5.f17044h) && C3.l.a(d5.G(), Boolean.TRUE)) {
                    d5.H();
                }
                e(d5);
                c(d5, new T0.a(j5));
                if (k5.f17041e && d5.F()) {
                    d5.O();
                    ((P.d) this.f17078e.f10393n).b(d5);
                    d5.f16961P = true;
                }
                d();
                this.f17076c = false;
                this.f17077d = false;
            } catch (Throwable th) {
                this.f17076c = false;
                this.f17077d = false;
                throw th;
            }
        }
        P.d dVar = this.f17079f;
        int i6 = dVar.f6367p;
        if (i6 > 0) {
            Object[] objArr = dVar.f6365n;
            do {
                ((D) objArr[i5]).K();
                i5++;
            } while (i5 < i6);
        }
        dVar.g();
    }

    public final void l() {
        C0853D c0853d = this.f17075b;
        if (c0853d.y()) {
            D d5 = this.f17074a;
            if (!d5.E()) {
                e3.d.X("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!d5.F()) {
                e3.d.X("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (!(!this.f17076c)) {
                e3.d.X("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f17082i != null) {
                this.f17076c = true;
                this.f17077d = false;
                try {
                    if (!((p0) ((C0042f) c0853d.f10393n).f583q).isEmpty()) {
                        if (d5.f16967p != null) {
                            o(d5, true);
                        } else {
                            n(d5);
                        }
                    }
                    o(d5, false);
                    this.f17076c = false;
                    this.f17077d = false;
                } catch (Throwable th) {
                    this.f17076c = false;
                    this.f17077d = false;
                    throw th;
                }
            }
        }
    }

    public final boolean m(D d5, boolean z4, boolean z5) {
        T0.a aVar;
        AbstractC1623Q placementScope;
        C1766t c1766t;
        D s5;
        I i5;
        E e5;
        I i6;
        E e6;
        if (d5.f16962Q) {
            return false;
        }
        boolean F4 = d5.F();
        K k5 = d5.f16955J;
        if (F4 || k5.f17054r.f17016F || h(d5) || C3.l.a(d5.G(), Boolean.TRUE) || ((k5.f17043g && (d5.q() == 1 || ((i6 = k5.f17055s) != null && (e6 = i6.f16997D) != null && e6.f()))) || k5.f17054r.f17017G.f() || ((i5 = k5.f17055s) != null && (e5 = i5.f16997D) != null && e5.f()))) {
            D d6 = this.f17074a;
            if (d5 == d6) {
                aVar = this.f17082i;
                C3.l.c(aVar);
            } else {
                aVar = null;
            }
            if (z4) {
                r1 = k5.f17043g ? b(d5, aVar) : false;
                if (z5 && ((r1 || k5.f17044h) && C3.l.a(d5.G(), Boolean.TRUE))) {
                    d5.H();
                }
            } else {
                boolean c5 = k5.f17040d ? c(d5, aVar) : false;
                if (z5 && k5.f17041e && (d5 == d6 || ((s5 = d5.s()) != null && s5.F() && k5.f17054r.f17016F))) {
                    if (d5 == d6) {
                        if (d5.f16963R == 3) {
                            d5.g();
                        }
                        D s6 = d5.s();
                        if (s6 == null || (c1766t = (C1766t) s6.I.f5730c) == null || (placementScope = c1766t.f17062v) == null) {
                            placementScope = ((C1842s) G.a(d5)).getPlacementScope();
                        }
                        AbstractC1623Q.f(placementScope, k5.f17054r, 0, 0);
                    } else {
                        d5.O();
                    }
                    ((P.d) this.f17078e.f10393n).b(d5);
                    d5.f16961P = true;
                }
                r1 = c5;
            }
            d();
        }
        return r1;
    }

    public final void n(D d5) {
        P.d v4 = d5.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                if (i(d6)) {
                    if (AbstractC1753f.p(d6)) {
                        o(d6, true);
                    } else {
                        n(d6);
                    }
                }
                i6++;
            } while (i6 < i5);
        }
    }

    public final void o(D d5, boolean z4) {
        T0.a aVar;
        if (d5.f16962Q) {
            return;
        }
        if (d5 == this.f17074a) {
            aVar = this.f17082i;
            C3.l.c(aVar);
        } else {
            aVar = null;
        }
        if (z4) {
            b(d5, aVar);
        } else {
            c(d5, aVar);
        }
    }

    public final boolean p(D d5, boolean z4) {
        int c5 = AbstractC1254i.c(d5.f16955J.f17039c);
        if (c5 == 0 || c5 == 1) {
            return false;
        }
        if (c5 == 2 || c5 == 3) {
            this.f17081h.b(new O(d5, false, z4));
            return false;
        }
        if (c5 != 4) {
            throw new RuntimeException();
        }
        K k5 = d5.f16955J;
        if (k5.f17040d && !z4) {
            return false;
        }
        k5.f17040d = true;
        if (d5.f16962Q) {
            return false;
        }
        if (!d5.F() && !h(d5)) {
            return false;
        }
        D s5 = d5.s();
        if (s5 == null || !s5.f16955J.f17040d) {
            this.f17075b.r(d5, false);
        }
        return !this.f17077d;
    }

    public final void q(long j5) {
        T0.a aVar = this.f17082i;
        if (aVar == null ? false : T0.a.b(aVar.f7189a, j5)) {
            return;
        }
        if (!(!this.f17076c)) {
            e3.d.X("updateRootConstraints called while measuring");
            throw null;
        }
        this.f17082i = new T0.a(j5);
        D d5 = this.f17074a;
        D d6 = d5.f16967p;
        K k5 = d5.f16955J;
        if (d6 != null) {
            k5.f17043g = true;
        }
        k5.f17040d = true;
        this.f17075b.r(d5, d6 != null);
    }
}
