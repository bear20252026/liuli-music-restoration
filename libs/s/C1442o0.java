package s;

import r0.InterfaceC1378a;

/* renamed from: s.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1442o0 implements InterfaceC1378a {

    /* renamed from: n, reason: collision with root package name */
    public final F0 f14519n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f14520o;

    public C1442o0(F0 f02, boolean z4) {
        this.f14519n = f02;
        this.f14520o = z4;
    }

    @Override // r0.InterfaceC1378a
    public final long N(int i5, long j5, long j6) {
        if (!this.f14520o) {
            return 0L;
        }
        F0 f02 = this.f14519n;
        if (f02.f14254a.b()) {
            return 0L;
        }
        return f02.g(f02.c(f02.f14254a.e(f02.c(f02.f(j6)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // r0.InterfaceC1378a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(long r3, long r5, s3.InterfaceC1488d r7) {
        /*
            r2 = this;
            boolean r3 = r7 instanceof s.C1440n0
            if (r3 == 0) goto L13
            r3 = r7
            s.n0 r3 = (s.C1440n0) r3
            int r4 = r3.f14514q
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.f14514q = r4
            goto L18
        L13:
            s.n0 r3 = new s.n0
            r3.<init>(r2, r7)
        L18:
            java.lang.Object r4 = r3.f14512o
            t3.a r7 = t3.a.f14864n
            int r0 = r3.f14514q
            r1 = 1
            if (r0 == 0) goto L31
            if (r0 != r1) goto L29
            long r5 = r3.f14511n
            e3.d.a0(r4)
            goto L45
        L29:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L31:
            e3.d.a0(r4)
            boolean r4 = r2.f14520o
            if (r4 == 0) goto L4e
            r3.f14511n = r5
            r3.f14514q = r1
            s.F0 r4 = r2.f14519n
            java.lang.Object r4 = r4.b(r5, r3)
            if (r4 != r7) goto L45
            return r7
        L45:
            T0.o r4 = (T0.o) r4
            long r3 = r4.f7213a
            long r3 = T0.o.d(r5, r3)
            goto L50
        L4e:
            r3 = 0
        L50:
            T0.o r5 = new T0.o
            r5.<init>(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: s.C1442o0.k(long, long, s3.d):java.lang.Object");
    }
}
