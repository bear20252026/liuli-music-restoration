package y0;

import g0.C0743u;
import j0.C0839b;
import j3.C0853D;
import w0.AbstractC1624S;
import w0.C1646p;
import w0.InterfaceC1616J;
import z0.C1842s;

/* renamed from: y0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1766t extends Y {

    /* renamed from: a0, reason: collision with root package name */
    public static final x1.q f17200a0;

    /* renamed from: Y, reason: collision with root package name */
    public final m0 f17201Y;

    /* renamed from: Z, reason: collision with root package name */
    public N f17202Z;

    static {
        x1.q g5 = g0.L.g();
        int i5 = C0743u.f9688h;
        g5.j(C0743u.f9684d);
        g5.r(1.0f);
        g5.s(1);
        f17200a0 = g5;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y0.m0, Z.n] */
    public C1766t(D d5) {
        super(d5);
        ?? nVar = new Z.n();
        nVar.f7936q = 0;
        this.f17201Y = nVar;
        nVar.f7940u = this;
        this.f17202Z = d5.f16967p != null ? new N(this) : null;
    }

    @Override // y0.Y
    public final void S0() {
        if (this.f17202Z == null) {
            this.f17202Z = new N(this);
        }
    }

    @Override // y0.Y
    public final N V0() {
        return this.f17202Z;
    }

    @Override // y0.Y
    public final Z.n X0() {
        return this.f17201Y;
    }

    @Override // w0.InterfaceC1615I
    public final int a0(int i5) {
        C0853D r5 = this.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.g((Y) d5.I.f5731d, d5.m(), i5);
    }

    @Override // w0.InterfaceC1615I
    public final AbstractC1624S b(long j5) {
        p0(j5);
        D d5 = this.f17128y;
        P.d v4 = d5.v();
        int i5 = v4.f6367p;
        if (i5 > 0) {
            Object[] objArr = v4.f6365n;
            int i6 = 0;
            do {
                ((D) objArr[i6]).f16955J.f17054r.f17034x = 3;
                i6++;
            } while (i6 < i5);
        }
        n1(d5.f16949B.b(this, d5.m(), j5));
        h1();
        return this;
    }

    @Override // w0.InterfaceC1615I
    public final int c(int i5) {
        C0853D r5 = this.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.a((Y) d5.I.f5731d, d5.m(), i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // y0.Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1(y0.C1751d r18, long r19, y0.r r21, boolean r22, boolean r23) {
        /*
            r17 = this;
            r0 = r17
            r8 = r19
            r10 = r21
            y0.D r1 = r0.f17128y
            r11 = r18
            boolean r2 = r11.d(r1)
            r12 = 1
            r3 = 0
            if (r2 == 0) goto L44
            boolean r2 = e3.d.O(r19)
            if (r2 != 0) goto L19
            goto L28
        L19:
            y0.d0 r2 = r0.f17126R
            if (r2 == 0) goto L41
            boolean r4 = r0.f17114D
            if (r4 == 0) goto L41
            boolean r2 = r2.k(r8)
            if (r2 == 0) goto L28
            goto L41
        L28:
            if (r22 == 0) goto L44
            long r4 = r17.W0()
            float r2 = r0.O0(r8, r4)
            boolean r4 = java.lang.Float.isInfinite(r2)
            if (r4 != 0) goto L44
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L44
            r13 = r3
        L3f:
            r3 = r12
            goto L46
        L41:
            r13 = r23
            goto L3f
        L44:
            r13 = r23
        L46:
            if (r3 == 0) goto L98
            int r14 = r10.f17197p
            P.d r1 = r1.u()
            int r2 = r1.f6367p
            if (r2 <= 0) goto L96
            int r2 = r2 - r12
            java.lang.Object[] r15 = r1.f6365n
            r16 = r2
        L57:
            r1 = r15[r16]
            r2 = r1
            y0.D r2 = (y0.D) r2
            boolean r1 = r2.F()
            if (r1 == 0) goto L92
            r1 = r18
            r3 = r19
            r5 = r21
            r6 = r22
            r7 = r13
            r1.a(r2, r3, r5, r6, r7)
            long r1 = r21.a()
            r3 = 32
            long r3 = r1 >> r3
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L92
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            if (r1 == 0) goto L92
            boolean r1 = r10.f17199r
            if (r1 == 0) goto L96
            int r1 = r10.f17198q
            int r1 = r1 - r12
            r10.f17197p = r1
        L92:
            int r16 = r16 + (-1)
            if (r16 >= 0) goto L57
        L96:
            r10.f17197p = r14
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.C1766t.c1(y0.d, long, y0.r, boolean, boolean):void");
    }

    @Override // w0.InterfaceC1615I
    public final int e0(int i5) {
        C0853D r5 = this.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.d((Y) d5.I.f5731d, d5.m(), i5);
    }

    @Override // w0.InterfaceC1615I
    public final int g0(int i5) {
        C0853D r5 = this.f17128y.r();
        InterfaceC1616J x4 = r5.x();
        D d5 = (D) r5.f10393n;
        return x4.h((Y) d5.I.f5731d, d5.m(), i5);
    }

    @Override // y0.Y
    public final void j1(g0.r rVar, C0839b c0839b) {
        D d5 = this.f17128y;
        e0 a5 = G.a(d5);
        P.d u4 = d5.u();
        int i5 = u4.f6367p;
        if (i5 > 0) {
            Object[] objArr = u4.f6365n;
            int i6 = 0;
            do {
                D d6 = (D) objArr[i6];
                if (d6.F()) {
                    d6.j(rVar, c0839b);
                }
                i6++;
            } while (i6 < i5);
        }
        if (((C1842s) a5).getShowLayoutBounds()) {
            Q0(rVar, f17200a0);
        }
    }

    @Override // w0.AbstractC1624S
    public final void k0(long j5, float f5, B3.c cVar) {
        if (this.f17129z) {
            N V0 = V0();
            C3.l.c(V0);
            l1(V0.f17070z, f5, cVar, null);
        } else {
            l1(j5, f5, cVar, null);
        }
        if (this.f17060t) {
            return;
        }
        i1();
        this.f17128y.f16955J.f17054r.E0();
    }

    @Override // y0.Y
    public final void k1(long j5, float f5, C0839b c0839b) {
        if (this.f17129z) {
            N V0 = V0();
            C3.l.c(V0);
            l1(V0.f17070z, f5, null, c0839b);
        } else {
            l1(j5, f5, null, c0839b);
        }
        if (this.f17060t) {
            return;
        }
        i1();
        this.f17128y.f16955J.f17054r.E0();
    }

    @Override // y0.M
    public final int q0(C1646p c1646p) {
        N n5 = this.f17202Z;
        if (n5 != null) {
            return n5.q0(c1646p);
        }
        J j5 = this.f17128y.f16955J.f17054r;
        K k5 = j5.f17028T;
        int i5 = k5.f17039c;
        E e5 = j5.f17017G;
        if (i5 == 1) {
            e5.f16983f = true;
            if (e5.f16979b) {
                k5.f17041e = true;
                k5.f17042f = true;
            }
        } else {
            e5.f16984g = true;
        }
        j5.n().f17061u = true;
        j5.v();
        j5.n().f17061u = false;
        Integer num = (Integer) e5.f16986i.get(c1646p);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
