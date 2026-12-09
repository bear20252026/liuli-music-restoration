package C2;

/* loaded from: classes.dex */
public final class j extends B2.G {

    /* renamed from: g, reason: collision with root package name */
    public final i f1204g;

    /* renamed from: h, reason: collision with root package name */
    public final B3.g f1205h;

    /* renamed from: i, reason: collision with root package name */
    public B3.c f1206i;

    /* renamed from: j, reason: collision with root package name */
    public B3.c f1207j;

    /* renamed from: k, reason: collision with root package name */
    public B3.c f1208k;

    /* renamed from: l, reason: collision with root package name */
    public B3.c f1209l;

    /* renamed from: m, reason: collision with root package name */
    public B3.c f1210m;

    public j(i iVar, String str, V.a aVar) {
        super(iVar, str);
        this.f1204g = iVar;
        this.f1205h = aVar;
    }

    @Override // B2.G
    public final B2.F a() {
        C0115h c0115h = (C0115h) super.a();
        c0115h.f1201y = this.f1206i;
        c0115h.f1202z = this.f1207j;
        c0115h.f1197A = this.f1208k;
        c0115h.f1198B = this.f1209l;
        c0115h.f1199C = this.f1210m;
        return c0115h;
    }

    @Override // B2.G
    public final B2.F b() {
        return new C0115h(this.f1204g, this.f1205h);
    }
}
