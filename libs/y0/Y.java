package y0;

import C.C0093p0;
import N.C0379u;
import X.AbstractC0472g;
import a.AbstractC0474a;
import e4.AbstractC0691c;
import f0.C0698b;
import f0.C0699c;
import f0.C0700d;
import f0.C0702f;
import j0.C0839b;
import java.util.LinkedHashMap;
import p3.AbstractC1304l;
import p3.AbstractC1307o;
import p3.C1305m;
import w0.AbstractC1629X;
import w0.C1614H;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1650t;
import z0.AbstractC1798K;
import z0.C1842s;

/* loaded from: classes.dex */
public abstract class Y extends M implements InterfaceC1615I, InterfaceC1650t, f0 {

    /* renamed from: T, reason: collision with root package name */
    public static final g0.O f17106T;

    /* renamed from: U, reason: collision with root package name */
    public static final C1767u f17107U;

    /* renamed from: V, reason: collision with root package name */
    public static final float[] f17108V;

    /* renamed from: W, reason: collision with root package name */
    public static final C1751d f17109W;

    /* renamed from: X, reason: collision with root package name */
    public static final C1751d f17110X;

    /* renamed from: A, reason: collision with root package name */
    public Y f17111A;

    /* renamed from: B, reason: collision with root package name */
    public Y f17112B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f17113C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f17114D;

    /* renamed from: E, reason: collision with root package name */
    public B3.c f17115E;

    /* renamed from: F, reason: collision with root package name */
    public T0.b f17116F;

    /* renamed from: G, reason: collision with root package name */
    public T0.k f17117G;
    public InterfaceC1617K I;

    /* renamed from: J, reason: collision with root package name */
    public LinkedHashMap f17118J;

    /* renamed from: L, reason: collision with root package name */
    public float f17120L;

    /* renamed from: M, reason: collision with root package name */
    public C0698b f17121M;

    /* renamed from: N, reason: collision with root package name */
    public C1767u f17122N;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f17125Q;

    /* renamed from: R, reason: collision with root package name */
    public d0 f17126R;

    /* renamed from: S, reason: collision with root package name */
    public C0839b f17127S;

    /* renamed from: y, reason: collision with root package name */
    public final D f17128y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f17129z;
    public float H = 0.8f;

    /* renamed from: K, reason: collision with root package name */
    public long f17119K = 0;

    /* renamed from: O, reason: collision with root package name */
    public final C0093p0 f17123O = new C0093p0(15, this);

    /* renamed from: P, reason: collision with root package name */
    public final C1305m f17124P = new C1305m(14, this);

