package y0;

import K.C0254k0;
import j0.C0839b;
import p.AbstractC1254i;
import r.C1370d;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import z0.C1842s;

/* loaded from: classes.dex */
public final class I extends AbstractC1624S implements InterfaceC1615I, InterfaceC1748a, S {

    /* renamed from: A, reason: collision with root package name */
    public B3.c f16994A;

    /* renamed from: B, reason: collision with root package name */
    public C0839b f16995B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f16996C;

    /* renamed from: G, reason: collision with root package name */
    public boolean f17000G;
    public Object I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f17001J;

    /* renamed from: K, reason: collision with root package name */
    public final /* synthetic */ K f17002K;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17003s;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17007w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f17008x;

    /* renamed from: y, reason: collision with root package name */
    public T0.a f17009y;

    /* renamed from: t, reason: collision with root package name */
    public int f17004t = Integer.MAX_VALUE;

    /* renamed from: u, reason: collision with root package name */
    public int f17005u = Integer.MAX_VALUE;

    /* renamed from: v, reason: collision with root package name */
    public int f17006v = 3;

    /* renamed from: z, reason: collision with root package name */
    public long f17010z = 0;

    /* renamed from: D, reason: collision with root package name */
    public final E f16997D = new E(this, 1);

    /* renamed from: E, reason: collision with root package name */
    public final P.d f16998E = new P.d(new I[16]);

    /* renamed from: F, reason: collision with root package name */
    public boolean f16999F = true;
    public boolean H = true;

    public I(K k5) {
        this.f17002K = k5;
        this.I = k5.f17054r.f17014D;
    }

    public final void D0() {
        K k5;
        int i5;
        this.f17001J = true;
        D s5 = this.f17002K.f17037a.s();
        if (!this.f16996C) {
            q0();
            if (this.f17003s && s5 != null) {
                s5.P(false);
            }
        }
        if (s5 == null) {
            this.f17005u = 0;
        } else if (!this.f17003s && ((i5 = (k5 = s5.f16955J).f17039c) == 3 || i5 == 4)) {
            if (this.f17005u != Integer.MAX_VALUE) {
                e3.d.Y("Place was called on a node which was placed already");
                throw null;
            }
            int i6 = k5.f17046j;
            this.f17005u = i6;
            k5.f17046j = i6 + 1;
        }
        v();
    }

    public final void E0(long j5, B3.c cVar, C0839b c0839b) {
        K k5 = this.f17002K;
        if (!(!k5.f17037a.f16962Q)) {
            e3.d.X("place is called on a deactivated node");
            throw null;
        }
        k5.f17039c = 4;
        this.f17007w = true;
        this.f17001J = false;
        if (!T0.h.a(j5, this.f17010z)) {
            if (k5.f17052p || k5.f17051o) {
                k5.f17044h = true;
            }
            v0();
        }
        D d5 = k5.f17037a;
        e0 a5 = G.a(d5);
        if (k5.f17044h || !this.f16996C) {
            k5.f(false);
            this.f16997D.f16984g = false;
            g0 snapshotObserver = ((C1842s) a5).getSnapshotObserver();
            H h5 = new H(k5, a5, j5);
            snapshotObserver.getClass();
            if (d5.f16967p != null) {
                snapshotObserver.a(d5, snapshotObserver.f17163g, h5);
            } else {
                snapshotObserver.a(d5, snapshotObserver.f17162f, h5);
            }
        } else {
            N V0 = k5.a().V0();
            C3.l.c(V0);
            V0.N0(T0.h.c(j5, V0.f16038r));
            D0();
        }
        this.f17010z = j5;
        this.f16994A = cVar;
        this.f16995B = c0839b;
        k5.f17039c = 5;
    }

