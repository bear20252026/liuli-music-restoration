package y0;

/* loaded from: classes.dex */
public final class X extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17097o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Y f17098p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.n f17099q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1751d f17100r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f17101s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ r f17102t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f17103u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ boolean f17104v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f17105w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X(Y y2, Z.n nVar, C1751d c1751d, long j5, r rVar, boolean z4, boolean z5, float f5, int i5) {
        super(0);
        this.f17097o = i5;
        this.f17098p = y2;
        this.f17099q = nVar;
        this.f17100r = c1751d;
        this.f17101s = j5;
        this.f17102t = rVar;
        this.f17103u = z4;
        this.f17104v = z5;
        this.f17105w = f5;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f17097o) {
            case 0:
                Z.n e5 = AbstractC1753f.e(this.f17099q, this.f17100r.b());
                boolean z4 = this.f17104v;
                Y y2 = this.f17098p;
                C1751d c1751d = this.f17100r;
                long j5 = this.f17101s;
                r rVar = this.f17102t;
                boolean z5 = this.f17103u;
                if (e5 == null) {
                    y2.c1(c1751d, j5, rVar, z5, z4);
                } else {
                    y2.getClass();
                    float f5 = this.f17105w;
                    rVar.d(e5, f5, z4, new X(y2, e5, c1751d, j5, rVar, z5, z4, f5, 0));
                }
                return o3.z.f13166a;
            default:
                this.f17098p.o1(AbstractC1753f.e(this.f17099q, this.f17100r.b()), this.f17100r, this.f17101s, this.f17102t, this.f17103u, this.f17104v, this.f17105w);
                return o3.z.f13166a;
        }
    }
}
