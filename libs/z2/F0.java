package z2;

/* loaded from: classes.dex */
public final /* synthetic */ class F0 implements K0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17819n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ L0 f17820o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f17821p;

    public /* synthetic */ F0(L0 l02, int i5, int i6) {
        this.f17819n = i6;
        this.f17820o = l02;
        this.f17821p = i5;
    }

    @Override // z2.K0
    public final void a(C1912s0 c1912s0) {
        switch (this.f17819n) {
            case 0:
                this.f17820o.f17852g.f17759s.g(AbstractC1913t.s(this.f17821p));
                return;
            default:
                this.f17820o.f17852g.f17759s.F(AbstractC1913t.u(this.f17821p));
                return;
        }
    }
}
