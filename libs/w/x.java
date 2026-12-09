package w;

import B2.C;
import J.E;
import N.C0346d;
import N.C0351f0;
import N.C0357i0;
import N.InterfaceC0341a0;
import N.V;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import X.AbstractC0472g;
import java.util.List;
import p.AbstractC1244d;
import p.C0;
import p.C1262m;
import p.C1263n;
import p3.AbstractC1306n;
import q.n0;
import r.C1370d;
import s.C1415b;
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
import y0.D;

/* loaded from: classes.dex */
public final class x implements InterfaceC1461y0 {

    /* renamed from: x, reason: collision with root package name */
    public static final E.v f15969x = J2.a.j0(r.f15953o, o.f15916q);

    /* renamed from: a, reason: collision with root package name */
    public final C1594a f15970a = new C1594a(2);

    /* renamed from: b, reason: collision with root package name */
    public boolean f15971b;

    /* renamed from: c, reason: collision with root package name */
    public p f15972c;

    /* renamed from: d, reason: collision with root package name */
    public final E f15973d;

    /* renamed from: e, reason: collision with root package name */
    public final C1599f f15974e;

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f15975f;

    /* renamed from: g, reason: collision with root package name */
    public final u.l f15976g;

    /* renamed from: h, reason: collision with root package name */
    public float f15977h;

    /* renamed from: i, reason: collision with root package name */
    public final s.r f15978i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f15979j;

    /* renamed from: k, reason: collision with root package name */
    public D f15980k;

    /* renamed from: l, reason: collision with root package name */
    public final s f15981l;

    /* renamed from: m, reason: collision with root package name */
    public final C1702c f15982m;

    /* renamed from: n, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.a f15983n;

    /* renamed from: o, reason: collision with root package name */
    public final C1415b f15984o;

    /* renamed from: p, reason: collision with root package name */
    public final C1687H f15985p;

    /* renamed from: q, reason: collision with root package name */
    public final C1599f f15986q;

    /* renamed from: r, reason: collision with root package name */
    public final C1684E f15987r;

    /* renamed from: s, reason: collision with root package name */
    public final InterfaceC0341a0 f15988s;

    /* renamed from: t, reason: collision with root package name */
    public final C0357i0 f15989t;

    /* renamed from: u, reason: collision with root package name */
    public final C0357i0 f15990u;

    /* renamed from: v, reason: collision with root package name */
    public final InterfaceC0341a0 f15991v;

    /* renamed from: w, reason: collision with root package name */
    public C1262m f15992w;

