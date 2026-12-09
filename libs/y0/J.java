package y0;

import C.C0074g;
import N.C0379u;
import f1.AbstractC0703a;
import j0.C0839b;
import java.util.List;
import p.AbstractC1254i;
import p3.C1305m;
import r.C1370d;
import w0.AbstractC1623Q;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import z0.C1842s;

/* loaded from: classes.dex */
public final class J extends AbstractC1624S implements InterfaceC1615I, InterfaceC1748a, S {

    /* renamed from: A, reason: collision with root package name */
    public C0839b f17011A;

    /* renamed from: B, reason: collision with root package name */
    public float f17012B;

    /* renamed from: D, reason: collision with root package name */
    public Object f17014D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f17015E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f17016F;

    /* renamed from: J, reason: collision with root package name */
    public boolean f17018J;

    /* renamed from: L, reason: collision with root package name */
    public float f17020L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f17021M;

    /* renamed from: N, reason: collision with root package name */
    public B3.c f17022N;

    /* renamed from: O, reason: collision with root package name */
    public C0839b f17023O;

    /* renamed from: Q, reason: collision with root package name */
    public float f17025Q;

    /* renamed from: R, reason: collision with root package name */
    public final C0074g f17026R;

    /* renamed from: S, reason: collision with root package name */
    public boolean f17027S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ K f17028T;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17029s;

    /* renamed from: v, reason: collision with root package name */
    public boolean f17032v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17033w;

    /* renamed from: z, reason: collision with root package name */
    public B3.c f17036z;

    /* renamed from: t, reason: collision with root package name */
    public int f17030t = Integer.MAX_VALUE;

    /* renamed from: u, reason: collision with root package name */
    public int f17031u = Integer.MAX_VALUE;

    /* renamed from: x, reason: collision with root package name */
    public int f17034x = 3;

    /* renamed from: y, reason: collision with root package name */
    public long f17035y = 0;

    /* renamed from: C, reason: collision with root package name */
    public boolean f17013C = true;

    /* renamed from: G, reason: collision with root package name */
    public final E f17017G = new E(this, 0);
    public final P.d H = new P.d(new J[16]);
    public boolean I = true;

    /* renamed from: K, reason: collision with root package name */
    public final C1305m f17019K = new C1305m(12, this);

    /* renamed from: P, reason: collision with root package name */
    public long f17024P = 0;

    public J(K k5) {
        this.f17028T = k5;
        this.f17026R = new C0074g(k5, 13, this);
    }

    public final void D0() {
        int i5;
        K k5 = this.f17028T;
        D.S(k5.f17037a, false, 7);
        D d5 = k5.f17037a;
        D s5 = d5.s();
        if (s5 == null || d5.f16963R != 3) {
            return;
        }
        int c5 = AbstractC1254i.c(s5.f16955J.f17039c);
        if (c5 != 0) {
            i5 = 2;
            if (c5 != 2) {
                i5 = s5.f16963R;
            }
        } else {
            i5 = 1;
        }
        d5.f16963R = i5;
    }

