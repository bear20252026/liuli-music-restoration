package u1;

/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: h, reason: collision with root package name */
    public static final String f15162h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f15163i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f15164j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15165k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f15166l;

    /* renamed from: a, reason: collision with root package name */
    public Object f15167a;

    /* renamed from: b, reason: collision with root package name */
    public Object f15168b;

    /* renamed from: c, reason: collision with root package name */
    public int f15169c;

    /* renamed from: d, reason: collision with root package name */
    public long f15170d;

    /* renamed from: e, reason: collision with root package name */
    public long f15171e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f15172f;

    /* renamed from: g, reason: collision with root package name */
    public C1515b f15173g = C1515b.f15146g;

    static {
        int i5 = x1.y.f16720a;
        f15162h = Integer.toString(0, 36);
        f15163i = Integer.toString(1, 36);
        f15164j = Integer.toString(2, 36);
        f15165k = Integer.toString(3, 36);
        f15166l = Integer.toString(4, 36);
    }

    public final long a(int i5, int i6) {
        C1514a a5 = this.f15173g.a(i5);
        if (a5.f15132b != -1) {
            return a5.f15137g[i6];
        }
        return -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(long r10) {
        /*
            r9 = this;
            u1.b r0 = r9.f15173g
            long r1 = r9.f15170d
            r0.getClass()
            r3 = -9223372036854775808
            int r5 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            r6 = -1
            if (r5 == 0) goto L4b
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r5 == 0) goto L1c
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 < 0) goto L1c
            goto L4b
        L1c:
            int r1 = r0.f15156e
        L1e:
            int r2 = r0.f15153b
            if (r1 >= r2) goto L48
            u1.a r5 = r0.a(r1)
            long r7 = r5.f15131a
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L36
            u1.a r5 = r0.a(r1)
            long r7 = r5.f15131a
            int r5 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r5 <= 0) goto L45
        L36:
            u1.a r5 = r0.a(r1)
            int r7 = r5.f15132b
            if (r7 == r6) goto L48
            int r5 = r5.a(r6)
            if (r5 >= r7) goto L45
            goto L48
        L45:
            int r1 = r1 + 1
            goto L1e
        L48:
            if (r1 >= r2) goto L4b
            r6 = r1
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.d0.b(long):int");
    }

    public final int c(long j5) {
        C1515b c1515b = this.f15173g;
        long j6 = this.f15170d;
        int i5 = c1515b.f15153b - 1;
        int i6 = i5 - (c1515b.b(i5) ? 1 : 0);
        while (i6 >= 0 && j5 != Long.MIN_VALUE) {
            C1514a a5 = c1515b.a(i6);
            long j7 = a5.f15131a;
            if (j7 != Long.MIN_VALUE) {
                if (j5 >= j7) {
                    break;
                }
                i6--;
            } else {
                if (j6 != -9223372036854775807L && ((!a5.f15139i || a5.f15132b != -1) && j5 >= j6)) {
                    break;
                }
                i6--;
            }
        }
        if (i6 >= 0) {
            C1514a a6 = c1515b.a(i6);
            int i7 = a6.f15132b;
            if (i7 == -1) {
                return i6;
            }
            for (int i8 = 0; i8 < i7; i8++) {
                int i9 = a6.f15136f[i8];
                if (i9 == 0 || i9 == 1) {
                    return i6;
                }
            }
        }
        return -1;
    }

    public final long d(int i5) {
        return this.f15173g.a(i5).f15131a;
    }

    public final int e(int i5, int i6) {
        C1514a a5 = this.f15173g.a(i5);
        if (a5.f15132b != -1) {
            return a5.f15136f[i6];
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !d0.class.equals(obj.getClass())) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return x1.y.a(this.f15167a, d0Var.f15167a) && x1.y.a(this.f15168b, d0Var.f15168b) && this.f15169c == d0Var.f15169c && this.f15170d == d0Var.f15170d && this.f15171e == d0Var.f15171e && this.f15172f == d0Var.f15172f && x1.y.a(this.f15173g, d0Var.f15173g);
    }

    public final int f(int i5) {
        return this.f15173g.a(i5).a(-1);
    }

    public final long g() {
        return this.f15171e;
    }

    public final boolean h(int i5) {
        C1515b c1515b = this.f15173g;
        return i5 == c1515b.f15153b - 1 && c1515b.b(i5);
    }

    public final int hashCode() {
        Object obj = this.f15167a;
        int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f15168b;
        int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f15169c) * 31;
        long j5 = this.f15170d;
        int i5 = (hashCode2 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f15171e;
        return this.f15173g.hashCode() + ((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.f15172f ? 1 : 0)) * 31);
    }

    public final boolean i(int i5) {
        return this.f15173g.a(i5).f15139i;
    }

    public final void j(Object obj, Object obj2, int i5, long j5, long j6, C1515b c1515b, boolean z4) {
        this.f15167a = obj;
        this.f15168b = obj2;
        this.f15169c = i5;
        this.f15170d = j5;
        this.f15171e = j6;
        this.f15173g = c1515b;
        this.f15172f = z4;
    }
}
