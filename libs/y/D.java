package y;

import K1.C0307m;
import N.C0346d;
import N.C0349e0;
import N.C0351f0;
import N.C0357i0;
import N.InterfaceC0341a0;
import N.V;
import X.AbstractC0472g;
import f0.C0699c;
import h1.C0792h;
import java.util.List;
import p3.AbstractC1306n;
import q.n0;
import r.C1370d;
import s.C1415b;
import s.EnumC1418c0;
import s.InterfaceC1461y0;
import s3.InterfaceC1488d;
import x.C1682C;
import x.C1684E;
import x.C1687H;
import x.C1696Q;
import x.C1702c;
import x.C1705f;
import x.InterfaceC1686G;
import x.InterfaceC1697S;

/* loaded from: classes.dex */
public abstract class D implements InterfaceC1461y0 {

    /* renamed from: A, reason: collision with root package name */
    public final InterfaceC0341a0 f16787A;

    /* renamed from: B, reason: collision with root package name */
    public final InterfaceC0341a0 f16788B;

    /* renamed from: C, reason: collision with root package name */
    public final C0357i0 f16789C;

    /* renamed from: D, reason: collision with root package name */
    public final C0357i0 f16790D;

    /* renamed from: E, reason: collision with root package name */
    public final C0357i0 f16791E;

    /* renamed from: F, reason: collision with root package name */
    public final C0357i0 f16792F;

    /* renamed from: a, reason: collision with root package name */
    public final C0357i0 f16793a;

    /* renamed from: b, reason: collision with root package name */
    public final C0792h f16794b;

    /* renamed from: c, reason: collision with root package name */
    public final C0307m f16795c;

    /* renamed from: d, reason: collision with root package name */
    public int f16796d;

    /* renamed from: e, reason: collision with root package name */
    public int f16797e;

    /* renamed from: f, reason: collision with root package name */
    public long f16798f;

    /* renamed from: g, reason: collision with root package name */
    public long f16799g;

    /* renamed from: h, reason: collision with root package name */
    public float f16800h;

    /* renamed from: i, reason: collision with root package name */
    public float f16801i;

    /* renamed from: j, reason: collision with root package name */
    public final s.r f16802j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f16803k;

    /* renamed from: l, reason: collision with root package name */
    public int f16804l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1686G f16805m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16806n;

    /* renamed from: o, reason: collision with root package name */
    public final C0357i0 f16807o;

    /* renamed from: p, reason: collision with root package name */
    public T0.b f16808p;

    /* renamed from: q, reason: collision with root package name */
    public final u.l f16809q;

    /* renamed from: r, reason: collision with root package name */
    public final C0351f0 f16810r;

    /* renamed from: s, reason: collision with root package name */
    public final C0351f0 f16811s;

    /* renamed from: t, reason: collision with root package name */
    public final C1687H f16812t;

    /* renamed from: u, reason: collision with root package name */
    public final C1415b f16813u;

    /* renamed from: v, reason: collision with root package name */
    public final C1702c f16814v;

    /* renamed from: w, reason: collision with root package name */
    public final C0357i0 f16815w;

    /* renamed from: x, reason: collision with root package name */
    public final w.s f16816x;

    /* renamed from: y, reason: collision with root package name */
    public long f16817y;