    public final boolean F0(long j5) {
        K k5 = this.f17002K;
        D d5 = k5.f17037a;
        if (!(!d5.f16962Q)) {
            e3.d.X("measure is called on a deactivated node");
            throw null;
        }
        D s5 = d5.s();
        D d6 = k5.f17037a;
        d6.H = d6.H || (s5 != null && s5.H);
        if (!d6.f16955J.f17043g) {
            T0.a aVar = this.f17009y;
            if (aVar == null ? false : T0.a.b(aVar.f7189a, j5)) {
                e0 e0Var = d6.f16973v;
                if (e0Var != null) {
                    ((C1842s) e0Var).m(d6, true);
                }
                d6.U();
                return false;
            }
        }
        this.f17009y = new T0.a(j5);
        p0(j5);
        this.f16997D.f16983f = false;
        P.d v4 = d6.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                I i7 = ((D) objArr[i6]).f16955J.f17055s;
                C3.l.c(i7);
                i7.f16997D.f16980c = false;
                i6++;
            } while (i6 < i5);
        }
        long d7 = this.f17008x ? this.f16036p : q0.c.d(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f17008x = true;
        N V0 = k5.a().V0();
        if (!(V0 != null)) {
            e3.d.Y("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        k5.f17039c = 2;
        k5.f17043g = false;
        g0 snapshotObserver = ((C1842s) G.a(d6)).getSnapshotObserver();
        P0.e eVar = new P0.e(1, j5, k5);
        snapshotObserver.getClass();
        if (d6.f16967p != null) {
            snapshotObserver.a(d6, snapshotObserver.f17158b, eVar);
        } else {
            snapshotObserver.a(d6, snapshotObserver.f17159c, eVar);
        }
        k5.f17044h = true;
        k5.f17045i = true;
        if (AbstractC1753f.p(d6)) {
            k5.f17041e = true;
            k5.f17042f = true;
        } else {
            k5.f17040d = true;
        }
        k5.f17039c = 5;
        n0(q0.c.d(V0.f16034n, V0.f16035o));
        return (((int) (d7 >> 32)) == V0.f16034n && ((int) (4294967295L & d7)) == V0.f16035o) ? false : true;
    }

    @Override // y0.S
    public final void U(boolean z4) {
        N V0;
        K k5 = this.f17002K;
        N V02 = k5.a().V0();
        if (Boolean.valueOf(z4).equals(V02 != null ? Boolean.valueOf(V02.f17059s) : null) || (V0 = k5.a().V0()) == null) {
            return;
        }
        V0.f17059s = z4;
    }

    @Override // w0.InterfaceC1615I
    public final int a0(int i5) {
        x0();
        N V0 = this.f17002K.a().V0();
        C3.l.c(V0);
        return V0.a0(i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r1 != null ? r1.f16955J.f17039c : 0) == 4) goto L14;
     */
    @Override // w0.InterfaceC1615I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final w0.AbstractC1624S b(long r7) {
        /*
            r6 = this;
            y0.K r0 = r6.f17002K
            y0.D r1 = r0.f17037a
            y0.D r1 = r1.s()
            r2 = 0
            if (r1 == 0) goto L10
            y0.K r1 = r1.f16955J
            int r1 = r1.f17039c
            goto L11
        L10:
            r1 = r2
        L11:
            r3 = 2
            y0.D r4 = r0.f17037a
            if (r1 == r3) goto L25
            y0.D r1 = r4.s()
            if (r1 == 0) goto L21
            y0.K r1 = r1.f16955J
            int r1 = r1.f17039c
            goto L22
        L21:
            r1 = r2
        L22:
            r5 = 4
            if (r1 != r5) goto L27
        L25:
            r0.f17038b = r2
        L27:
            y0.D r0 = r4.s()
            r1 = 3
            if (r0 == 0) goto L66
            int r2 = r6.f17006v
            if (r2 == r1) goto L3e
            boolean r2 = r4.H
            if (r2 == 0) goto L37
            goto L3e
        L37:
            java.lang.String r7 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            e3.d.Y(r7)
            r7 = 0
            throw r7
        L3e:
            y0.K r0 = r0.f16955J
            int r2 = r0.f17039c
            int r2 = p.AbstractC1254i.c(r2)
            r5 = 1
            if (r2 == 0) goto L62
            if (r2 == r5) goto L62
            if (r2 == r3) goto L63
            if (r2 != r1) goto L50
            goto L63
        L50:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            int r8 = r0.f17039c
            java.lang.String r8 = f1.AbstractC0703a.s(r8)
            java.lang.String r0 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            java.lang.String r8 = r0.concat(r8)
            r7.<init>(r8)
            throw r7
        L62:
            r3 = r5
        L63:
            r6.f17006v = r3
            goto L68
        L66:
            r6.f17006v = r1
        L68:
            int r0 = r4.f16963R
            if (r0 != r1) goto L6f
            r4.f()
        L6f:
            r6.F0(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.I.b(long):w0.S");
    }

    @Override // y0.InterfaceC1748a
    public final void b0() {
        D.Q(this.f17002K.f17037a, false, 7);
    }

    @Override // w0.InterfaceC1615I
    public final int c(int i5) {
        x0();
        N V0 = this.f17002K.a().V0();
        C3.l.c(V0);
        return V0.c(i5);
    }

    @Override // w0.InterfaceC1615I
    public final int e0(int i5) {
        x0();
        N V0 = this.f17002K.a().V0();
        C3.l.c(V0);
        return V0.e0(i5);
    }

    @Override // w0.InterfaceC1615I
    public final int g0(int i5) {
        x0();
        N V0 = this.f17002K.a().V0();
        C3.l.c(V0);
        return V0.g0(i5);
    }

    @Override // w0.AbstractC1624S, w0.InterfaceC1615I
    public final Object h() {
        return this.I;
    }

    @Override // y0.InterfaceC1748a
    public final void k(C1370d c1370d) {
        P.d v4 = this.f17002K.f17037a.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                I i7 = ((D) objArr[i6]).f16955J.f17055s;
                C3.l.c(i7);
                c1370d.invoke(i7);
                i6++;
            } while (i6 < i5);
        }
    }

    @Override // w0.AbstractC1624S
    public final void k0(long j5, float f5, B3.c cVar) {
        E0(j5, cVar, null);
    }

    @Override // y0.InterfaceC1748a
    public final E m() {
        return this.f16997D;
    }

    @Override // y0.InterfaceC1748a
    public final C1766t n() {
        return (C1766t) this.f17002K.f17037a.I.f5730c;
    }

    @Override // y0.InterfaceC1748a
    public final InterfaceC1748a q() {
        K k5;
        D s5 = this.f17002K.f17037a.s();
        if (s5 == null || (k5 = s5.f16955J) == null) {
            return null;
        }
        return k5.f17055s;
    }

    public final void q0() {
        boolean z4 = this.f16996C;
        this.f16996C = true;
        K k5 = this.f17002K;
        if (!z4 && k5.f17043g) {
            D.Q(k5.f17037a, true, 6);
        }
        P.d v4 = k5.f17037a.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d5 = (D) objArr[i6];
                I i7 = d5.f16955J.f17055s;
                if (i7 == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.".toString());
                }
                if (i7.f17005u != Integer.MAX_VALUE) {
                    i7.q0();
                    D.T(d5);
                }
                i6++;
            } while (i6 < i5);
        }
    }

    @Override // y0.InterfaceC1748a
    public final void requestLayout() {
        this.f17002K.f17037a.P(false);
    }

    public final void u0() {
        if (this.f16996C) {
            int i5 = 0;
            this.f16996C = false;
            P.d v4 = this.f17002K.f17037a.v();
            int i6 = v4.f6367p;
            if (i6 > 0) {
                Object[] objArr = v4.f6365n;
                do {
                    I i7 = ((D) objArr[i5]).f16955J.f17055s;
                    C3.l.c(i7);
                    i7.u0();
                    i5++;
                } while (i5 < i6);
            }
        }
    }

    @Override // y0.InterfaceC1748a
    public final void v() {
        P.d v4;
        int i5;
        this.f17000G = true;
        E e5 = this.f16997D;
        e5.i();
        K k5 = this.f17002K;
        boolean z4 = k5.f17044h;
        D d5 = k5.f17037a;
        if (z4 && (i5 = (v4 = d5.v()).f6367p) > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                if (d6.f16955J.f17043g && d6.q() == 1) {
                    K k6 = d6.f16955J;
                    I i7 = k6.f17055s;
                    C3.l.c(i7);
                    I i8 = k6.f17055s;
                    T0.a aVar = i8 != null ? i8.f17009y : null;
                    C3.l.c(aVar);
                    if (i7.F0(aVar.f7189a)) {
                        D.Q(d5, false, 7);
                    }
                }
                i6++;
            } while (i6 < i5);
        }
        N n5 = n().f17202Z;
        C3.l.c(n5);
        if (k5.f17045i || (!n5.f17061u && k5.f17044h)) {
            k5.f17044h = false;
            int i9 = k5.f17039c;
            k5.f17039c = 4;
            e0 a5 = G.a(d5);
            k5.g(false);
            g0 snapshotObserver = ((C1842s) a5).getSnapshotObserver();
            C0254k0 c0254k0 = new C0254k0(this, (C1765s) n5, k5, 8);
            snapshotObserver.getClass();
            if (d5.f16967p != null) {
                snapshotObserver.a(d5, snapshotObserver.f17164h, c0254k0);
            } else {
                snapshotObserver.a(d5, snapshotObserver.f17161e, c0254k0);
            }
            k5.f17039c = i9;
            if (k5.f17051o && n5.f17061u) {
                requestLayout();
            }
            k5.f17045i = false;
        }
        if (e5.f16981d) {
            e5.f16982e = true;
        }
        if (e5.f16979b && e5.f()) {
            e5.h();
        }
        this.f17000G = false;
    }

    public final void v0() {
        P.d v4;
        int i5;
        K k5 = this.f17002K;
        if (k5.f17053q <= 0 || (i5 = (v4 = k5.f17037a.v()).f6367p) <= 0) {
            return;
        }
        Object[] objArr = v4.f6365n;
        int i6 = 0;
        do {
            D d5 = (D) objArr[i6];
            K k6 = d5.f16955J;
            if ((k6.f17051o || k6.f17052p) && !k6.f17044h) {
                d5.P(false);
            }
            I i7 = k6.f17055s;
            if (i7 != null) {
                i7.v0();
            }
            i6++;
        } while (i6 < i5);
    }

    @Override // y0.InterfaceC1748a
    public final boolean w() {
        return this.f16996C;
    }

    public final void x0() {
        int i5;
        K k5 = this.f17002K;
        D.Q(k5.f17037a, false, 7);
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
}
