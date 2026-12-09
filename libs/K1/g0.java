package K1;

import D1.v0;

/* loaded from: classes.dex */
public final class g0 implements InterfaceC0318y, InterfaceC0317x {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0318y f4554n;

    /* renamed from: o, reason: collision with root package name */
    public final long f4555o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC0317x f4556p;

    public g0(InterfaceC0318y interfaceC0318y, long j5) {
        this.f4554n = interfaceC0318y;
        this.f4555o = j5;
    }

    @Override // K1.InterfaceC0317x
    public final void a(InterfaceC0318y interfaceC0318y) {
        InterfaceC0317x interfaceC0317x = this.f4556p;
        interfaceC0317x.getClass();
        interfaceC0317x.a(this);
    }

    @Override // K1.InterfaceC0317x
    public final void b(Y y2) {
        InterfaceC0317x interfaceC0317x = this.f4556p;
        interfaceC0317x.getClass();
        interfaceC0317x.b(this);
    }

    @Override // K1.Y
    public final boolean c() {
        return this.f4554n.c();
    }

    @Override // K1.InterfaceC0318y
    public final void d(InterfaceC0317x interfaceC0317x, long j5) {
        this.f4556p = interfaceC0317x;
        this.f4554n.d(this, j5 - this.f4555o);
    }

    @Override // K1.InterfaceC0318y
    public final long e(M1.r[] rVarArr, boolean[] zArr, X[] xArr, boolean[] zArr2, long j5) {
        X[] xArr2 = new X[xArr.length];
        int i5 = 0;
        while (true) {
            X x4 = null;
            if (i5 >= xArr.length) {
                break;
            }
            f0 f0Var = (f0) xArr[i5];
            if (f0Var != null) {
                x4 = f0Var.f4550n;
            }
            xArr2[i5] = x4;
            i5++;
        }
        long j6 = this.f4555o;
        long e5 = this.f4554n.e(rVarArr, zArr, xArr2, zArr2, j5 - j6);
        for (int i6 = 0; i6 < xArr.length; i6++) {
            X x5 = xArr2[i6];
            if (x5 == null) {
                xArr[i6] = null;
            } else {
                X x6 = xArr[i6];
                if (x6 == null || ((f0) x6).f4550n != x5) {
                    xArr[i6] = new f0(x5, j6);
                }
            }
        }
        return e5 + j6;
    }

    @Override // K1.Y
    public final long f() {
        long f5 = this.f4554n.f();
        if (f5 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f4555o + f5;
    }

    @Override // K1.InterfaceC0318y
    public final long g() {
        long g5 = this.f4554n.g();
        if (g5 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.f4555o + g5;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D1.W, java.lang.Object] */
    @Override // K1.Y
    public final boolean h(D1.X x4) {
        ?? obj = new Object();
        obj.f1472b = x4.f1475b;
        obj.f1473c = x4.f1476c;
        obj.f1471a = x4.f1474a - this.f4555o;
        return this.f4554n.h(new D1.X(obj));
    }

    @Override // K1.InterfaceC0318y
    public final h0 i() {
        return this.f4554n.i();
    }

    @Override // K1.InterfaceC0318y
    public final long j(long j5, v0 v0Var) {
        long j6 = this.f4555o;
        return this.f4554n.j(j5 - j6, v0Var) + j6;
    }

    @Override // K1.Y
    public final long l() {
        long l5 = this.f4554n.l();
        if (l5 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.f4555o + l5;
    }

    @Override // K1.InterfaceC0318y
    public final void m() {
        this.f4554n.m();
    }

    @Override // K1.InterfaceC0318y
    public final long n(long j5) {
        long j6 = this.f4555o;
        return this.f4554n.n(j5 - j6) + j6;
    }

    @Override // K1.InterfaceC0318y
    public final void o(long j5) {
        this.f4554n.o(j5 - this.f4555o);
    }

    @Override // K1.Y
    public final void p(long j5) {
        this.f4554n.p(j5 - this.f4555o);
    }
}
