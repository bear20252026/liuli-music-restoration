package p;

/* loaded from: classes.dex */
public final class m0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C3.w f13433o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f13434p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1252h f13435q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C1262m f13436r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.c f13437s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(C3.w wVar, float f5, InterfaceC1252h interfaceC1252h, C1262m c1262m, B3.c cVar) {
        super(1);
        this.f13433o = wVar;
        this.f13434p = f5;
        this.f13435q = interfaceC1252h;
        this.f13436r = c1262m;
        this.f13437s = cVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        long longValue = ((Number) obj).longValue();
        Object obj2 = this.f13433o.f1301n;
        C3.l.c(obj2);
        AbstractC1244d.m((C1258k) obj2, longValue, this.f13434p, this.f13435q, this.f13436r, this.f13437s);
        return o3.z.f13166a;
    }
}