    /* JADX WARN: Type inference failed for: r0v1, types: [J.E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, x.c] */
    public x(int i5, int i6) {
        ?? obj = new Object();
        obj.f3253b = C0346d.O(i5);
        obj.f3254c = C0346d.O(i6);
        obj.f3256e = new C1682C(i5);
        this.f15973d = obj;
        this.f15974e = new C1599f(this);
        this.f15975f = C0346d.Q(AbstractC1593A.f15827b, V.f5592p);
        this.f15976g = new u.l();
        this.f15978i = new s.r(new C1370d(4, this));
        this.f15979j = true;
        this.f15981l = new s(this, 0);
        this.f15982m = new Object();
        this.f15983n = new androidx.compose.foundation.lazy.layout.a();
        this.f15984o = new C1415b(2);
        this.f15985p = new C1687H(null, new X.r(i5, 2, this));
        this.f15986q = new C1599f(this);
        this.f15987r = new C1684E();
        this.f15988s = e4.l.t();
        Boolean bool = Boolean.FALSE;
        V v4 = V.f5595s;
        this.f15989t = C0346d.Q(bool, v4);
        this.f15990u = C0346d.Q(bool, v4);
        this.f15991v = e4.l.t();
        this.f15992w = new C1262m(C0.f13182a, Float.valueOf(0.0f), new C1263n(0.0f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static Object i(x xVar, int i5, InterfaceC1488d interfaceC1488d) {
        xVar.getClass();
        Object d5 = xVar.d(n0.f13843n, new u(xVar, i5, 0, null), interfaceC1488d);
        return d5 == t3.a.f14864n ? d5 : o3.z.f13166a;
    }

    @Override // s.InterfaceC1461y0
    public final boolean a() {
        return ((Boolean) this.f15990u.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final boolean b() {
        return this.f15978i.b();
    }

    @Override // s.InterfaceC1461y0
    public final boolean c() {
        return ((Boolean) this.f15989t.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // s.InterfaceC1461y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(q.n0 r6, B3.e r7, s3.InterfaceC1488d r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof w.t
            if (r0 == 0) goto L13
            r0 = r8
            w.t r0 = (w.t) r0
            int r1 = r0.f15961s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15961s = r1
            goto L18
        L13:
            w.t r0 = new w.t
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f15959q
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f15961s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            e3.d.a0(r8)
            goto L63
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            B3.e r7 = r0.f15958p
            q.n0 r6 = r0.f15957o
            w.x r2 = r0.f15956n
            e3.d.a0(r8)
            goto L51
        L3c:
            e3.d.a0(r8)
            r0.f15956n = r5
            r0.f15957o = r6
            r0.f15958p = r7
            r0.f15961s = r4
            x.c r8 = r5.f15982m
            java.lang.Object r8 = r8.j(r0)
            if (r8 != r1) goto L50
            return r1
        L50:
            r2 = r5
        L51:
            s.r r8 = r2.f15978i
            r2 = 0
            r0.f15956n = r2
            r0.f15957o = r2
            r0.f15958p = r2
            r0.f15961s = r3
            java.lang.Object r6 = r8.d(r6, r7, r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            o3.z r6 = o3.z.f13166a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: w.x.d(q.n0, B3.e, s3.d):java.lang.Object");
    }

    @Override // s.InterfaceC1461y0
    public final float e(float f5) {
        return this.f15978i.e(f5);
    }

    public final void f(p pVar, boolean z4, boolean z5) {
        if (!z4 && this.f15971b) {
            this.f15972c = pVar;
            return;
        }
        if (z4) {
            this.f15971b = true;
        }
        q qVar = pVar.f15918a;
        this.f15990u.setValue(Boolean.valueOf(((qVar != null ? qVar.f15935a : 0) == 0 && pVar.f15919b == 0) ? false : true));
        this.f15989t.setValue(Boolean.valueOf(pVar.f15920c));
        this.f15977h -= pVar.f15921d;
        this.f15975f.setValue(pVar);
        E e5 = this.f15973d;
        if (z5) {
            int i5 = pVar.f15919b;
            if (i5 < 0.0f) {
                e5.getClass();
                throw new IllegalStateException(("scrollOffset should be non-negative (" + i5 + ')').toString());
            }
            ((C0351f0) e5.f3254c).k(i5);
        } else {
            e5.getClass();
            e5.f3255d = qVar != null ? qVar.f15944j : null;
            if (e5.f3252a || pVar.f15930m > 0) {
                e5.f3252a = true;
                int i6 = pVar.f15919b;
                if (i6 < 0.0f) {
                    throw new IllegalStateException(("scrollOffset should be non-negative (" + i6 + ')').toString());
                }
                e5.g(qVar != null ? qVar.f15935a : 0, i6);
            }
            if (this.f15979j) {
                C1594a c1594a = this.f15970a;
                if (c1594a.f15829b != -1) {
                    List list = pVar.f15927j;
                    if (!list.isEmpty()) {
                        if (c1594a.f15829b != (c1594a.f15831d ? ((q) AbstractC1306n.t0(list)).f15935a + 1 : ((q) AbstractC1306n.m0(list)).f15935a - 1)) {
                            c1594a.f15829b = -1;
                            InterfaceC1686G interfaceC1686G = c1594a.f15830c;
                            if (interfaceC1686G != null) {
                                interfaceC1686G.cancel();
                            }
                            c1594a.f15830c = null;
                        }
                    }
                }
            }
        }
        if (z4) {
            float B4 = pVar.f15925h.B(AbstractC1593A.f15826a);
            float f5 = pVar.f15922e;
            if (f5 <= B4) {
                return;
            }
            AbstractC0472g c5 = X.t.c();
            B3.c f6 = c5 != null ? c5.f() : null;
            AbstractC0472g d5 = X.t.d(c5);
            try {
                float floatValue = ((Number) this.f15992w.f13428o.getValue()).floatValue();
                C1262m c1262m = this.f15992w;
                boolean z6 = c1262m.f13432s;
                InterfaceC0417w interfaceC0417w = pVar.f15924g;
                if (z6) {
                    this.f15992w = AbstractC1244d.l(c1262m, floatValue - f5, 0.0f, 30);
                    AbstractC0419y.s(interfaceC0417w, null, null, new v(this, null), 3);
                } else {
                    this.f15992w = new C1262m(C0.f13182a, Float.valueOf(-f5), null, 60);
                    AbstractC0419y.s(interfaceC0417w, null, null, new w(this, null), 3);
                }
                X.t.f(c5, d5, f6);
            } catch (Throwable th) {
                X.t.f(c5, d5, f6);
                throw th;
            }
        }
    }

    public final p g() {
        return (p) this.f15975f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(float f5, p pVar) {
        InterfaceC1686G interfaceC1686G;
        InterfaceC1686G interfaceC1686G2;
        C1705f c1705f;
        InterfaceC1686G interfaceC1686G3;
        if (this.f15979j) {
            C1594a c1594a = this.f15970a;
            c1594a.getClass();
            if (!pVar.f15927j.isEmpty()) {
                boolean z4 = f5 < 0.0f;
                List list = pVar.f15927j;
                int i5 = z4 ? ((q) AbstractC1306n.t0(list)).f15935a + 1 : ((q) AbstractC1306n.m0(list)).f15935a - 1;
                if (i5 < 0 || i5 >= pVar.f15930m) {
                    return;
                }
                if (i5 != c1594a.f15829b) {
                    if (c1594a.f15831d != z4 && (interfaceC1686G3 = c1594a.f15830c) != null) {
                        interfaceC1686G3.cancel();
                    }
                    c1594a.f15831d = z4;
                    c1594a.f15829b = i5;
                    x xVar = this.f15986q.f15858n;
                    AbstractC0472g c5 = X.t.c();
                    B3.c f6 = c5 != null ? c5.f() : null;
                    AbstractC0472g d5 = X.t.d(c5);
                    try {
                        long j5 = ((p) xVar.f15975f.getValue()).f15926i;
                        X.t.f(c5, d5, f6);
                        C1687H c1687h = xVar.f15985p;
                        C c6 = c1687h.f16540d;
                        if (c6 != null) {
                            C1696Q c1696q = new C1696Q(c6, i5, j5, c1687h.f16539c);
                            ((InterfaceC1697S) c6.f452q).e(c1696q);
                            c1705f = c1696q;
                        } else {
                            c1705f = C1705f.f16589n;
                        }
                        c1594a.f15830c = c1705f;
                    } catch (Throwable th) {
                        X.t.f(c5, d5, f6);
                        throw th;
                    }
                }
                if (!z4) {
                    if (pVar.f15928k - ((q) AbstractC1306n.m0(list)).f15947m >= f5 || (interfaceC1686G = c1594a.f15830c) == null) {
                        return;
                    }
                    interfaceC1686G.a();
                    return;
                }
                q qVar = (q) AbstractC1306n.t0(list);
                if (((qVar.f15947m + qVar.f15948n) + pVar.f15933p) - pVar.f15929l >= (-f5) || (interfaceC1686G2 = c1594a.f15830c) == null) {
                    return;
                }
                interfaceC1686G2.a();
            }
        }
    }

    public final void j(int i5, int i6) {
        E e5 = this.f15973d;
        if (((C0351f0) e5.f3253b).j() != i5 || ((C0351f0) e5.f3254c).j() != i6) {
            this.f15983n.d();
        }
        e5.g(i5, i6);
        e5.f3255d = null;
        D d5 = this.f15980k;
        if (d5 != null) {
            d5.k();
        }
    }
}
