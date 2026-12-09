package z2;

/* renamed from: z2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1915u {

    /* renamed from: g, reason: collision with root package name */
    public static final String f18246g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f18247h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f18248i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f18249j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f18250k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f18251l;

    /* renamed from: a, reason: collision with root package name */
    public final int f18252a;

    /* renamed from: b, reason: collision with root package name */
    public final long f18253b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f18254c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18255d;

    /* renamed from: e, reason: collision with root package name */
    public final C1889g0 f18256e;

    /* renamed from: f, reason: collision with root package name */
    public final x1 f18257f;

    static {
        int i5 = x1.y.f16720a;
        f18246g = Integer.toString(0, 36);
        f18247h = Integer.toString(1, 36);
        f18248i = Integer.toString(2, 36);
        f18249j = Integer.toString(3, 36);
        f18250k = Integer.toString(4, 36);
        f18251l = Integer.toString(5, 36);
    }

    public C1915u(int i5, long j5, C1889g0 c1889g0, x1 x1Var, Object obj, int i6) {
        this.f18252a = i5;
        this.f18253b = j5;
        this.f18256e = c1889g0;
        this.f18257f = x1Var;
        this.f18254c = obj;
        this.f18255d = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static z2.C1915u a(android.os.Bundle r10) {
        /*
            java.lang.String r0 = z2.C1915u.f18246g
            r1 = 0
            int r3 = r10.getInt(r0, r1)
            java.lang.String r0 = z2.C1915u.f18247h
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r10.getLong(r0, r4)
            java.lang.String r0 = z2.C1915u.f18248i
            android.os.Bundle r0 = r10.getBundle(r0)
            r2 = 0
            if (r0 != 0) goto L1c
            r6 = r2
            goto L21
        L1c:
            z2.g0 r0 = z2.C1889g0.a(r0)
            r6 = r0
        L21:
            java.lang.String r0 = z2.C1915u.f18251l
            android.os.Bundle r0 = r10.getBundle(r0)
            if (r0 == 0) goto L2f
            z2.x1 r0 = z2.x1.a(r0)
        L2d:
            r7 = r0
            goto L38
        L2f:
            if (r3 == 0) goto L37
            z2.x1 r0 = new z2.x1
            r0.<init>(r3)
            goto L2d
        L37:
            r7 = r2
        L38:
            java.lang.String r0 = z2.C1915u.f18250k
            int r9 = r10.getInt(r0)
            r0 = 1
            if (r9 == r0) goto L7f
            r0 = 2
            java.lang.String r8 = z2.C1915u.f18249j
            if (r9 == r0) goto L81
            r0 = 3
            if (r9 == r0) goto L53
            r10 = 4
            if (r9 != r10) goto L4d
            goto L7f
        L4d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            throw r10
        L53:
            android.os.IBinder r10 = r10.getBinder(r8)
            if (r10 != 0) goto L5a
            goto L7f
        L5a:
            c3.K r10 = u1.BinderC1520g.a(r10)
            c3.H r0 = c3.AbstractC0582K.j()
        L62:
            int r2 = r10.size()
            if (r1 >= r2) goto L7b
            java.lang.Object r2 = r10.get(r1)
            android.os.Bundle r2 = (android.os.Bundle) r2
            r2.getClass()
            u1.G r2 = u1.G.a(r2)
            r0.a(r2)
            int r1 = r1 + 1
            goto L62
        L7b:
            c3.f0 r2 = r0.h()
        L7f:
            r8 = r2
            goto L8d
        L81:
            android.os.Bundle r10 = r10.getBundle(r8)
            if (r10 != 0) goto L88
            goto L7f
        L88:
            u1.G r2 = u1.G.a(r10)
            goto L7f
        L8d:
            z2.u r10 = new z2.u
            r2 = r10
            r2.<init>(r3, r4, r6, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.C1915u.a(android.os.Bundle):z2.u");
    }
}
