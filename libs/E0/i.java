package E0;

import I0.z;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f1895a;

    /* renamed from: b, reason: collision with root package name */
    public float f1896b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1897c;

    public i(int i5, e eVar) {
        this.f1895a = i5;
        this.f1897c = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float a(int r6, boolean r7, boolean r8, boolean r9) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r5.f1897c
            I0.z r2 = (I0.z) r2
            if (r7 == 0) goto L1d
            android.text.Layout r3 = r2.f3087f
            int r3 = I0.u.c(r3, r6, r7)
            android.text.Layout r4 = r2.f3087f
            int r4 = r4.getLineStart(r3)
            int r3 = r2.f(r3)
            if (r6 == r4) goto L1f
            if (r6 != r3) goto L1d
            goto L1f
        L1d:
            r3 = r1
            goto L20
        L1f:
            r3 = r0
        L20:
            int r4 = r6 * 4
            if (r9 == 0) goto L28
            if (r3 == 0) goto L2d
            r0 = r1
            goto L2d
        L28:
            if (r3 == 0) goto L2c
            r0 = 2
            goto L2d
        L2c:
            r0 = 3
        L2d:
            int r4 = r4 + r0
            int r0 = r5.f1895a
            if (r0 != r4) goto L35
            float r6 = r5.f1896b
            return r6
        L35:
            if (r9 == 0) goto L3c
            float r6 = r2.h(r6, r7)
            goto L40
        L3c:
            float r6 = r2.i(r6, r7)
        L40:
            if (r8 == 0) goto L46
            r5.f1895a = r4
            r5.f1896b = r6
        L46:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.i.a(int, boolean, boolean, boolean):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(float r5, s3.InterfaceC1488d r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof E0.h
            if (r0 == 0) goto L13
            r0 = r6
            E0.h r0 = (E0.h) r0
            int r1 = r0.f1894q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1894q = r1
            goto L18
        L13:
            E0.h r0 = new E0.h
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f1892o
            t3.a r1 = t3.a.f14864n
            int r2 = r0.f1894q
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            E0.i r5 = r0.f1891n
            e3.d.a0(r6)
            goto L49
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            e3.d.a0(r6)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            r0.f1891n = r4
            r0.f1894q = r3
            java.lang.Object r5 = r4.f1897c
            B3.e r5 = (B3.e) r5
            java.lang.Object r6 = r5.invoke(r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            r5 = r4
        L49:
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r0 = r5.f1896b
            float r0 = r0 + r6
            r5.f1896b = r0
            o3.z r5 = o3.z.f13166a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: E0.i.b(float, s3.d):java.lang.Object");
    }

    public i(z zVar) {
        this.f1897c = zVar;
        this.f1895a = -1;
    }
}
