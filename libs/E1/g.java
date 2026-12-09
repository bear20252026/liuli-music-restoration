package E1;

import K1.A;
import u1.g0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f1930a;

    /* renamed from: b, reason: collision with root package name */
    public int f1931b;

    /* renamed from: c, reason: collision with root package name */
    public long f1932c;

    /* renamed from: d, reason: collision with root package name */
    public final A f1933d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1934e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1935f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f1936g;

    public g(h hVar, String str, int i5, A a5) {
        this.f1936g = hVar;
        this.f1930a = str;
        this.f1931b = i5;
        this.f1932c = a5 == null ? -1L : a5.f4335d;
        if (a5 == null || !a5.b()) {
            return;
        }
        this.f1933d = a5;
    }

    public final boolean a(a aVar) {
        A a5 = aVar.f1906d;
        if (a5 == null) {
            return this.f1931b != aVar.f1905c;
        }
        long j5 = this.f1932c;
        if (j5 == -1) {
            return false;
        }
        if (a5.f4335d > j5) {
            return true;
        }
        A a6 = this.f1933d;
        if (a6 == null) {
            return false;
        }
        g0 g0Var = aVar.f1904b;
        int b5 = g0Var.b(a5.f4332a);
        int b6 = g0Var.b(a6.f4332a);
        if (a5.f4335d < a6.f4335d || b5 < b6) {
            return false;
        }
        if (b5 > b6) {
            return true;
        }
        boolean b7 = a5.b();
        int i5 = a6.f4333b;
        if (!b7) {
            int i6 = a5.f4336e;
            return i6 == -1 || i6 > i5;
        }
        int i7 = a5.f4333b;
        if (i7 > i5) {
            return true;
        }
        if (i7 == i5) {
            if (a5.f4334c > a6.f4334c) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0 < r8.p()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(u1.g0 r7, u1.g0 r8) {
        /*
            r6 = this;
            int r0 = r6.f1931b
            int r1 = r7.p()
            r2 = 0
            r3 = -1
            if (r0 < r1) goto L11
            int r7 = r8.p()
            if (r0 >= r7) goto L36
            goto L37
        L11:
            E1.h r1 = r6.f1936g
            u1.f0 r4 = r1.f1939a
            r7.o(r0, r4)
            u1.f0 r0 = r1.f1939a
            int r4 = r0.f15219n
        L1c:
            int r5 = r0.f15220o
            if (r4 > r5) goto L36
            java.lang.Object r5 = r7.m(r4)
            int r5 = r8.b(r5)
            if (r5 == r3) goto L33
            u1.d0 r7 = r1.f1940b
            u1.d0 r7 = r8.g(r5, r7, r2)
            int r0 = r7.f15169c
            goto L37
        L33:
            int r4 = r4 + 1
            goto L1c
        L36:
            r0 = r3
        L37:
            r6.f1931b = r0
            if (r0 != r3) goto L3c
            return r2
        L3c:
            K1.A r7 = r6.f1933d
            r0 = 1
            if (r7 != 0) goto L42
            return r0
        L42:
            java.lang.Object r7 = r7.f4332a
            int r7 = r8.b(r7)
            if (r7 == r3) goto L4b
            r2 = r0
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: E1.g.b(u1.g0, u1.g0):boolean");
    }
}
