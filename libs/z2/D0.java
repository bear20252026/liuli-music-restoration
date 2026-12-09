package z2;

/* loaded from: classes.dex */
public final /* synthetic */ class D0 implements K0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17794n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ L0 f17795o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f17796p;

    public /* synthetic */ D0(L0 l02, long j5, int i5) {
        this.f17794n = i5;
        this.f17795o = l02;
        this.f17796p = j5;
    }

    @Override // z2.K0
    public final void a(C1912s0 c1912s0) {
        switch (this.f17794n) {
            case 0:
                this.f17795o.f17852g.f17759s.s((int) this.f17796p);
                return;
            default:
                this.f17795o.f17852g.f17759s.k(this.f17796p);
                return;
        }
    }
}
