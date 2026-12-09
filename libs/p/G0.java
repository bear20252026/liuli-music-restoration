package p;

/* loaded from: classes.dex */
public final class G0 implements D0 {

    /* renamed from: n, reason: collision with root package name */
    public final E0 f13210n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13211o;

    /* renamed from: p, reason: collision with root package name */
    public final long f13212p;

    /* renamed from: q, reason: collision with root package name */
    public final long f13213q;

    public G0(E0 e02, int i5, long j5) {
        this.f13210n = e02;
        this.f13211o = i5;
        this.f13212p = (e02.l() + e02.j()) * 1000000;
        this.f13213q = j5 * 1000000;
    }

    public final long a(long j5) {
        long j6 = j5 + this.f13213q;
        if (j6 <= 0) {
            return 0L;
        }
        long j7 = this.f13212p;
        long j8 = j6 / j7;
        return (this.f13211o == 1 || j8 % ((long) 2) == 0) ? j6 - (j8 * j7) : ((j8 + 1) * j7) - j6;
    }

    @Override // p.D0
    public final boolean b() {
        return true;
    }

    @Override // p.D0
    public final long c(r rVar, r rVar2, r rVar3) {
        return Long.MAX_VALUE;
    }

    public final r d(long j5, r rVar, r rVar2, r rVar3) {
        long j6 = this.f13213q;
        long j7 = j5 + j6;
        long j8 = this.f13212p;
        return j7 > j8 ? this.f13210n.f(j8 - j6, rVar, rVar3, rVar2) : rVar2;
    }

    @Override // p.D0
    public final r f(long j5, r rVar, r rVar2, r rVar3) {
        return this.f13210n.f(a(j5), rVar, rVar2, d(j5, rVar, rVar3, rVar2));
    }

    @Override // p.D0
    public final r g(long j5, r rVar, r rVar2, r rVar3) {
        return this.f13210n.g(a(j5), rVar, rVar2, d(j5, rVar, rVar3, rVar2));
    }
}