    /* JADX WARN: Type inference failed for: r0v0, types: [g0.O, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.f9613o = 1.0f;
        obj.f9614p = 1.0f;
        obj.f9615q = 1.0f;
        long j5 = g0.B.f9583a;
        obj.f9619u = j5;
        obj.f9620v = j5;
        obj.f9624z = 8.0f;
        obj.f9605A = g0.X.f9651b;
        obj.f9606B = g0.L.f9599a;
        obj.f9608D = 0;
        obj.f9609E = 9205357640488583168L;
        obj.f9610F = AbstractC0474a.a();
        obj.f9611G = T0.k.f7205n;
        f17106T = obj;
        f17107U = new C1767u();
        f17108V = g0.E.a();
        f17109W = new C1751d(1);
        f17110X = new C1751d(2);
    }

    public Y(D d5) {
        this.f17128y = d5;
        this.f17116F = d5.f16951D;
        this.f17117G = d5.f16952E;
    }

    public static Y p1(InterfaceC1650t interfaceC1650t) {
        Y y2;
        C1614H c1614h = interfaceC1650t instanceof C1614H ? (C1614H) interfaceC1650t : null;
        if (c1614h != null && (y2 = c1614h.f16026n.f17069y) != null) {
            return y2;
        }
        C3.l.d(interfaceC1650t, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (Y) interfaceC1650t;
    }

    @Override // w0.InterfaceC1650t
    public final long C(long j5) {
        if (X0().f7945z) {
            return f1(AbstractC1629X.g(this), ((C1842s) G.a(this.f17128y)).G(j5));
        }
        e3.d.Y("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // y0.f0
    public final boolean D() {
        return (this.f17126R == null || this.f17113C || !this.f17128y.E()) ? false : true;
    }

    @Override // y0.M
    public final InterfaceC1650t D0() {
        return this;
    }

    @Override // y0.M
    public final boolean E0() {
        return this.I != null;
    }

    @Override // y0.M
    public final D F0() {
        return this.f17128y;
    }

    @Override // y0.M
    public final InterfaceC1617K G0() {
        InterfaceC1617K interfaceC1617K = this.I;
        if (interfaceC1617K != null) {
            return interfaceC1617K;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    @Override // y0.M
    public final M H0() {
        return this.f17112B;
    }

    @Override // y0.M
    public final long I0() {
        return this.f17119K;
    }

    @Override // w0.InterfaceC1650t
    public final boolean J() {
        return X0().f7945z;
    }

    @Override // y0.M
    public final void K0() {
        C0839b c0839b = this.f17127S;
        if (c0839b != null) {
            k1(this.f17119K, this.f17120L, c0839b);
        } else {
            k0(this.f17119K, this.f17120L, this.f17115E);
        }
    }

    public final void L0(Y y2, C0698b c0698b, boolean z4) {
        if (y2 == this) {
            return;
        }
        Y y4 = this.f17112B;
        if (y4 != null) {
            y4.L0(y2, c0698b, z4);
        }
        long j5 = this.f17119K;
        float f5 = (int) (j5 >> 32);
        c0698b.f9511a -= f5;
        c0698b.f9513c -= f5;
        float f6 = (int) (j5 & 4294967295L);
        c0698b.f9512b -= f6;
        c0698b.f9514d -= f6;
        d0 d0Var = this.f17126R;
        if (d0Var != null) {
            d0Var.g(c0698b, true);
            if (this.f17114D && z4) {
                long j6 = this.f16036p;
                c0698b.a(0.0f, 0.0f, (int) (j6 >> 32), (int) (j6 & 4294967295L));
            }
        }
    }

    @Override // w0.InterfaceC1650t
    public final void M(float[] fArr) {
        e0 a5 = G.a(this.f17128y);
        s1(p1(AbstractC1629X.g(this)), fArr);
        C1842s c1842s = (C1842s) a5;
        c1842s.D();
        g0.E.g(fArr, c1842s.f17661b0);
        float d5 = C0699c.d(c1842s.f17665f0);
        float e5 = C0699c.e(c1842s.f17665f0);
        float[] fArr2 = c1842s.f17660a0;
        g0.E.d(fArr2);
        g0.E.i(fArr2, d5, e5);
        AbstractC1798K.v(fArr, fArr2);
    }

    public final long M0(Y y2, long j5) {
        if (y2 == this) {
            return j5;
        }
        Y y4 = this.f17112B;
        return (y4 == null || C3.l.a(y2, y4)) ? U0(j5, true) : U0(y4.M0(y2, j5), true);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [f0.b, java.lang.Object] */
    @Override // w0.InterfaceC1650t
    public final C0700d N(InterfaceC1650t interfaceC1650t, boolean z4) {
        if (!X0().f7945z) {
            e3.d.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!interfaceC1650t.J()) {
            e3.d.Y("LayoutCoordinates " + interfaceC1650t + " is not attached!");
            throw null;
        }
        Y p12 = p1(interfaceC1650t);
        p12.g1();
        Y T02 = T0(p12);
        C0698b c0698b = this.f17121M;
        C0698b c0698b2 = c0698b;
        if (c0698b == null) {
            ?? obj = new Object();
            obj.f9511a = 0.0f;
            obj.f9512b = 0.0f;
            obj.f9513c = 0.0f;
            obj.f9514d = 0.0f;
            this.f17121M = obj;
            c0698b2 = obj;
        }
        c0698b2.f9511a = 0.0f;
        c0698b2.f9512b = 0.0f;
        c0698b2.f9513c = (int) (interfaceC1650t.X() >> 32);
        c0698b2.f9514d = (int) (interfaceC1650t.X() & 4294967295L);
        Y y2 = p12;
        while (y2 != T02) {
            y2.m1(c0698b2, z4, false);
            if (c0698b2.b()) {
                return C0700d.f9516e;
            }
            Y y4 = y2.f17112B;
            C3.l.c(y4);
            y2 = y4;
        }
        L0(T02, c0698b2, z4);
        return new C0700d(c0698b2.f9511a, c0698b2.f9512b, c0698b2.f9513c, c0698b2.f9514d);
    }

    public final long N0(long j5) {
        return AbstractC0691c.i(Math.max(0.0f, (C0702f.d(j5) - h0()) / 2.0f), Math.max(0.0f, (C0702f.b(j5) - ((int) (this.f16036p & 4294967295L))) / 2.0f));
    }

