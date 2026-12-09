package r4;

/* loaded from: classes.dex */
public final class z implements H {

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC1394j f14192n;

    /* renamed from: o, reason: collision with root package name */
    public final C1392h f14193o;

    /* renamed from: p, reason: collision with root package name */
    public C f14194p;

    /* renamed from: q, reason: collision with root package name */
    public int f14195q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f14196r;

    /* renamed from: s, reason: collision with root package name */
    public long f14197s;

    public z(InterfaceC1394j interfaceC1394j) {
        C3.l.f(interfaceC1394j, "upstream");
        this.f14192n = interfaceC1394j;
        C1392h u4 = interfaceC1394j.u();
        this.f14193o = u4;
        C c5 = u4.f14153n;
        this.f14194p = c5;
        this.f14195q = c5 != null ? c5.f14116b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r3 == r5.f14116b) goto L15;
     */
    @Override // r4.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long G(r4.C1392h r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            C3.l.f(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L76
            boolean r3 = r8.f14196r
            r3 = r3 ^ 1
            if (r3 == 0) goto L6a
            r4.C r3 = r8.f14194p
            r4.h r4 = r8.f14193o
            if (r3 == 0) goto L31
            r4.C r5 = r4.f14153n
            if (r3 != r5) goto L25
            int r3 = r8.f14195q
            C3.l.c(r5)
            int r5 = r5.f14116b
            if (r3 != r5) goto L25
            goto L31
        L25:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L31:
            if (r2 != 0) goto L34
            return r0
        L34:
            long r0 = r8.f14197s
            r2 = 1
            long r0 = r0 + r2
            r4.j r2 = r8.f14192n
            boolean r0 = r2.n(r0)
            if (r0 != 0) goto L44
            r9 = -1
            return r9
        L44:
            r4.C r0 = r8.f14194p
            if (r0 != 0) goto L52
            r4.C r0 = r4.f14153n
            if (r0 == 0) goto L52
            r8.f14194p = r0
            int r0 = r0.f14116b
            r8.f14195q = r0
        L52:
            long r0 = r4.f14154o
            long r2 = r8.f14197s
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            r4.h r2 = r8.f14193o
            long r4 = r8.f14197s
            r3 = r9
            r6 = r10
            r2.f(r3, r4, r6)
            long r0 = r8.f14197s
            long r0 = r0 + r10
            r8.f14197s = r0
            return r10
        L6a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L76:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = f1.AbstractC0703a.f(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.z.G(r4.h, long):long");
    }

    @Override // r4.H
    public final J a() {
        return this.f14192n.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f14196r = true;
    }
}
