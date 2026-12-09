package C;

import H0.AbstractC0206g;
import H0.C0205f;
import N.C0346d;
import N.C0357i0;
import N.C0374r0;
import g0.C0743u;
import w0.InterfaceC1650t;

/* renamed from: C.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0081j0 {

    /* renamed from: a, reason: collision with root package name */
    public C0098s0 f915a;

    /* renamed from: b, reason: collision with root package name */
    public final C0374r0 f916b;

    /* renamed from: c, reason: collision with root package name */
    public final z0.K0 f917c;

    /* renamed from: d, reason: collision with root package name */
    public final E.v f918d;

    /* renamed from: e, reason: collision with root package name */
    public N0.D f919e;

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f920f;

    /* renamed from: g, reason: collision with root package name */
    public final C0357i0 f921g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC1650t f922h;

    /* renamed from: i, reason: collision with root package name */
    public final C0357i0 f923i;

    /* renamed from: j, reason: collision with root package name */
    public C0205f f924j;

    /* renamed from: k, reason: collision with root package name */
    public final C0357i0 f925k;

    /* renamed from: l, reason: collision with root package name */
    public final C0357i0 f926l;

    /* renamed from: m, reason: collision with root package name */
    public final C0357i0 f927m;

    /* renamed from: n, reason: collision with root package name */
    public final C0357i0 f928n;

    /* renamed from: o, reason: collision with root package name */
    public final C0357i0 f929o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f930p;

    /* renamed from: q, reason: collision with root package name */
    public final C0357i0 f931q;

    /* renamed from: r, reason: collision with root package name */
    public final C0075g0 f932r;

    /* renamed from: s, reason: collision with root package name */
    public B3.c f933s;

    /* renamed from: t, reason: collision with root package name */
    public final C0107z f934t;

    /* renamed from: u, reason: collision with root package name */
    public final C0107z f935u;

    /* renamed from: v, reason: collision with root package name */
    public final x1.q f936v;

    /* renamed from: w, reason: collision with root package name */
    public long f937w;

    /* renamed from: x, reason: collision with root package name */
    public final C0357i0 f938x;

    /* renamed from: y, reason: collision with root package name */
    public final C0357i0 f939y;

    public C0081j0(C0098s0 c0098s0, C0374r0 c0374r0, z0.K0 k02) {
        this.f915a = c0098s0;
        this.f916b = c0374r0;
        this.f917c = k02;
        E.v vVar = new E.v(18, false);
        C0205f c0205f = AbstractC0206g.f2877a;
        long j5 = H0.I.f2846b;
        N0.y yVar = new N0.y(c0205f, j5, (H0.I) null);
        vVar.f1834o = yVar;
        vVar.f1835p = new N0.j(c0205f, yVar.f5907b);
        this.f918d = vVar;
        Boolean bool = Boolean.FALSE;
        N.V v4 = N.V.f5595s;
        this.f920f = C0346d.Q(bool, v4);
        this.f921g = C0346d.Q(new T0.e(0), v4);
        this.f923i = C0346d.Q(null, v4);
        this.f925k = C0346d.Q(W.f824n, v4);
        this.f926l = C0346d.Q(bool, v4);
        this.f927m = C0346d.Q(bool, v4);
        this.f928n = C0346d.Q(bool, v4);
        this.f929o = C0346d.Q(bool, v4);
        this.f930p = true;
        this.f931q = C0346d.Q(Boolean.TRUE, v4);
        this.f932r = new C0075g0(k02);
        this.f933s = C0072f.f860s;
        this.f934t = new C0107z(this, 5);
        this.f935u = new C0107z(this, 4);
        this.f936v = g0.L.g();
        this.f937w = C0743u.f9687g;
        this.f938x = C0346d.Q(new H0.I(j5), v4);
        this.f939y = C0346d.Q(new H0.I(j5), v4);
    }

    public final W a() {
        return (W) this.f925k.getValue();
    }

    public final boolean b() {
        return ((Boolean) this.f920f.getValue()).booleanValue();
    }

    public final InterfaceC1650t c() {
        InterfaceC1650t interfaceC1650t = this.f922h;
        if (interfaceC1650t == null || !interfaceC1650t.J()) {
            return null;
        }
        return interfaceC1650t;
    }

    public final R0 d() {
        return (R0) this.f923i.getValue();
    }

    public final boolean e() {
        return (H0.I.b(((H0.I) this.f938x.getValue()).f2848a) && H0.I.b(((H0.I) this.f939y.getValue()).f2848a)) ? false : true;
    }

    public final void f(long j5) {
        this.f939y.setValue(new H0.I(j5));
    }

    public final void g(long j5) {
        this.f938x.setValue(new H0.I(j5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (r1.f1024h != r18) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(H0.C0205f r13, H0.C0205f r14, H0.J r15, boolean r16, T0.b r17, M0.d r18, B3.c r19, C.C0077h0 r20, e0.InterfaceC0664g r21, long r22) {
        /*
            r12 = this;
            r0 = r12
            r1 = r19
            r0.f933s = r1
            r1 = r22
            r0.f937w = r1
            C.g0 r1 = r0.f932r
            r2 = r20
            r1.f876b = r2
            r2 = r21
            r1.f877c = r2
            r1 = r13
            r0.f924j = r1
            C.s0 r1 = r0.f915a
            p3.v r11 = p3.C1314v.f13647n
            H0.f r2 = r1.f1017a
            r3 = r14
            boolean r2 = C3.l.a(r2, r14)
            r8 = 1
            r5 = 2147483647(0x7fffffff, float:NaN)
            r6 = 1
            if (r2 == 0) goto L69
            H0.J r2 = r1.f1018b
            r4 = r15
            boolean r2 = C3.l.a(r2, r15)
            if (r2 == 0) goto L66
            boolean r2 = r1.f1021e
            r7 = r16
            if (r2 != r7) goto L63
            int r2 = r1.f1022f
            boolean r2 = q0.c.q(r2, r8)
            if (r2 == 0) goto L63
            int r2 = r1.f1019c
            if (r2 != r5) goto L63
            int r2 = r1.f1020d
            if (r2 != r6) goto L63
            T0.b r2 = r1.f1023g
            r9 = r17
            boolean r2 = C3.l.a(r2, r9)
            if (r2 == 0) goto L60
            java.util.List r2 = r1.f1025i
            boolean r2 = C3.l.a(r2, r11)
            if (r2 == 0) goto L60
            M0.d r2 = r1.f1024h
            r10 = r18
            if (r2 == r10) goto L79
            goto L6b
        L60:
            r10 = r18
            goto L6b
        L63:
            r9 = r17
            goto L60
        L66:
            r7 = r16
            goto L63
        L69:
            r4 = r15
            goto L66
        L6b:
            C.s0 r1 = new C.s0
            r2 = r1
            r3 = r14
            r4 = r15
            r7 = r16
            r9 = r17
            r10 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L79:
            C.s0 r2 = r0.f915a
            if (r2 == r1) goto L80
            r2 = 1
            r0.f930p = r2
        L80:
            r0.f915a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C.C0081j0.h(H0.f, H0.f, H0.J, boolean, T0.b, M0.d, B3.c, C.h0, e0.g, long):void");
    }
}
