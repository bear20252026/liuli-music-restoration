package s;

/* renamed from: s.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1405J extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f14293o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC1412Q f14294p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1405J(AbstractC1412Q abstractC1412Q, int i5) {
        super(0);
        this.f14293o = i5;
        this.f14294p = abstractC1412Q;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f14293o) {
            case 0:
                P3.k kVar = this.f14294p.f14348G;
                if (kVar != null) {
                    kVar.p(C1448s.f14541a);
                }
                return o3.z.f13166a;
            default:
                return Boolean.valueOf(!this.f14294p.Z0());
        }
    }
}
