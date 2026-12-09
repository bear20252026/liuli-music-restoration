package K1;

import D1.v0;

/* renamed from: K1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0312s implements InterfaceC0318y, InterfaceC0317x {

    /* renamed from: n, reason: collision with root package name */
    public final A f4600n;

    /* renamed from: o, reason: collision with root package name */
    public final long f4601o;

    /* renamed from: p, reason: collision with root package name */
    public final N1.e f4602p;

    /* renamed from: q, reason: collision with root package name */
    public AbstractC0295a f4603q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC0318y f4604r;

    /* renamed from: s, reason: collision with root package name */
    public InterfaceC0317x f4605s;

    /* renamed from: t, reason: collision with root package name */
    public long f4606t = -9223372036854775807L;

    public C0312s(A a5, N1.e eVar, long j5) {
        this.f4600n = a5;
        this.f4602p = eVar;
        this.f4601o = j5;
    }

    @Override // K1.InterfaceC0317x
    public final void a(InterfaceC0318y interfaceC0318y) {
        InterfaceC0317x interfaceC0317x = this.f4605s;
        int i5 = x1.y.f16720a;
        interfaceC0317x.a(this);
    }

    @Override // K1.InterfaceC0317x
    public final void b(Y y2) {
        InterfaceC0317x interfaceC0317x = this.f4605s;
        int i5 = x1.y.f16720a;
        interfaceC0317x.b(this);
    }

    @Override // K1.Y
    public final boolean c() {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        return interfaceC0318y != null && interfaceC0318y.c();
    }

    @Override // K1.InterfaceC0318y
    public final void d(InterfaceC0317x interfaceC0317x, long j5) {
        this.f4605s = interfaceC0317x;
        InterfaceC0318y interfaceC0318y = this.f4604r;
        if (interfaceC0318y != null) {
            long j6 = this.f4606t;
            if (j6 == -9223372036854775807L) {
                j6 = this.f4601o;
            }
            interfaceC0318y.d(this, j6);
        }
    }

    @Override // K1.InterfaceC0318y
    public final long e(M1.r[] rVarArr, boolean[] zArr, X[] xArr, boolean[] zArr2, long j5) {
        long j6 = this.f4606t;
        long j7 = (j6 == -9223372036854775807L || j5 != this.f4601o) ? j5 : j6;
        this.f4606t = -9223372036854775807L;
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        return interfaceC0318y.e(rVarArr, zArr, xArr, zArr2, j7);
    }

    @Override // K1.Y
    public final long f() {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        return interfaceC0318y.f();
    }

    @Override // K1.InterfaceC0318y
    public final long g() {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        return interfaceC0318y.g();
    }

    @Override // K1.Y
    public final boolean h(D1.X x4) {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        return interfaceC0318y != null && interfaceC0318y.h(x4);
    }

    @Override // K1.InterfaceC0318y
    public final h0 i() {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        return interfaceC0318y.i();
    }

    @Override // K1.InterfaceC0318y
    public final long j(long j5, v0 v0Var) {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        return interfaceC0318y.j(j5, v0Var);
    }

    public final void k(A a5) {
        long j5 = this.f4606t;
        if (j5 == -9223372036854775807L) {
            j5 = this.f4601o;
        }
        AbstractC0295a abstractC0295a = this.f4603q;
        abstractC0295a.getClass();
        InterfaceC0318y b5 = abstractC0295a.b(a5, this.f4602p, j5);
        this.f4604r = b5;
        if (this.f4605s != null) {
            b5.d(this, j5);
        }
    }

    @Override // K1.Y
    public final long l() {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        return interfaceC0318y.l();
    }

    @Override // K1.InterfaceC0318y
    public final void m() {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        if (interfaceC0318y != null) {
            interfaceC0318y.m();
            return;
        }
        AbstractC0295a abstractC0295a = this.f4603q;
        if (abstractC0295a != null) {
            abstractC0295a.j();
        }
    }

    @Override // K1.InterfaceC0318y
    public final long n(long j5) {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        return interfaceC0318y.n(j5);
    }

    @Override // K1.InterfaceC0318y
    public final void o(long j5) {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        interfaceC0318y.o(j5);
    }

    @Override // K1.Y
    public final void p(long j5) {
        InterfaceC0318y interfaceC0318y = this.f4604r;
        int i5 = x1.y.f16720a;
        interfaceC0318y.p(j5);
    }

    public final void q() {
        if (this.f4604r != null) {
            AbstractC0295a abstractC0295a = this.f4603q;
            abstractC0295a.getClass();
            abstractC0295a.n(this.f4604r);
        }
    }
}