    public final float O0(long j5, long j6) {
        if (h0() >= C0702f.d(j6) && ((int) (this.f16036p & 4294967295L)) >= C0702f.b(j6)) {
            return Float.POSITIVE_INFINITY;
        }
        long N02 = N0(j6);
        float d5 = C0702f.d(N02);
        float b5 = C0702f.b(N02);
        float d6 = C0699c.d(j5);
        float max = Math.max(0.0f, d6 < 0.0f ? -d6 : d6 - h0());
        float e5 = C0699c.e(j5);
        long r5 = e3.d.r(max, Math.max(0.0f, e5 < 0.0f ? -e5 : e5 - ((int) (this.f16036p & 4294967295L))));
        if ((d5 <= 0.0f && b5 <= 0.0f) || C0699c.d(r5) > d5 || C0699c.e(r5) > b5) {
            return Float.POSITIVE_INFINITY;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (r5 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (r5 & 4294967295L));
        return (intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat);
    }

    public final void P0(g0.r rVar, C0839b c0839b) {
        d0 d0Var = this.f17126R;
        if (d0Var != null) {
            d0Var.d(rVar, c0839b);
            return;
        }
        long j5 = this.f17119K;
        float f5 = (int) (j5 >> 32);
        float f6 = (int) (j5 & 4294967295L);
        rVar.j(f5, f6);
        R0(rVar, c0839b);
        rVar.j(-f5, -f6);
    }

    public final void Q0(g0.r rVar, x1.q qVar) {
        long j5 = this.f16036p;
        rVar.getClass();
        rVar.g(0.5f, 0.5f, ((int) (j5 >> 32)) - 0.5f, ((int) (j5 & 4294967295L)) - 0.5f, qVar);
    }

    public final void R0(g0.r rVar, C0839b c0839b) {
        Z.n Y02 = Y0(4);
        if (Y02 == null) {
            j1(rVar, c0839b);
            return;
        }
        D d5 = this.f17128y;
        d5.getClass();
        F sharedDrawScope = ((C1842s) G.a(d5)).getSharedDrawScope();
        long U4 = q0.c.U(this.f16036p);
        sharedDrawScope.getClass();
        P.d dVar = null;
        while (Y02 != null) {
            if (Y02 instanceof InterfaceC1762o) {
                sharedDrawScope.c(rVar, U4, this, (InterfaceC1762o) Y02, c0839b);
            } else if ((Y02.f7935p & 4) != 0 && (Y02 instanceof AbstractC1760m)) {
                int i5 = 0;
                for (Z.n nVar = ((AbstractC1760m) Y02).f17180B; nVar != null; nVar = nVar.f7938s) {
                    if ((nVar.f7935p & 4) != 0) {
                        i5++;
                        if (i5 == 1) {
                            Y02 = nVar;
                        } else {
                            if (dVar == null) {
                                dVar = new P.d(new Z.n[16]);
                            }
                            if (Y02 != null) {
                                dVar.b(Y02);
                                Y02 = null;
                            }
                            dVar.b(nVar);
                        }
                    }
                }
                if (i5 == 1) {
                }
            }
            Y02 = AbstractC1753f.f(dVar);
        }
    }

    public abstract void S0();

    public final Y T0(Y y2) {
        D d5 = y2.f17128y;
        D d6 = this.f17128y;
        if (d5 == d6) {
            Z.n X02 = y2.X0();
            Z.n nVar = X0().f7933n;
            if (!nVar.f7945z) {
                e3.d.Y("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (Z.n nVar2 = nVar.f7937r; nVar2 != null; nVar2 = nVar2.f7937r) {
                if ((nVar2.f7935p & 2) != 0 && nVar2 == X02) {
                    return y2;
                }
            }
            return this;
        }
        while (d5.f16974w > d6.f16974w) {
            d5 = d5.s();
            C3.l.c(d5);
        }
        D d7 = d6;
        while (d7.f16974w > d5.f16974w) {
            d7 = d7.s();
            C3.l.c(d7);
        }
        while (d5 != d7) {
            d5 = d5.s();
            d7 = d7.s();
            if (d5 == null || d7 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        return d7 == d6 ? this : d5 == y2.f17128y ? y2 : (C1766t) d5.I.f5730c;
    }

    public final long U0(long j5, boolean z4) {
        if (z4 || !this.f17059s) {
            long j6 = this.f17119K;
            j5 = e3.d.r(C0699c.d(j5) - ((int) (j6 >> 32)), C0699c.e(j5) - ((int) (j6 & 4294967295L)));
        }
        d0 d0Var = this.f17126R;
        return d0Var != null ? d0Var.a(j5, true) : j5;
    }

    public abstract N V0();

    public final long W0() {
        return this.f17116F.d0(this.f17128y.f16953F.g());
    }

    @Override // w0.InterfaceC1650t
    public final long X() {
        return this.f16036p;
    }

    public abstract Z.n X0();

    public final Z.n Y0(int i5) {
        boolean h5 = Z.h(i5);
        Z.n X02 = X0();
        if (!h5 && (X02 = X02.f7937r) == null) {
            return null;
        }
        for (Z.n Z02 = Z0(h5); Z02 != null && (Z02.f7936q & i5) != 0; Z02 = Z02.f7938s) {
            if ((Z02.f7935p & i5) != 0) {
                return Z02;
            }
            if (Z02 == X02) {
                return null;
            }
        }
        return null;
    }

    @Override // w0.InterfaceC1650t
    public final long Z(long j5) {
        if (!X0().f7945z) {
            e3.d.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        g1();
        for (Y y2 = this; y2 != null; y2 = y2.f17112B) {
            j5 = y2.q1(j5, true);
        }
        return j5;
    }

    public final Z.n Z0(boolean z4) {
        Z.n X02;
        C0379u c0379u = this.f17128y.I;
        if (((Y) c0379u.f5731d) == this) {
            return (Z.n) c0379u.f5733f;
        }
        if (z4) {
            Y y2 = this.f17112B;
            if (y2 != null && (X02 = y2.X0()) != null) {
                return X02.f7938s;
            }
        } else {
            Y y4 = this.f17112B;
            if (y4 != null) {
                return y4.X0();
            }
        }
        return null;
    }

    @Override // T0.b
    public final float a() {
        return this.f17128y.f16951D.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void a1(Z.n nVar, C1751d c1751d, long j5, r rVar, boolean z4, boolean z5) {
        if (nVar == null) {
            c1(c1751d, j5, rVar, z4, z5);
            return;
        }
        rVar.d(nVar, -1.0f, z5, new W(this, nVar, c1751d, j5, rVar, z4, z5));
        Y y2 = nVar.f7940u;
        if (y2 != null) {
            Z.n Z02 = y2.Z0(Z.h(16));
            if (Z02 != null && Z02.f7945z) {
                Z.n nVar2 = Z02.f7933n;
                if (!nVar2.f7945z) {
                    e3.d.Y("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((nVar2.f7936q & 16) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f7935p & 16) != 0) {
                            AbstractC1760m abstractC1760m = nVar2;
                            ?? r5 = 0;
                            while (abstractC1760m != 0) {
                                if (abstractC1760m instanceof j0) {
                                    if (((j0) abstractC1760m).a0()) {
                                        return;
                                    }
                                } else if ((abstractC1760m.f7935p & 16) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                    Z.n nVar3 = abstractC1760m.f17180B;
                                    int i5 = 0;
                                    abstractC1760m = abstractC1760m;
                                    r5 = r5;
                                    while (nVar3 != null) {
                                        if ((nVar3.f7935p & 16) != 0) {
                                            i5++;
                                            r5 = r5;
                                            if (i5 == 1) {
                                                abstractC1760m = nVar3;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new P.d(new Z.n[16]);
                                                }
                                                if (abstractC1760m != 0) {
                                                    r5.b(abstractC1760m);
                                                    abstractC1760m = 0;
                                                }
                                                r5.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f7938s;
                                        abstractC1760m = abstractC1760m;
                                        r5 = r5;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                abstractC1760m = AbstractC1753f.f(r5);
                            }
                        }
                        nVar2 = nVar2.f7938s;
                    }
                }
            }
            rVar.f17199r = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00fa, code lost:
    
        if (y0.AbstractC1753f.h(r21.a(), y0.AbstractC1753f.a(r15, r23)) > 0) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b1(y0.C1751d r18, long r19, y0.r r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.Y.b1(y0.d, long, y0.r, boolean, boolean):void");
    }

    public void c1(C1751d c1751d, long j5, r rVar, boolean z4, boolean z5) {
        Y y2 = this.f17111A;
        if (y2 != null) {
            y2.b1(c1751d, y2.U0(j5, true), rVar, z4, z5);
        }
    }

    public final void d1() {
        d0 d0Var = this.f17126R;
        if (d0Var != null) {
            d0Var.invalidate();
            return;
        }
        Y y2 = this.f17112B;
        if (y2 != null) {
            y2.d1();
        }
    }

    @Override // w0.InterfaceC1650t
    public final void e(InterfaceC1650t interfaceC1650t, float[] fArr) {
        Y p12 = p1(interfaceC1650t);
        p12.g1();
        Y T02 = T0(p12);
        g0.E.d(fArr);
        p12.s1(T02, fArr);
        r1(T02, fArr);
    }

    public final boolean e1() {
        if (this.f17126R != null && this.H <= 0.0f) {
            return true;
        }
        Y y2 = this.f17112B;
        if (y2 != null) {
            return y2.e1();
        }
        return false;
    }

    @Override // w0.InterfaceC1650t
    public final long f(long j5) {
        if (!X0().f7945z) {
            e3.d.Y("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        InterfaceC1650t g5 = AbstractC1629X.g(this);
        C1842s c1842s = (C1842s) G.a(this.f17128y);
        c1842s.D();
        return f1(g5, C0699c.g(g0.E.b(j5, c1842s.f17662c0), g5.Z(0L)));
    }

    public final long f1(InterfaceC1650t interfaceC1650t, long j5) {
        if (interfaceC1650t instanceof C1614H) {
            ((C1614H) interfaceC1650t).f16026n.f17069y.g1();
            return ((C1614H) interfaceC1650t).b(this, j5 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        Y p12 = p1(interfaceC1650t);
        p12.g1();
        Y T02 = T0(p12);
        while (p12 != T02) {
            j5 = p12.q1(j5, true);
            p12 = p12.f17112B;
            C3.l.c(p12);
        }
        return M0(T02, j5);
    }

    @Override // w0.InterfaceC1650t
    public final long g(long j5) {
        long Z4 = Z(j5);
        C1842s c1842s = (C1842s) G.a(this.f17128y);
        c1842s.D();
        return g0.E.b(Z4, c1842s.f17661b0);
    }

    public final void g1() {
        K k5 = this.f17128y.f16955J;
        int i5 = k5.f17037a.f16955J.f17039c;
        if (i5 == 3 || i5 == 4) {
            if (k5.f17054r.f17018J) {
                k5.e(true);
            } else {
                k5.d(true);
            }
        }
        if (i5 == 4) {
            I i6 = k5.f17055s;
            if (i6 == null || !i6.f17000G) {
                k5.f(true);
            } else {
                k5.g(true);
            }
        }
    }

    @Override // w0.InterfaceC1647q
    public final T0.k getLayoutDirection() {
        return this.f17128y.f16952E;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // w0.AbstractC1624S, w0.InterfaceC1615I
    public final Object h() {
        D d5 = this.f17128y;
        if (!d5.I.f(64)) {
            return null;
        }
        X0();
        Object obj = null;
        for (Z.n nVar = (m0) d5.I.f5732e; nVar != null; nVar = nVar.f7937r) {
            if ((nVar.f7935p & 64) != 0) {
                AbstractC1760m abstractC1760m = nVar;
                ?? r5 = 0;
                while (abstractC1760m != 0) {
                    if (abstractC1760m instanceof h0) {
                        obj = ((h0) abstractC1760m).u0(obj);
                    } else if ((abstractC1760m.f7935p & 64) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                        Z.n nVar2 = abstractC1760m.f17180B;
                        int i5 = 0;
                        abstractC1760m = abstractC1760m;
                        r5 = r5;
                        while (nVar2 != null) {
                            if ((nVar2.f7935p & 64) != 0) {
                                i5++;
                                r5 = r5;
                                if (i5 == 1) {
                                    abstractC1760m = nVar2;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new P.d(new Z.n[16]);
                                    }
                                    if (abstractC1760m != 0) {
                                        r5.b(abstractC1760m);
                                        abstractC1760m = 0;
                                    }
                                    r5.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f7938s;
                            abstractC1760m = abstractC1760m;
                            r5 = r5;
                        }
                        if (i5 == 1) {
                        }
                    }
                    abstractC1760m = AbstractC1753f.f(r5);
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v7, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void h1() {
        Z.n nVar;
        Z.n Z02 = Z0(Z.h(128));
        if (Z02 == null || (Z02.f7933n.f7936q & 128) == 0) {
            return;
        }
        AbstractC0472g c5 = X.t.c();
        B3.c f5 = c5 != null ? c5.f() : null;
        AbstractC0472g d5 = X.t.d(c5);
        try {
            boolean h5 = Z.h(128);
            if (h5) {
                nVar = X0();
            } else {
                nVar = X0().f7937r;
                if (nVar == null) {
                }
            }
            for (Z.n Z03 = Z0(h5); Z03 != null; Z03 = Z03.f7938s) {
                if ((Z03.f7936q & 128) == 0) {
                    break;
                }
                if ((Z03.f7935p & 128) != 0) {
                    ?? r8 = 0;
                    AbstractC1760m abstractC1760m = Z03;
                    while (abstractC1760m != 0) {
                        if (abstractC1760m instanceof InterfaceC1768v) {
                            ((InterfaceC1768v) abstractC1760m).w(this.f16036p);
                        } else if ((abstractC1760m.f7935p & 128) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                            Z.n nVar2 = abstractC1760m.f17180B;
                            int i5 = 0;
                            abstractC1760m = abstractC1760m;
                            r8 = r8;
                            while (nVar2 != null) {
                                if ((nVar2.f7935p & 128) != 0) {
                                    i5++;
                                    r8 = r8;
                                    if (i5 == 1) {
                                        abstractC1760m = nVar2;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new P.d(new Z.n[16]);
                                        }
                                        if (abstractC1760m != 0) {
                                            r8.b(abstractC1760m);
                                            abstractC1760m = 0;
                                        }
                                        r8.b(nVar2);
                                    }
                                }
                                nVar2 = nVar2.f7938s;
                                abstractC1760m = abstractC1760m;
                                r8 = r8;
                            }
                            if (i5 == 1) {
                            }
                        }
                        abstractC1760m = AbstractC1753f.f(r8);
                    }
                }
                if (Z03 == nVar) {
                    break;
                }
            }
        } finally {
            X.t.f(c5, d5, f5);
        }
    }

    @Override // w0.InterfaceC1650t
    public final InterfaceC1650t i() {
        if (X0().f7945z) {
            g1();
            return ((Y) this.f17128y.I.f5731d).f17112B;
        }
        e3.d.Y("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void i1() {
        boolean h5 = Z.h(128);
        Z.n X02 = X0();
        if (!h5 && (X02 = X02.f7937r) == null) {
            return;
        }
        for (Z.n Z02 = Z0(h5); Z02 != null && (Z02.f7936q & 128) != 0; Z02 = Z02.f7938s) {
            if ((Z02.f7935p & 128) != 0) {
                AbstractC1760m abstractC1760m = Z02;
                ?? r5 = 0;
                while (abstractC1760m != 0) {
                    if (abstractC1760m instanceof InterfaceC1768v) {
                        ((InterfaceC1768v) abstractC1760m).h0(this);
                    } else if ((abstractC1760m.f7935p & 128) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                        Z.n nVar = abstractC1760m.f17180B;
                        int i5 = 0;
                        abstractC1760m = abstractC1760m;
                        r5 = r5;
                        while (nVar != null) {
                            if ((nVar.f7935p & 128) != 0) {
                                i5++;
                                r5 = r5;
                                if (i5 == 1) {
                                    abstractC1760m = nVar;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new P.d(new Z.n[16]);
                                    }
                                    if (abstractC1760m != 0) {
                                        r5.b(abstractC1760m);
                                        abstractC1760m = 0;
                                    }
                                    r5.b(nVar);
                                }
                            }
                            nVar = nVar.f7938s;
                            abstractC1760m = abstractC1760m;
                            r5 = r5;
                        }
                        if (i5 == 1) {
                        }
                    }
                    abstractC1760m = AbstractC1753f.f(r5);
                }
            }
            if (Z02 == X02) {
                return;
            }
        }
    }

    public abstract void j1(g0.r rVar, C0839b c0839b);

    public abstract void k1(long j5, float f5, C0839b c0839b);

    public final void l1(long j5, float f5, B3.c cVar, C0839b c0839b) {
        D d5 = this.f17128y;
        if (c0839b == null) {
            if (this.f17127S != null) {
                this.f17127S = null;
                t1(null, false);
            }
            t1(cVar, false);
        } else {
            if (cVar != null) {
                e3.d.X("both ways to create layers shouldn't be used together");
                throw null;
            }
            if (this.f17127S != c0839b) {
                this.f17127S = null;
                t1(null, false);
                this.f17127S = c0839b;
            }
            if (this.f17126R == null) {
                C1842s c1842s = (C1842s) G.a(d5);
                C0093p0 c0093p0 = this.f17123O;
                C1305m c1305m = this.f17124P;
                d0 k5 = c1842s.k(c0093p0, c1305m, c0839b);
                k5.b(this.f16036p);
                k5.h(j5);
                this.f17126R = k5;
                d5.f16958M = true;
                c1305m.a();
            }
        }
        if (!T0.h.a(this.f17119K, j5)) {
            this.f17119K = j5;
            d5.f16955J.f17054r.x0();
            d0 d0Var = this.f17126R;
            if (d0Var != null) {
                d0Var.h(j5);
            } else {
                Y y2 = this.f17112B;
                if (y2 != null) {
                    y2.d1();
                }
            }
            M.J0(this);
            e0 e0Var = d5.f16973v;
            if (e0Var != null) {
                ((C1842s) e0Var).z(d5);
            }
        }
        this.f17120L = f5;
        if (this.f17061u) {
            return;
        }
        u0(new i0(G0(), this));
    }

    public final void m1(C0698b c0698b, boolean z4, boolean z5) {
        d0 d0Var = this.f17126R;
        if (d0Var != null) {
            if (this.f17114D) {
                if (z5) {
                    long W02 = W0();
                    float d5 = C0702f.d(W02) / 2.0f;
                    float b5 = C0702f.b(W02) / 2.0f;
                    long j5 = this.f16036p;
                    c0698b.a(-d5, -b5, ((int) (j5 >> 32)) + d5, ((int) (j5 & 4294967295L)) + b5);
                } else if (z4) {
                    long j6 = this.f16036p;
                    c0698b.a(0.0f, 0.0f, (int) (j6 >> 32), (int) (j6 & 4294967295L));
                }
                if (c0698b.b()) {
                    return;
                }
            }
            d0Var.g(c0698b, false);
        }
        long j7 = this.f17119K;
        float f5 = (int) (j7 >> 32);
        c0698b.f9511a += f5;
        c0698b.f9513c += f5;
        float f6 = (int) (j7 & 4294967295L);
        c0698b.f9512b += f6;
        c0698b.f9514d += f6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [Z.n] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [P.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void n1(InterfaceC1617K interfaceC1617K) {
        Y y2;
        InterfaceC1617K interfaceC1617K2 = this.I;
        if (interfaceC1617K != interfaceC1617K2) {
            this.I = interfaceC1617K;
            D d5 = this.f17128y;
            if (interfaceC1617K2 == null || interfaceC1617K.l() != interfaceC1617K2.l() || interfaceC1617K.d() != interfaceC1617K2.d()) {
                int l5 = interfaceC1617K.l();
                int d6 = interfaceC1617K.d();
                d0 d0Var = this.f17126R;
                if (d0Var != null) {
                    d0Var.b(q0.c.d(l5, d6));
                } else if (d5.F() && (y2 = this.f17112B) != null) {
                    y2.d1();
                }
                n0(q0.c.d(l5, d6));
                if (this.f17115E != null) {
                    u1(false);
                }
                boolean h5 = Z.h(4);
                Z.n X02 = X0();
                if (h5 || (X02 = X02.f7937r) != null) {
                    for (Z.n Z02 = Z0(h5); Z02 != null && (Z02.f7936q & 4) != 0; Z02 = Z02.f7938s) {
                        if ((Z02.f7935p & 4) != 0) {
                            AbstractC1760m abstractC1760m = Z02;
                            ?? r8 = 0;
                            while (abstractC1760m != 0) {
                                if (abstractC1760m instanceof InterfaceC1762o) {
                                    ((InterfaceC1762o) abstractC1760m).v0();
                                } else if ((abstractC1760m.f7935p & 4) != 0 && (abstractC1760m instanceof AbstractC1760m)) {
                                    Z.n nVar = abstractC1760m.f17180B;
                                    int i5 = 0;
                                    abstractC1760m = abstractC1760m;
                                    r8 = r8;
                                    while (nVar != null) {
                                        if ((nVar.f7935p & 4) != 0) {
                                            i5++;
                                            r8 = r8;
                                            if (i5 == 1) {
                                                abstractC1760m = nVar;
                                            } else {
                                                if (r8 == 0) {
                                                    r8 = new P.d(new Z.n[16]);
                                                }
                                                if (abstractC1760m != 0) {
                                                    r8.b(abstractC1760m);
                                                    abstractC1760m = 0;
                                                }
                                                r8.b(nVar);
                                            }
                                        }
                                        nVar = nVar.f7938s;
                                        abstractC1760m = abstractC1760m;
                                        r8 = r8;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                abstractC1760m = AbstractC1753f.f(r8);
                            }
                        }
                        if (Z02 == X02) {
                            break;
                        }
                    }
                }
                e0 e0Var = d5.f16973v;
                if (e0Var != null) {
                    ((C1842s) e0Var).z(d5);
                }
            }
            LinkedHashMap linkedHashMap = this.f17118J;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && !(!interfaceC1617K.m().isEmpty())) || C3.l.a(interfaceC1617K.m(), this.f17118J)) {
                return;
            }
            d5.f16955J.f17054r.f17017G.g();
            LinkedHashMap linkedHashMap2 = this.f17118J;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f17118J = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(interfaceC1617K.m());
        }
    }

    @Override // w0.InterfaceC1650t
    public final long o(InterfaceC1650t interfaceC1650t, long j5) {
        return f1(interfaceC1650t, j5);
    }

    public final void o1(Z.n nVar, C1751d c1751d, long j5, r rVar, boolean z4, boolean z5, float f5) {
        if (nVar == null) {
            c1(c1751d, j5, rVar, z4, z5);
            return;
        }
        if (!c1751d.c(nVar)) {
            o1(AbstractC1753f.e(nVar, c1751d.b()), c1751d, j5, rVar, z4, z5, f5);
            return;
        }
        X x4 = new X(this, nVar, c1751d, j5, rVar, z4, z5, f5, 1);
        if (rVar.f17197p == AbstractC1307o.V(rVar)) {
            rVar.d(nVar, f5, z5, x4);
            if (rVar.f17197p + 1 == AbstractC1307o.V(rVar)) {
                rVar.e();
                return;
            }
            return;
        }
        long a5 = rVar.a();
        int i5 = rVar.f17197p;
        rVar.f17197p = AbstractC1307o.V(rVar);
        rVar.d(nVar, f5, z5, x4);
        if (rVar.f17197p + 1 < AbstractC1307o.V(rVar) && AbstractC1753f.h(a5, rVar.a()) > 0) {
            int i6 = rVar.f17197p + 1;
            int i7 = i5 + 1;
            Object[] objArr = rVar.f17195n;
            AbstractC1304l.I(i7, i6, rVar.f17198q, objArr, objArr);
            long[] jArr = rVar.f17196o;
            int i8 = rVar.f17198q;
            C3.l.f(jArr, "<this>");
            System.arraycopy(jArr, i6, jArr, i7, i8 - i6);
            rVar.f17197p = ((rVar.f17198q + i5) - rVar.f17197p) - 1;
        }
        rVar.e();
        rVar.f17197p = i5;
    }

    public final long q1(long j5, boolean z4) {
        d0 d0Var = this.f17126R;
        if (d0Var != null) {
            j5 = d0Var.a(j5, false);
        }
        if (!z4 && this.f17059s) {
            return j5;
        }
        long j6 = this.f17119K;
        return e3.d.r(C0699c.d(j5) + ((int) (j6 >> 32)), C0699c.e(j5) + ((int) (j6 & 4294967295L)));
    }

    @Override // T0.b
    public final float r() {
        return this.f17128y.f16951D.r();
    }

    public final void r1(Y y2, float[] fArr) {
        if (C3.l.a(y2, this)) {
            return;
        }
        Y y4 = this.f17112B;
        C3.l.c(y4);
        y4.r1(y2, fArr);
        if (!T0.h.a(this.f17119K, 0L)) {
            float[] fArr2 = f17108V;
            g0.E.d(fArr2);
            long j5 = this.f17119K;
            g0.E.i(fArr2, -((int) (j5 >> 32)), -((int) (j5 & 4294967295L)));
            g0.E.g(fArr, fArr2);
        }
        d0 d0Var = this.f17126R;
        if (d0Var != null) {
            d0Var.e(fArr);
        }
    }

    public final void s1(Y y2, float[] fArr) {
        Y y4 = this;
        while (!y4.equals(y2)) {
            d0 d0Var = y4.f17126R;
            if (d0Var != null) {
                d0Var.c(fArr);
            }
            if (!T0.h.a(y4.f17119K, 0L)) {
                float[] fArr2 = f17108V;
                g0.E.d(fArr2);
                g0.E.i(fArr2, (int) (r1 >> 32), (int) (r1 & 4294967295L));
                g0.E.g(fArr, fArr2);
            }
            y4 = y4.f17112B;
            C3.l.c(y4);
        }
    }

    public final void t1(B3.c cVar, boolean z4) {
        e0 e0Var;
        if (!(cVar == null || this.f17127S == null)) {
            e3.d.X("layerBlock can't be provided when explicitLayer is provided");
            throw null;
        }
        D d5 = this.f17128y;
        boolean z5 = (!z4 && this.f17115E == cVar && C3.l.a(this.f17116F, d5.f16951D) && this.f17117G == d5.f16952E) ? false : true;
        this.f17116F = d5.f16951D;
        this.f17117G = d5.f16952E;
        boolean E4 = d5.E();
        C1305m c1305m = this.f17124P;
        if (!E4 || cVar == null) {
            this.f17115E = null;
            d0 d0Var = this.f17126R;
            if (d0Var != null) {
                d0Var.f();
                d5.f16958M = true;
                c1305m.a();
                if (X0().f7945z && (e0Var = d5.f16973v) != null) {
                    ((C1842s) e0Var).z(d5);
                }
            }
            this.f17126R = null;
            this.f17125Q = false;
            return;
        }
        this.f17115E = cVar;
        if (this.f17126R != null) {
            if (z5) {
                u1(true);
                return;
            }
            return;
        }
        d0 k5 = ((C1842s) G.a(d5)).k(this.f17123O, c1305m, null);
        k5.b(this.f16036p);
        k5.h(this.f17119K);
        this.f17126R = k5;
        u1(true);
        d5.f16958M = true;
        c1305m.a();
    }

    public final void u1(boolean z4) {
        e0 e0Var;
        if (this.f17127S != null) {
            return;
        }
        d0 d0Var = this.f17126R;
        if (d0Var == null) {
            if (this.f17115E == null) {
                return;
            }
            e3.d.Y("null layer with a non-null layerBlock");
            throw null;
        }
        B3.c cVar = this.f17115E;
        if (cVar == null) {
            e3.d.Z("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        g0.O o5 = f17106T;
        o5.i(1.0f);
        o5.k(1.0f);
        o5.b(1.0f);
        if (o5.f9616r != 0.0f) {
            o5.f9612n |= 8;
            o5.f9616r = 0.0f;
        }
        o5.v(0.0f);
        o5.m(0.0f);
        long j5 = g0.B.f9583a;
        o5.c(j5);
        o5.o(j5);
        if (o5.f9621w != 0.0f) {
            o5.f9612n |= 256;
            o5.f9621w = 0.0f;
        }
        if (o5.f9622x != 0.0f) {
            o5.f9612n |= 512;
            o5.f9622x = 0.0f;
        }
        o5.h(0.0f);
        if (o5.f9624z != 8.0f) {
            o5.f9612n |= 2048;
            o5.f9624z = 8.0f;
        }
        o5.q(g0.X.f9651b);
        o5.n(g0.L.f9599a);
        o5.e(false);
        o5.g(null);
        o5.f(0);
        o5.f9609E = 9205357640488583168L;
        o5.I = null;
        o5.f9612n = 0;
        D d5 = this.f17128y;
        o5.f9610F = d5.f16951D;
        o5.f9611G = d5.f16952E;
        o5.f9609E = q0.c.U(this.f16036p);
        ((C1842s) G.a(d5)).getSnapshotObserver().a(this, C1752e.f17144s, new C1305m(15, cVar));
        C1767u c1767u = this.f17122N;
        if (c1767u == null) {
            c1767u = new C1767u();
            this.f17122N = c1767u;
        }
        c1767u.f17203a = o5.f9613o;
        c1767u.f17204b = o5.f9614p;
        c1767u.f17205c = o5.f9616r;
        c1767u.f17206d = o5.f9617s;
        c1767u.f17207e = o5.f9621w;
        c1767u.f17208f = o5.f9622x;
        c1767u.f17209g = o5.f9623y;
        c1767u.f17210h = o5.f9624z;
        c1767u.f17211i = o5.f9605A;
        d0Var.j(o5);
        this.f17114D = o5.f9607C;
        this.H = o5.f9615q;
        if (!z4 || (e0Var = d5.f16973v) == null) {
            return;
        }
        ((C1842s) e0Var).z(d5);
    }

    @Override // y0.M
    public final M x0() {
        return this.f17111A;
    }
}
