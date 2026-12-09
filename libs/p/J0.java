package p;

/* loaded from: classes.dex */
public final class J0 implements F0 {

    /* renamed from: n, reason: collision with root package name */
    public final int f13240n;

    /* renamed from: o, reason: collision with root package name */
    public final E0 f13241o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13242p;

    /* renamed from: q, reason: collision with root package name */
    public final long f13243q;

    /* renamed from: r, reason: collision with root package name */
    public final long f13244r;

    public J0(int i5, E0 e02, int i6, long j5) {
        this.f13240n = i5;
        this.f13241o = e02;
        this.f13242p = i6;
        if (i5 < 1) {
            throw new IllegalArgumentException("Iterations count can't be less than 1");
        }
        this.f13243q = (e02.l() + e02.j()) * 1000000;
        this.f13244r = j5 * 1000000;
    }

    public final long a(long j5) {
        long j6 = j5 + this.f13244r;
        if (j6 <= 0) {
            return 0L;
        }
        long j7 = this.f13243q;
        long min = Math.min(j6 / j7, this.f13240n - 1);
        return (this.f13242p == 1 || min % ((long) 2) == 0) ? j6 - (min * j7) : ((min + 1) * j7) - j6;
    }

    @Override // p.D0
    public final long c(r rVar, r rVar2, r rVar3) {
        return (this.f13240n * this.f13243q) - this.f13244r;
    }

    public final r d(long j5, r rVar, r rVar2, r rVar3) {
        long j6 = this.f13244r;
        long j7 = j5 + j6;
        long j8 = this.f13243q;
        return j7 > j8 ? f(j8 - j6, rVar, rVar2, rVar3) : rVar2;
    }

    @Override // p.D0
    public final r f(long j5, r rVar, r rVar2, r rVar3) {
        return this.f13241o.f(a(j5), rVar, rVar2, d(j5, rVar, rVar3, rVar2));
    }

    @Override // p.D0
    public final r g(long j5, r rVar, r rVar2, r rVar3) {
        return this.f13241o.g(a(j5), rVar, rVar2, d(j5, rVar, rVar3, rVar2));
    }
}
