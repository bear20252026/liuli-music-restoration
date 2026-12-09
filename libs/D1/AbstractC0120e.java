package D1;

import u1.C1529p;
import u1.C1530q;

/* renamed from: D1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0120e implements p0 {

    /* renamed from: A, reason: collision with root package name */
    public boolean f1536A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f1537B;

    /* renamed from: D, reason: collision with root package name */
    public t0 f1539D;

    /* renamed from: o, reason: collision with root package name */
    public final int f1541o;

    /* renamed from: q, reason: collision with root package name */
    public u0 f1543q;

    /* renamed from: r, reason: collision with root package name */
    public int f1544r;

    /* renamed from: s, reason: collision with root package name */
    public E1.l f1545s;

    /* renamed from: t, reason: collision with root package name */
    public x1.t f1546t;

    /* renamed from: u, reason: collision with root package name */
    public int f1547u;

    /* renamed from: v, reason: collision with root package name */
    public K1.X f1548v;

    /* renamed from: w, reason: collision with root package name */
    public C1530q[] f1549w;

    /* renamed from: x, reason: collision with root package name */
    public long f1550x;

    /* renamed from: y, reason: collision with root package name */
    public long f1551y;

    /* renamed from: n, reason: collision with root package name */
    public final Object f1540n = new Object();

    /* renamed from: p, reason: collision with root package name */
    public final E.v f1542p = new E.v(9, false);

    /* renamed from: z, reason: collision with root package name */
    public long f1552z = Long.MIN_VALUE;

    /* renamed from: C, reason: collision with root package name */
    public u1.g0 f1538C = u1.g0.f15224a;

    public AbstractC0120e(int i5) {
        this.f1541o = i5;
    }

    public static int b(int i5, int i6, int i7, int i8) {
        return i5 | i6 | i7 | 128 | i8;
    }

    public static int g(int i5) {
        return i5 & 384;
    }

    public static int h(int i5) {
        return i5 & 64;
    }

    public static boolean p(int i5, boolean z4) {
        int i6 = i5 & 7;
        return i6 == 4 || (z4 && i6 == 3);
    }

    public abstract void A(long j5, long j6);

    public final void B(C1530q[] c1530qArr, K1.X x4, long j5, long j6, K1.A a5) {
        x1.c.i(!this.f1536A);
        this.f1548v = x4;
        if (this.f1552z == Long.MIN_VALUE) {
            this.f1552z = j5;
        }
        this.f1549w = c1530qArr;
        this.f1550x = j6;
        y(c1530qArr, j5, j6);
    }

    public final void C() {
        x1.c.i(this.f1547u == 0);
        this.f1542p.o();
        v();
    }

    public void D(float f5, float f6) {
    }

    public abstract int E(C1530q c1530q);

    public int F() {
        return 0;
    }

    @Override // D1.p0
    public void a(int i5, Object obj) {
    }

    public final C0128m c(I1.y yVar, C1530q c1530q) {
        return e(yVar, c1530q, false, 4002);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final D1.C0128m e(java.lang.Exception r13, u1.C1530q r14, boolean r15, int r16) {
        /*
            r12 = this;
            r1 = r12
            r0 = r14
            r2 = 4
            if (r0 == 0) goto L1d
            boolean r3 = r1.f1537B
            if (r3 != 0) goto L1d
            r3 = 1
            r1.f1537B = r3
            r3 = 0
            int r4 = r12.E(r14)     // Catch: java.lang.Throwable -> L16 D1.C0128m -> L1b
            r4 = r4 & 7
            r1.f1537B = r3
            goto L1e
        L16:
            r0 = move-exception
            r2 = r0
            r1.f1537B = r3
            throw r2
        L1b:
            r1.f1537B = r3
        L1d:
            r4 = r2
        L1e:
            java.lang.String r6 = r12.m()
            int r7 = r1.f1544r
            D1.m r11 = new D1.m
            if (r0 != 0) goto L2a
            r9 = r2
            goto L2b
        L2a:
            r9 = r4
        L2b:
            r3 = 1
            r2 = r11
            r4 = r13
            r5 = r16
            r8 = r14
            r10 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.AbstractC0120e.e(java.lang.Exception, u1.q, boolean, int):D1.m");
    }

    public void f() {
    }

    public Y i() {
        return null;
    }

    public abstract String m();

    public final boolean n() {
        return this.f1552z == Long.MIN_VALUE;
    }

    public abstract boolean o();

    public abstract boolean q();

    public abstract void r();

    public void s(boolean z4, boolean z5) {
    }

    public abstract void t(long j5, boolean z4);

    public void u() {
    }

    public void v() {
    }

    public void w() {
    }

    public void x() {
    }

    public abstract void y(C1530q[] c1530qArr, long j5, long j6);

    public final int z(E.v vVar, C1.g gVar, int i5) {
        K1.X x4 = this.f1548v;
        x4.getClass();
        int G4 = x4.G(vVar, gVar, i5);
        if (G4 == -4) {
            if (gVar.c(4)) {
                this.f1552z = Long.MIN_VALUE;
                return this.f1536A ? -4 : -3;
            }
            long j5 = gVar.f1144t + this.f1550x;
            gVar.f1144t = j5;
            this.f1552z = Math.max(this.f1552z, j5);
        } else if (G4 == -5) {
            C1530q c1530q = (C1530q) vVar.f1835p;
            c1530q.getClass();
            long j6 = c1530q.f15483s;
            if (j6 != Long.MAX_VALUE) {
                C1529p a5 = c1530q.a();
                a5.f15411r = j6 + this.f1550x;
                vVar.f1835p = a5.a();
            }
        }
        return G4;
    }
}
