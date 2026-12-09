package K1;

import D1.v0;

/* renamed from: K1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0297c implements InterfaceC0318y, InterfaceC0317x {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0318y f4502n;

    /* renamed from: o, reason: collision with root package name */
    public InterfaceC0317x f4503o;

    /* renamed from: p, reason: collision with root package name */
    public C0296b[] f4504p = new C0296b[0];

    /* renamed from: q, reason: collision with root package name */
    public long f4505q;

    /* renamed from: r, reason: collision with root package name */
    public long f4506r;

    /* renamed from: s, reason: collision with root package name */
    public long f4507s;

    /* renamed from: t, reason: collision with root package name */
    public C0299e f4508t;

    public C0297c(InterfaceC0318y interfaceC0318y, boolean z4, long j5, long j6) {
        this.f4502n = interfaceC0318y;
        this.f4505q = z4 ? j5 : -9223372036854775807L;
        this.f4506r = j5;
        this.f4507s = j6;
    }

    @Override // K1.InterfaceC0317x
    public final void a(InterfaceC0318y interfaceC0318y) {
        if (this.f4508t != null) {
            return;
        }
        InterfaceC0317x interfaceC0317x = this.f4503o;
        interfaceC0317x.getClass();
        interfaceC0317x.a(this);
    }

    @Override // K1.InterfaceC0317x
    public final void b(Y y2) {
        InterfaceC0317x interfaceC0317x = this.f4503o;
        interfaceC0317x.getClass();
        interfaceC0317x.b(this);
    }

    @Override // K1.Y
    public final boolean c() {
        return this.f4502n.c();
    }

    @Override // K1.InterfaceC0318y
    public final void d(InterfaceC0317x interfaceC0317x, long j5) {
        this.f4503o = interfaceC0317x;
        this.f4502n.d(this, j5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x011f, code lost:
    
        if (r1 > r3) goto L94;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x005e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:58:0x00e4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012b  */
    @Override // K1.InterfaceC0318y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long e(M1.r[] r16, boolean[] r17, K1.X[] r18, boolean[] r19, long r20) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0297c.e(M1.r[], boolean[], K1.X[], boolean[], long):long");
    }

    @Override // K1.Y
    public final long f() {
        long f5 = this.f4502n.f();
        if (f5 != Long.MIN_VALUE) {
            long j5 = this.f4507s;
            if (j5 == Long.MIN_VALUE || f5 < j5) {
                return f5;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // K1.InterfaceC0318y
    public final long g() {
        if (k()) {
            long j5 = this.f4505q;
            this.f4505q = -9223372036854775807L;
            long g5 = g();
            return g5 != -9223372036854775807L ? g5 : j5;
        }
        long g6 = this.f4502n.g();
        if (g6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        x1.c.i(g6 >= this.f4506r);
        long j6 = this.f4507s;
        x1.c.i(j6 == Long.MIN_VALUE || g6 <= j6);
        return g6;
    }

    @Override // K1.Y
    public final boolean h(D1.X x4) {
        return this.f4502n.h(x4);
    }

    @Override // K1.InterfaceC0318y
    public final h0 i() {
        return this.f4502n.i();
    }

    @Override // K1.InterfaceC0318y
    public final long j(long j5, v0 v0Var) {
        long j6 = this.f4506r;
        if (j5 == j6) {
            return j6;
        }
        long j7 = x1.y.j(v0Var.f1739a, 0L, j5 - j6);
        long j8 = this.f4507s;
        long j9 = x1.y.j(v0Var.f1740b, 0L, j8 == Long.MIN_VALUE ? Long.MAX_VALUE : j8 - j5);
        if (j7 != v0Var.f1739a || j9 != v0Var.f1740b) {
            v0Var = new v0(j7, j9);
        }
        return this.f4502n.j(j5, v0Var);
    }

    public final boolean k() {
        return this.f4505q != -9223372036854775807L;
    }

    @Override // K1.Y
    public final long l() {
        long l5 = this.f4502n.l();
        if (l5 != Long.MIN_VALUE) {
            long j5 = this.f4507s;
            if (j5 == Long.MIN_VALUE || l5 < j5) {
                return l5;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // K1.InterfaceC0318y
    public final void m() {
        C0299e c0299e = this.f4508t;
        if (c0299e != null) {
            throw c0299e;
        }
        this.f4502n.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // K1.InterfaceC0318y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long n(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f4505q = r0
            K1.b[] r0 = r5.f4504p
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L17
            r4 = r0[r3]
            if (r4 == 0) goto L14
            r4.f4497o = r2
        L14:
            int r3 = r3 + 1
            goto Lc
        L17:
            K1.y r0 = r5.f4502n
            long r0 = r0.n(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L33
            long r6 = r5.f4506r
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L34
            long r6 = r5.f4507s
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L33
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L34
        L33:
            r2 = 1
        L34:
            x1.c.i(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K1.C0297c.n(long):long");
    }

    @Override // K1.InterfaceC0318y
    public final void o(long j5) {
        this.f4502n.o(j5);
    }

    @Override // K1.Y
    public final void p(long j5) {
        this.f4502n.p(j5);
    }
}
