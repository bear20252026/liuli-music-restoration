package p;

import B2.C0055t;
import C.C0086m;
import N.C0346d;
import N.C0353g0;
import N.C0357i0;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import N.C0387y;
import N3.InterfaceC0417w;
import o.C1204r;

/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final W1.d f13531a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f13532b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13533c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f13534d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f13535e;

    /* renamed from: f, reason: collision with root package name */
    public final C0353g0 f13536f;

    /* renamed from: g, reason: collision with root package name */
    public final C0353g0 f13537g;

    /* renamed from: h, reason: collision with root package name */
    public final C0357i0 f13538h;

    /* renamed from: i, reason: collision with root package name */
    public final X.s f13539i;

    /* renamed from: j, reason: collision with root package name */
    public final X.s f13540j;

    /* renamed from: k, reason: collision with root package name */
    public final C0357i0 f13541k;

    /* renamed from: l, reason: collision with root package name */
    public long f13542l;

    /* renamed from: m, reason: collision with root package name */
    public final N.F f13543m;

    public v0(W1.d dVar, v0 v0Var, String str) {
        this.f13531a = dVar;
        this.f13532b = v0Var;
        this.f13533c = str;
        Object a5 = dVar.a();
        N.V v4 = N.V.f5595s;
        this.f13534d = C0346d.Q(a5, v4);
        this.f13535e = C0346d.Q(new s0(dVar.a(), dVar.a()), v4);
        this.f13536f = C0346d.P(0L);
        this.f13537g = C0346d.P(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.f13538h = C0346d.Q(bool, v4);
        this.f13539i = new X.s();
        this.f13540j = new X.s();
        this.f13541k = C0346d.Q(bool, v4);
        this.f13543m = C0346d.F(new C1204r(this, 1));
        dVar.Z0(this);
    }

    public final void a(Object obj, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1493585151);
        if ((i5 & 6) == 0) {
            i6 = ((i5 & 8) == 0 ? c0372q.g(obj) : c0372q.i(obj) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(this) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else if (g()) {
            c0372q.X(1823992347);
            c0372q.q(false);
        } else {
            c0372q.X(1822507602);
            q(obj);
            if (C3.l.a(obj, this.f13531a.a())) {
                if (!(this.f13537g.j() != Long.MIN_VALUE) && !((Boolean) this.f13538h.getValue()).booleanValue()) {
                    c0372q.X(1823982427);
                    c0372q.q(false);
                    c0372q.q(false);
                }
            }
            c0372q.X(1822738893);
            Object N4 = c0372q.N();
            N.V v4 = C0364m.f5651a;
            if (N4 == v4) {
                C0387y c0387y = new C0387y(C0346d.B(c0372q));
                c0372q.h0(c0387y);
                N4 = c0387y;
            }
            InterfaceC0417w interfaceC0417w = ((C0387y) N4).f5790n;
            boolean i7 = c0372q.i(interfaceC0417w) | ((i6 & 112) == 32);
            Object N5 = c0372q.N();
            if (i7 || N5 == v4) {
                N5 = new C0055t((S3.c) interfaceC0417w, 26, this);
                c0372q.h0(N5);
            }
            C0346d.d(interfaceC0417w, this, (B3.c) N5, c0372q);
            c0372q.q(false);
            c0372q.q(false);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0086m(this, obj, i5, 7);
        }
    }

    public final long b() {
        X.s sVar = this.f13539i;
        int size = sVar.size();
        long j5 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            j5 = Math.max(j5, ((t0) sVar.get(i5)).f13518y.j());
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            j5 = Math.max(j5, ((v0) sVar2.get(i6)).b());
        }
        return j5;
    }

    public final void c() {
        X.s sVar = this.f13539i;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            t0 t0Var = (t0) sVar.get(i5);
            t0Var.f13512s = null;
            t0Var.f13511r = null;
            t0Var.f13515v = false;
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((v0) sVar2.get(i6)).c();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d() {
        /*
            r5 = this;
            X.s r0 = r5.f13539i
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L18
            java.lang.Object r4 = r0.get(r3)
            p.t0 r4 = (p.t0) r4
            p.S r4 = r4.f13511r
            if (r4 == 0) goto L15
            goto L2d
        L15:
            int r3 = r3 + 1
            goto L8
        L18:
            X.s r0 = r5.f13540j
            int r1 = r0.size()
            r3 = r2
        L1f:
            if (r3 >= r1) goto L32
            java.lang.Object r4 = r0.get(r3)
            p.v0 r4 = (p.v0) r4
            boolean r4 = r4.d()
            if (r4 == 0) goto L2f
        L2d:
            r2 = 1
            goto L32
        L2f:
            int r3 = r3 + 1
            goto L1f
        L32:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p.v0.d():boolean");
    }

    public final long e() {
        v0 v0Var = this.f13532b;
        return v0Var != null ? v0Var.e() : this.f13536f.j();
    }

    public final r0 f() {
        return (r0) this.f13535e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f13541k.getValue()).booleanValue();
    }

    public final void h(long j5, boolean z4) {
        C0353g0 c0353g0 = this.f13537g;
        long j6 = c0353g0.j();
        W1.d dVar = this.f13531a;
        if (j6 == Long.MIN_VALUE) {
            c0353g0.k(j5);
            ((C0357i0) dVar.f7654a).setValue(Boolean.TRUE);
        } else if (!((Boolean) ((C0357i0) dVar.f7654a).getValue()).booleanValue()) {
            ((C0357i0) dVar.f7654a).setValue(Boolean.TRUE);
        }
        this.f13538h.setValue(Boolean.FALSE);
        X.s sVar = this.f13539i;
        int size = sVar.size();
        boolean z5 = true;
        for (int i5 = 0; i5 < size; i5++) {
            t0 t0Var = (t0) sVar.get(i5);
            boolean booleanValue = ((Boolean) t0Var.f13513t.getValue()).booleanValue();
            C0357i0 c0357i0 = t0Var.f13513t;
            if (!booleanValue) {
                long d5 = z4 ? t0Var.a().d() : j5;
                t0Var.d(t0Var.a().c(d5));
                t0Var.f13517x = t0Var.a().g(d5);
                if (t0Var.a().h(d5)) {
                    c0357i0.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c0357i0.getValue()).booleanValue()) {
                z5 = false;
            }
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            v0 v0Var = (v0) sVar2.get(i6);
            Object value = v0Var.f13534d.getValue();
            W1.d dVar2 = v0Var.f13531a;
            if (!C3.l.a(value, dVar2.a())) {
                v0Var.h(j5, z4);
            }
            if (!C3.l.a(v0Var.f13534d.getValue(), dVar2.a())) {
                z5 = false;
            }
        }
        if (z5) {
            i();
        }
    }

    public final void i() {
        this.f13537g.k(Long.MIN_VALUE);
        W1.d dVar = this.f13531a;
        if (dVar instanceof M) {
            dVar.Y0(this.f13534d.getValue());
        }
        o(0L);
        ((C0357i0) dVar.f7654a).setValue(Boolean.FALSE);
        X.s sVar = this.f13540j;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((v0) sVar.get(i5)).i();
        }
    }

    public final void j(float f5) {
        X.s sVar = this.f13539i;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            t0 t0Var = (t0) sVar.get(i5);
            t0Var.getClass();
            if (f5 == -4.0f || f5 == -5.0f) {
                o0 o0Var = t0Var.f13512s;
                if (o0Var != null) {
                    t0Var.a().a(o0Var.f13463c);
                    t0Var.f13511r = null;
                    t0Var.f13512s = null;
                }
                Object obj = f5 == -4.0f ? t0Var.a().f13464d : t0Var.a().f13463c;
                t0Var.a().a(obj);
                t0Var.a().i(obj);
                t0Var.d(obj);
                t0Var.f13518y.k(t0Var.a().d());
            } else {
                t0Var.f13514u.k(f5);
            }
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((v0) sVar2.get(i6)).j(f5);
        }
    }

    public final void k() {
        X.s sVar = this.f13539i;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((t0) sVar.get(i5)).f13514u.k(-2.0f);
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((v0) sVar2.get(i6)).k();
        }
    }

    public final void l(Object obj, Object obj2, long j5) {
        this.f13537g.k(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        W1.d dVar = this.f13531a;
        ((C0357i0) dVar.f7654a).setValue(bool);
        boolean g5 = g();
        C0357i0 c0357i0 = this.f13534d;
        if (!g5 || !C3.l.a(dVar.a(), obj) || !C3.l.a(c0357i0.getValue(), obj2)) {
            if (!C3.l.a(dVar.a(), obj) && (dVar instanceof M)) {
                dVar.Y0(obj);
            }
            c0357i0.setValue(obj2);
            this.f13541k.setValue(Boolean.TRUE);
            this.f13535e.setValue(new s0(obj, obj2));
        }
        X.s sVar = this.f13540j;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            v0 v0Var = (v0) sVar.get(i5);
            C3.l.d(v0Var, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (v0Var.g()) {
                v0Var.l(v0Var.f13531a.a(), v0Var.f13534d.getValue(), j5);
            }
        }
        X.s sVar2 = this.f13539i;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((t0) sVar2.get(i6)).c(j5);
        }
        this.f13542l = j5;
    }

    public final void m(long j5) {
        C0353g0 c0353g0 = this.f13537g;
        if (c0353g0.j() == Long.MIN_VALUE) {
            c0353g0.k(j5);
        }
        o(j5);
        this.f13538h.setValue(Boolean.FALSE);
        X.s sVar = this.f13539i;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((t0) sVar.get(i5)).c(j5);
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            v0 v0Var = (v0) sVar2.get(i6);
            if (!C3.l.a(v0Var.f13534d.getValue(), v0Var.f13531a.a())) {
                v0Var.m(j5);
            }
        }
    }

    public final void n(S s5) {
        X.s sVar = this.f13539i;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            t0 t0Var = (t0) sVar.get(i5);
            if (!C3.l.a(t0Var.a().f13463c, t0Var.a().f13464d)) {
                t0Var.f13512s = t0Var.a();
                t0Var.f13511r = s5;
            }
            C0357i0 c0357i0 = t0Var.f13516w;
            t0Var.f13510q.setValue(new o0(t0Var.f13505A, t0Var.f13507n, c0357i0.getValue(), c0357i0.getValue(), t0Var.f13517x.c()));
            t0Var.f13518y.k(t0Var.a().d());
            t0Var.f13515v = true;
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((v0) sVar2.get(i6)).n(s5);
        }
    }

    public final void o(long j5) {
        if (this.f13532b == null) {
            this.f13536f.k(j5);
        }
    }

    public final void p() {
        o0 o0Var;
        X.s sVar = this.f13539i;
        int size = sVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            t0 t0Var = (t0) sVar.get(i5);
            S s5 = t0Var.f13511r;
            if (s5 != null && (o0Var = t0Var.f13512s) != null) {
                long h02 = E3.a.h0(s5.f13275g * s5.f13272d);
                Object c5 = o0Var.c(h02);
                if (t0Var.f13515v) {
                    t0Var.a().i(c5);
                }
                t0Var.a().a(c5);
                t0Var.f13518y.k(t0Var.a().d());
                if (t0Var.f13514u.j() == -2.0f || t0Var.f13515v) {
                    t0Var.d(c5);
                } else {
                    t0Var.c(t0Var.f13506B.e());
                }
                if (h02 >= s5.f13275g) {
                    t0Var.f13511r = null;
                    t0Var.f13512s = null;
                } else {
                    s5.f13271c = false;
                }
            }
        }
        X.s sVar2 = this.f13540j;
        int size2 = sVar2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            ((v0) sVar2.get(i6)).p();
        }
    }

    public final void q(Object obj) {
        C0357i0 c0357i0 = this.f13534d;
        if (C3.l.a(c0357i0.getValue(), obj)) {
            return;
        }
        this.f13535e.setValue(new s0(c0357i0.getValue(), obj));
        W1.d dVar = this.f13531a;
        if (!C3.l.a(dVar.a(), c0357i0.getValue())) {
            dVar.Y0(c0357i0.getValue());
        }
        c0357i0.setValue(obj);
        if (this.f13537g.j() == Long.MIN_VALUE) {
            this.f13538h.setValue(Boolean.TRUE);
        }
        k();
    }

    public final String toString() {
        X.s sVar = this.f13539i;
        int size = sVar.size();
        String str = "Transition animation values: ";
        for (int i5 = 0; i5 < size; i5++) {
            str = str + ((t0) sVar.get(i5)) + ", ";
        }
        return str;
    }
}