    public final void E0() {
        this.f17021M = true;
        K k5 = this.f17028T;
        D s5 = k5.f17037a.s();
        float f5 = n().f17120L;
        C0379u c0379u = k5.f17037a.I;
        Y y2 = (Y) c0379u.f5731d;
        while (y2 != ((C1766t) c0379u.f5730c)) {
            C3.l.d(y2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C1771y c1771y = (C1771y) y2;
            f5 += c1771y.f17120L;
            y2 = c1771y.f17111A;
        }
        if (f5 != this.f17020L) {
            this.f17020L = f5;
            if (s5 != null) {
                s5.L();
            }
            if (s5 != null) {
                s5.y();
            }
        }
        if (!this.f17015E) {
            if (s5 != null) {
                s5.y();
            }
            u0();
            if (this.f17029s && s5 != null) {
                s5.R(false);
            }
        }
        if (s5 == null) {
            this.f17031u = 0;
        } else if (!this.f17029s) {
            K k6 = s5.f16955J;
            if (k6.f17039c == 3) {
                if (this.f17031u != Integer.MAX_VALUE) {
                    e3.d.Y("Place was called on a node which was placed already");
                    throw null;
                }
                int i5 = k6.f17047k;
                this.f17031u = i5;
                k6.f17047k = i5 + 1;
            }
        }
        v();
    }

    public final void F0(long j5, float f5, B3.c cVar, C0839b c0839b) {
        K k5 = this.f17028T;
        D d5 = k5.f17037a;
        if (!(!d5.f16962Q)) {
            e3.d.X("place is called on a deactivated node");
            throw null;
        }
        k5.f17039c = 3;
        this.f17035y = j5;
        this.f17012B = f5;
        this.f17036z = cVar;
        this.f17011A = c0839b;
        this.f17033w = true;
        this.f17021M = false;
        e0 a5 = G.a(d5);
        if (k5.f17041e || !this.f17015E) {
            this.f17017G.f16984g = false;
            k5.d(false);
            this.f17022N = cVar;
            this.f17024P = j5;
            this.f17025Q = f5;
            this.f17023O = c0839b;
            g0 snapshotObserver = ((C1842s) a5).getSnapshotObserver();
            snapshotObserver.a(k5.f17037a, snapshotObserver.f17162f, this.f17026R);
        } else {
            Y a6 = k5.a();
            a6.l1(T0.h.c(j5, a6.f16038r), f5, cVar, c0839b);
            E0();
        }
        k5.f17039c = 5;
    }

    public final void G0(long j5, float f5, B3.c cVar, C0839b c0839b) {
        AbstractC1623Q placementScope;
        this.f17016F = true;
        boolean a5 = T0.h.a(j5, this.f17035y);
        boolean z4 = false;
        K k5 = this.f17028T;
        if (!a5 || this.f17027S) {
            if (k5.f17049m || k5.f17048l || this.f17027S) {
                k5.f17041e = true;
                this.f17027S = false;
            }
            x0();
        }
        if (AbstractC1753f.p(k5.f17037a)) {
            Y y2 = k5.a().f17112B;
            D d5 = k5.f17037a;
            if (y2 == null || (placementScope = y2.f17062v) == null) {
                placementScope = ((C1842s) G.a(d5)).getPlacementScope();
            }
            I i5 = k5.f17055s;
            C3.l.c(i5);
            D s5 = d5.s();
            if (s5 != null) {
                s5.f16955J.f17046j = 0;
            }
            i5.f17005u = Integer.MAX_VALUE;
            AbstractC1623Q.d(placementScope, i5, (int) (j5 >> 32), (int) (4294967295L & j5));
        }
        I i6 = k5.f17055s;
        if (i6 != null && !i6.f17007w) {
            z4 = true;
        }
        if (true ^ z4) {
            F0(j5, f5, cVar, c0839b);
        } else {
            e3.d.Y("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    public final boolean H0(long j5) {
        K k5 = this.f17028T;
        D d5 = k5.f17037a;
        boolean z4 = true;
        if (!(!d5.f16962Q)) {
            e3.d.X("measure is called on a deactivated node");
            throw null;
        }
        e0 a5 = G.a(d5);
        D d6 = k5.f17037a;
        D s5 = d6.s();
        d6.H = d6.H || (s5 != null && s5.H);
        if (!d6.f16955J.f17040d && T0.a.b(this.f16037q, j5)) {
            ((C1842s) a5).m(d6, false);
            d6.U();
            return false;
        }
        this.f17017G.f16983f = false;
        P.d v4 = d6.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                ((D) objArr[i6]).f16955J.f17054r.f17017G.f16980c = false;
                i6++;
            } while (i6 < i5);
        }
        this.f17032v = true;
        long j6 = k5.a().f16036p;
        p0(j5);
        if (k5.f17039c != 5) {
            e3.d.Y("layout state is not idle before measure starts");
            throw null;
        }
        k5.f17039c = 1;
        k5.f17040d = false;
        k5.f17056t = j5;
        g0 snapshotObserver = ((C1842s) G.a(d6)).getSnapshotObserver();
        snapshotObserver.a(d6, snapshotObserver.f17159c, k5.f17057u);
        if (k5.f17039c == 1) {
            k5.f17041e = true;
            k5.f17042f = true;
            k5.f17039c = 5;
        }
        if (T0.j.a(k5.a().f16036p, j6) && k5.a().f16034n == this.f16034n && k5.a().f16035o == this.f16035o) {
            z4 = false;
        }
        n0(q0.c.d(k5.a().f16034n, k5.a().f16035o));
        return z4;
    }

    @Override // y0.S
    public final void U(boolean z4) {
        K k5 = this.f17028T;
        boolean z5 = k5.a().f17059s;
        if (z4 != z5) {
            k5.a().f17059s = z5;
            this.f17027S = true;
        }
    }

    @Override // w0.InterfaceC1615I
    public final int a0(int i5) {
        D0();
        return this.f17028T.a().a0(i5);
    }

    @Override // w0.InterfaceC1615I
    public final AbstractC1624S b(long j5) {
        int i5;
        K k5 = this.f17028T;
        D d5 = k5.f17037a;
        if (d5.f16963R == 3) {
            d5.f();
        }
        D d6 = k5.f17037a;
        if (AbstractC1753f.p(d6)) {
            I i6 = k5.f17055s;
            C3.l.c(i6);
            i6.f17006v = 3;
            i6.b(j5);
        }
        D s5 = d6.s();
        if (s5 == null) {
            this.f17034x = 3;
        } else {
            if (this.f17034x != 3 && !d6.H) {
                e3.d.Y("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            K k6 = s5.f16955J;
            int c5 = AbstractC1254i.c(k6.f17039c);
            if (c5 != 0) {
                i5 = 2;
                if (c5 != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0703a.s(k6.f17039c)));
                }
            } else {
                i5 = 1;
            }
            this.f17034x = i5;
        }
        H0(j5);
        return this;
    }

    @Override // y0.InterfaceC1748a
    public final void b0() {
        D.S(this.f17028T.f17037a, false, 7);
    }

    @Override // w0.InterfaceC1615I
    public final int c(int i5) {
        D0();
        return this.f17028T.a().c(i5);
    }

    @Override // w0.InterfaceC1615I
    public final int e0(int i5) {
        D0();
        return this.f17028T.a().e0(i5);
    }

    @Override // w0.InterfaceC1615I
    public final int g0(int i5) {
        D0();
        return this.f17028T.a().g0(i5);
    }

    @Override // w0.AbstractC1624S, w0.InterfaceC1615I
    public final Object h() {
        return this.f17014D;
    }

    @Override // y0.InterfaceC1748a
    public final void k(C1370d c1370d) {
        P.d v4 = this.f17028T.f17037a.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                c1370d.invoke(((D) objArr[i6]).f16955J.f17054r);
                i6++;
            } while (i6 < i5);
        }
    }

    @Override // w0.AbstractC1624S
    public final void k0(long j5, float f5, B3.c cVar) {
        G0(j5, f5, cVar, null);
    }

    @Override // y0.InterfaceC1748a
    public final E m() {
        return this.f17017G;
    }

    @Override // y0.InterfaceC1748a
    public final C1766t n() {
        return (C1766t) this.f17028T.f17037a.I.f5730c;
    }

    @Override // y0.InterfaceC1748a
    public final InterfaceC1748a q() {
        K k5;
        D s5 = this.f17028T.f17037a.s();
        if (s5 == null || (k5 = s5.f16955J) == null) {
            return null;
        }
        return k5.f17054r;
    }

    public final List q0() {
        K k5 = this.f17028T;
        k5.f17037a.b0();
        boolean z4 = this.I;
        P.d dVar = this.H;
        if (!z4) {
            return dVar.f();
        }
        D d5 = k5.f17037a;
        P.d v4 = d5.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                if (dVar.f6367p <= i6) {
                    dVar.b(d6.f16955J.f17054r);
                } else {
                    J j5 = d6.f16955J.f17054r;
                    Object[] objArr2 = dVar.f6365n;
                    Object obj = objArr2[i6];
                    objArr2[i6] = j5;
                }
                i6++;
            } while (i6 < i5);
        }
        dVar.o(d5.n().size(), dVar.f6367p);
        this.I = false;
        return dVar.f();
    }

    @Override // y0.InterfaceC1748a
    public final void requestLayout() {
        this.f17028T.f17037a.R(false);
    }

    public final void u0() {
        boolean z4 = this.f17015E;
        this.f17015E = true;
        D d5 = this.f17028T.f17037a;
        if (!z4) {
            K k5 = d5.f16955J;
            if (k5.f17040d) {
                D.S(d5, true, 6);
            } else if (k5.f17043g) {
                D.Q(d5, true, 6);
            }
        }
        C0379u c0379u = d5.I;
        Y y2 = ((C1766t) c0379u.f5730c).f17111A;
        for (Y y4 = (Y) c0379u.f5731d; !C3.l.a(y4, y2) && y4 != null; y4 = y4.f17111A) {
            if (y4.f17125Q) {
                y4.d1();
            }
        }
        P.d v4 = d5.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                if (d6.t() != Integer.MAX_VALUE) {
                    d6.f16955J.f17054r.u0();
                    D.T(d6);
                }
                i6++;
            } while (i6 < i5);
        }
    }

    @Override // y0.InterfaceC1748a
    public final void v() {
        P.d v4;
        int i5;
        boolean z4;
        this.f17018J = true;
        E e5 = this.f17017G;
        e5.i();
        K k5 = this.f17028T;
        boolean z5 = k5.f17041e;
        D d5 = k5.f17037a;
        if (z5 && (i5 = (v4 = d5.v()).f6367p) > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                K k6 = d6.f16955J;
                if (k6.f17040d) {
                    J j5 = k6.f17054r;
                    if (j5.f17034x == 1) {
                        T0.a aVar = j5.f17032v ? new T0.a(j5.f16037q) : null;
                        if (aVar != null) {
                            if (d6.f16963R == 3) {
                                d6.f();
                            }
                            z4 = d6.f16955J.f17054r.H0(aVar.f7189a);
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            D.S(d5, false, 7);
                        }
                    }
                }
                i6++;
            } while (i6 < i5);
        }
        if (k5.f17042f || (!n().f17061u && k5.f17041e)) {
            k5.f17041e = false;
            int i7 = k5.f17039c;
            k5.f17039c = 3;
            k5.e(false);
            g0 snapshotObserver = ((C1842s) G.a(d5)).getSnapshotObserver();
            snapshotObserver.a(d5, snapshotObserver.f17161e, this.f17019K);
            k5.f17039c = i7;
            if (n().f17061u && k5.f17048l) {
                requestLayout();
            }
            k5.f17042f = false;
        }
        if (e5.f16981d) {
            e5.f16982e = true;
        }
        if (e5.f16979b && e5.f()) {
            e5.h();
        }
        this.f17018J = false;
    }

    public final void v0() {
        if (this.f17015E) {
            int i5 = 0;
            this.f17015E = false;
            K k5 = this.f17028T;
            C0379u c0379u = k5.f17037a.I;
            Y y2 = ((C1766t) c0379u.f5730c).f17111A;
            for (Y y4 = (Y) c0379u.f5731d; !C3.l.a(y4, y2) && y4 != null; y4 = y4.f17111A) {
                if (y4.f17126R != null) {
                    if (y4.f17127S != null) {
                        y4.f17127S = null;
                    }
                    y4.t1(null, false);
                    y4.f17128y.R(false);
                }
            }
            P.d v4 = k5.f17037a.v();
            int i6 = v4.f6367p;
            if (i6 > 0) {
                Object[] objArr = v4.f6365n;
                do {
                    ((D) objArr[i5]).f16955J.f17054r.v0();
                    i5++;
                } while (i5 < i6);
            }
        }
    }

    @Override // y0.InterfaceC1748a
    public final boolean w() {
        return this.f17015E;
    }

    public final void x0() {
        P.d v4;
        int i5;
        K k5 = this.f17028T;
        if (k5.f17050n <= 0 || (i5 = (v4 = k5.f17037a.v()).f6367p) <= 0) {
            return;
        }
        Object[] objArr = v4.f6365n;
        int i6 = 0;
        do {
            D d5 = (D) objArr[i6];
            K k6 = d5.f16955J;
            if ((k6.f17048l || k6.f17049m) && !k6.f17041e) {
                d5.R(false);
            }
            k6.f17054r.x0();
            i6++;
        } while (i6 < i5);
    }
}
