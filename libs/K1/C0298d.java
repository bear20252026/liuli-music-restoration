package K1;

import u1.C1515b;

/* renamed from: K1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0298d extends AbstractC0310p {

    /* renamed from: f, reason: collision with root package name */
    public final long f4512f;

    /* renamed from: g, reason: collision with root package name */
    public final long f4513g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4514h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f4515i;

    public C0298d(u1.g0 g0Var, long j5, long j6) {
        super(g0Var);
        boolean z4 = false;
        if (g0Var.i() != 1) {
            throw new C0299e(0);
        }
        u1.f0 n5 = g0Var.n(0, new u1.f0(), 0L);
        long max = Math.max(0L, j5);
        if (!n5.f15216k && max != 0 && !n5.f15213h) {
            throw new C0299e(1);
        }
        long max2 = j6 == Long.MIN_VALUE ? n5.f15218m : Math.max(0L, j6);
        long j7 = n5.f15218m;
        if (j7 != -9223372036854775807L) {
            max2 = max2 > j7 ? j7 : max2;
            if (max > max2) {
                throw new C0299e(2);
            }
        }
        this.f4512f = max;
        this.f4513g = max2;
        this.f4514h = max2 == -9223372036854775807L ? -9223372036854775807L : max2 - max;
        if (n5.f15214i && (max2 == -9223372036854775807L || (j7 != -9223372036854775807L && max2 == j7))) {
            z4 = true;
        }
        this.f4515i = z4;
    }

    @Override // K1.AbstractC0310p, u1.g0
    public final u1.d0 g(int i5, u1.d0 d0Var, boolean z4) {
        this.f4593e.g(0, d0Var, z4);
        long j5 = d0Var.f15171e - this.f4512f;
        long j6 = this.f4514h;
        d0Var.j(d0Var.f15167a, d0Var.f15168b, 0, j6 == -9223372036854775807L ? -9223372036854775807L : j6 - j5, j5, C1515b.f15146g, false);
        return d0Var;
    }

    @Override // K1.AbstractC0310p, u1.g0
    public final u1.f0 n(int i5, u1.f0 f0Var, long j5) {
        this.f4593e.n(0, f0Var, 0L);
        long j6 = f0Var.f15221p;
        long j7 = this.f4512f;
        f0Var.f15221p = j6 + j7;
        f0Var.f15218m = this.f4514h;
        f0Var.f15214i = this.f4515i;
        long j8 = f0Var.f15217l;
        if (j8 != -9223372036854775807L) {
            long max = Math.max(j8, j7);
            f0Var.f15217l = max;
            long j9 = this.f4513g;
            if (j9 != -9223372036854775807L) {
                max = Math.min(max, j9);
            }
            f0Var.f15217l = max - j7;
        }
        long Q4 = x1.y.Q(j7);
        long j10 = f0Var.f15210e;
        if (j10 != -9223372036854775807L) {
            f0Var.f15210e = j10 + Q4;
        }
        long j11 = f0Var.f15211f;
        if (j11 != -9223372036854775807L) {
            f0Var.f15211f = j11 + Q4;
        }
        return f0Var;
    }
}
