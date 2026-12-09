package G;

/* renamed from: G.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0176e extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0184m f2611o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f2612p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f2613q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0176e(InterfaceC0184m interfaceC0184m, boolean z4, boolean z5) {
        super(1);
        this.f2611o = interfaceC0184m;
        this.f2612p = z4;
        this.f2613q = z5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        F0.i iVar = (F0.i) obj;
        long a5 = this.f2611o.a();
        iVar.e(C.f2514c, new B(this.f2612p ? C.V.f821o : C.V.f822p, a5, this.f2613q ? 1 : 3, e3.d.P(a5)));
        return o3.z.f13166a;
    }
}
