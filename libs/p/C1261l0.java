package p;

/* renamed from: p.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1261l0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3.w f13420o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f13421p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1252h f13422q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ r f13423r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C1262m f13424s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f13425t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.c f13426u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1261l0(C3.w wVar, Object obj, InterfaceC1252h interfaceC1252h, r rVar, C1262m c1262m, float f5, B3.c cVar) {
        super(1);
        this.f13420o = wVar;
        this.f13421p = obj;
        this.f13422q = interfaceC1252h;
        this.f13423r = rVar;
        this.f13424s = c1262m;
        this.f13425t = f5;
        this.f13426u = cVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        long longValue = ((Number) obj).longValue();
        InterfaceC1252h interfaceC1252h = this.f13422q;
        B0 e5 = interfaceC1252h.e();
        Object f5 = interfaceC1252h.f();
        C1259k0 c1259k0 = new C1259k0(0, this.f13424s);
        C1258k c1258k = new C1258k(this.f13421p, e5, this.f13423r, longValue, f5, longValue, c1259k0);
        AbstractC1244d.m(c1258k, longValue, this.f13425t, this.f13422q, this.f13424s, this.f13426u);
        this.f13420o.f1301n = c1258k;
        return o3.z.f13166a;
    }
}
