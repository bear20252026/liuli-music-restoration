package p;

/* loaded from: classes.dex */
public final class K0 implements E0 {

    /* renamed from: n, reason: collision with root package name */
    public final int f13248n;

    public int a() {
        int i5 = this.f13248n;
        if (i5 == 2) {
            return 10;
        }
        if (i5 == 5) {
            return 11;
        }
        if (i5 == 29) {
            return 12;
        }
        if (i5 == 42) {
            return 16;
        }
        if (i5 != 22) {
            return i5 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    @Override // p.D0
    public r f(long j5, r rVar, r rVar2, r rVar3) {
        return rVar3;
    }

    @Override // p.D0
    public r g(long j5, r rVar, r rVar2, r rVar3) {
        return j5 < ((long) this.f13248n) * 1000000 ? rVar : rVar2;
    }

    @Override // p.E0
    public int j() {
        return this.f13248n;
    }

    @Override // p.E0
    public int l() {
        return 0;
    }
}