    /* renamed from: z, reason: collision with root package name */
    public final C1684E f16818z;

    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object, x.c] */
    public D(float f5, int i5) {
        double d5 = f5;
        if (-0.5d > d5 || d5 > 0.5d) {
            throw new IllegalArgumentException(("currentPageOffsetFraction " + f5 + " is not within the range -0.5 to 0.5").toString());
        }
        C0699c c0699c = new C0699c(0L);
        V v4 = V.f5595s;
        this.f16793a = C0346d.Q(c0699c, v4);
        this.f16794b = new C0792h(15, this);
        this.f16795c = new C0307m(i5, f5, this);
        this.f16796d = i5;
        this.f16798f = Long.MAX_VALUE;
        this.f16802j = new s.r(new C1370d(7, this));
        this.f16803k = true;
        this.f16804l = -1;
        this.f16807o = C0346d.Q(I.f16830b, V.f5592p);
        this.f16808p = I.f16831c;
        this.f16809q = new u.l();
        this.f16810r = C0346d.O(-1);
        this.f16811s = C0346d.O(i5);
        C0346d.G(new C1741f(this, 2), v4);
        C0346d.G(new C1741f(this, 3), v4);
        this.f16812t = new C1687H(null, null);
        this.f16813u = new C1415b(2);
        this.f16814v = new Object();
        this.f16815w = C0346d.Q(null, v4);
        this.f16816x = new w.s(this, 1);
        this.f16817y = J2.a.t(0, 0, 15);
        this.f16818z = new C1684E();
        this.f16787A = e4.l.t();
        this.f16788B = e4.l.t();
        Boolean bool = Boolean.FALSE;
        this.f16789C = C0346d.Q(bool, v4);
        this.f16790D = C0346d.Q(bool, v4);
        this.f16791E = C0346d.Q(bool, v4);
        this.f16792F = C0346d.Q(bool, v4);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object r(y.D r6, q.n0 r7, B3.e r8, s3.InterfaceC1488d r9) {
        /*
            boolean r0 = r9 instanceof y.C1735B
            if (r0 == 0) goto L13
            r0 = r9
            y.B r0 = (y.C1735B) r0
            int r1 = r0.f16782s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16782s = r1
            goto L18
        L13:
            y.B r0 = new y.B
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f16780q
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f16782s
            o3.z r3 = o3.z.f13166a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L36
            if (r2 != r4) goto L2e
            y.D r6 = r0.f16777n
            e3.d.a0(r9)
            goto L7b
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            B3.e r8 = r0.f16779p
            q.n0 r7 = r0.f16778o
            y.D r6 = r0.f16777n
            e3.d.a0(r9)
            goto L58
        L40:
            e3.d.a0(r9)
            r0.f16777n = r6
            r0.f16778o = r7
            r0.f16779p = r8
            r0.f16782s = r5
            x.c r9 = r6.f16814v
            java.lang.Object r9 = r9.j(r0)
            if (r9 != r1) goto L54
            goto L55
        L54:
            r9 = r3
        L55:
            if (r9 != r1) goto L58
            return r1
        L58:
            s.r r9 = r6.f16802j
            boolean r9 = r9.b()
            if (r9 != 0) goto L69
            int r9 = r6.j()
            N.f0 r2 = r6.f16811s
            r2.k(r9)
        L69:
            r0.f16777n = r6
            r9 = 0
            r0.f16778o = r9
            r0.f16779p = r9
            r0.f16782s = r4
            s.r r9 = r6.f16802j
            java.lang.Object r7 = r9.d(r7, r8, r0)
            if (r7 != r1) goto L7b
            return r1
        L7b:
            N.f0 r6 = r6.f16810r
            r7 = -1
            r6.k(r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y.D.r(y.D, q.n0, B3.e, s3.d):java.lang.Object");
    }

    @Override // s.InterfaceC1461y0
    public final boolean a() {
        return ((Boolean) this.f16790D.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final boolean b() {
        return this.f16802j.b();
    }

    @Override // s.InterfaceC1461y0
    public final boolean c() {
        return ((Boolean) this.f16789C.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final Object d(n0 n0Var, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        return r(this, n0Var, eVar, interfaceC1488d);
    }

    @Override // s.InterfaceC1461y0
    public final float e(float f5) {
        return this.f16802j.e(f5);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r18, float r19, p.InterfaceC1260l r20, s3.InterfaceC1488d r21) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y.D.f(int, float, p.l, s3.d):java.lang.Object");
    }

    public final void h(x xVar, boolean z4) {
        C0307m c0307m = this.f16795c;
        boolean z5 = true;
        if (z4) {
            ((C0349e0) c0307m.f4579d).k(xVar.f16933l);
        } else {
            c0307m.getClass();
            C1745j c1745j = xVar.f16932k;
            c0307m.f4580e = c1745j != null ? c1745j.f16878e : null;
            boolean z6 = c0307m.f4576a;
            List list = xVar.f16922a;
            if (z6 || (!list.isEmpty())) {
                c0307m.f4576a = true;
                int i5 = c1745j != null ? c1745j.f16874a : 0;
                float f5 = xVar.f16933l;
                ((C0351f0) c0307m.f4578c).k(i5);
                ((C1682C) c0307m.f4581f).a(i5);
                ((C0349e0) c0307m.f4579d).k(f5);
            }
            if (this.f16804l != -1 && (!list.isEmpty())) {
                boolean z7 = this.f16806n;
                int i6 = xVar.f16930i;
                if (this.f16804l != (z7 ? ((C1745j) AbstractC1306n.t0(list)).f16874a + i6 + 1 : (((C1745j) AbstractC1306n.m0(list)).f16874a - i6) - 1)) {
                    this.f16804l = -1;
                    InterfaceC1686G interfaceC1686G = this.f16805m;
                    if (interfaceC1686G != null) {
                        interfaceC1686G.cancel();
                    }
                    this.f16805m = null;
                }
            }
        }
        this.f16807o.setValue(xVar);
        this.f16789C.setValue(Boolean.valueOf(xVar.f16935n));
        C1745j c1745j2 = xVar.f16931j;
        if ((c1745j2 != null ? c1745j2.f16874a : 0) == 0 && xVar.f16934m == 0) {
            z5 = false;
        }
        this.f16790D.setValue(Boolean.valueOf(z5));
        if (c1745j2 != null) {
            this.f16796d = c1745j2.f16874a;
        }
        this.f16797e = xVar.f16934m;
        AbstractC0472g c5 = X.t.c();
        B3.c f6 = c5 != null ? c5.f() : null;
        AbstractC0472g d5 = X.t.d(c5);
        try {
            if (Math.abs(this.f16801i) > 0.5f && this.f16803k && p(this.f16801i)) {
                q(this.f16801i, xVar);
            }
            X.t.f(c5, d5, f6);
            this.f16798f = I.a(xVar, l());
            l();
            EnumC1418c0 enumC1418c0 = EnumC1418c0.f14419o;
            EnumC1418c0 enumC1418c02 = xVar.f16926e;
            long a5 = xVar.a();
            int i7 = (int) (enumC1418c02 == enumC1418c0 ? a5 >> 32 : a5 & 4294967295L);
            xVar.f16936o.getClass();
            this.f16799g = m4.d.q(0, 0, i7);
        } catch (Throwable th) {
            X.t.f(c5, d5, f6);
            throw th;
        }
    }

    public final int i(int i5) {
        if (l() > 0) {
            return m4.d.q(i5, 0, l() - 1);
        }
        return 0;
    }

    public final int j() {
        return ((C0351f0) this.f16795c.f4578c).j();
    }

    public final x k() {
        return (x) this.f16807o.getValue();
    }

    public abstract int l();

    public final int m() {
        return ((x) this.f16807o.getValue()).f16923b;
    }

    public final int n() {
        return ((x) this.f16807o.getValue()).f16924c + m();
    }

    public final long o() {
        return ((C0699c) this.f16793a.getValue()).f9515a;
    }

    public final boolean p(float f5) {
        if (k().f16926e != EnumC1418c0.f14418n ? Math.signum(f5) != Math.signum(-C0699c.d(o())) : Math.signum(f5) != Math.signum(-C0699c.e(o()))) {
            if (((int) C0699c.d(o())) != 0 || ((int) C0699c.e(o())) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(float f5, x xVar) {
        InterfaceC1686G interfaceC1686G;
        InterfaceC1686G interfaceC1686G2;
        C1705f c1705f;
        InterfaceC1686G interfaceC1686G3;
        if (this.f16803k) {
            List list = xVar.f16922a;
            if (!list.isEmpty()) {
                boolean z4 = f5 > 0.0f;
                int i5 = xVar.f16930i;
                int i6 = z4 ? ((C1745j) AbstractC1306n.t0(list)).f16874a + i5 + 1 : (((C1745j) AbstractC1306n.m0(list)).f16874a - i5) - 1;
                if (i6 < 0 || i6 >= l()) {
                    return;
                }
                if (i6 != this.f16804l) {
                    if (this.f16806n != z4 && (interfaceC1686G3 = this.f16805m) != null) {
                        interfaceC1686G3.cancel();
                    }
                    this.f16806n = z4;
                    this.f16804l = i6;
                    long j5 = this.f16817y;
                    C1687H c1687h = this.f16812t;
                    B2.C c5 = c1687h.f16540d;
                    if (c5 != null) {
                        C1696Q c1696q = new C1696Q(c5, i6, j5, c1687h.f16539c);
                        ((InterfaceC1697S) c5.f452q).e(c1696q);
                        c1705f = c1696q;
                    } else {
                        c1705f = C1705f.f16589n;
                    }
                    this.f16805m = c1705f;
                }
                if (z4) {
                    if ((((C1745j) AbstractC1306n.t0(list)).f16886m + (xVar.f16923b + xVar.f16924c)) - xVar.f16928g >= f5 || (interfaceC1686G2 = this.f16805m) == null) {
                        return;
                    }
                    interfaceC1686G2.a();
                    return;
                }
                if (xVar.f16927f - ((C1745j) AbstractC1306n.m0(list)).f16886m >= (-f5) || (interfaceC1686G = this.f16805m) == null) {
                    return;
                }
                interfaceC1686G.a();
            }
        }
    }
}
