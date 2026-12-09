package C;

import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import z.C1780c;

/* loaded from: classes.dex */
public final class B extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f658o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f659p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f660q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ N0.z f661r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N0.y f662s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ N0.m f663t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ N0.s f664u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ G.P f665v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0417w f666w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ C1780c f667x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(C0081j0 c0081j0, boolean z4, boolean z5, N0.z zVar, N0.y yVar, N0.m mVar, N0.s sVar, G.P p4, InterfaceC0417w interfaceC0417w, C1780c c1780c) {
        super(1);
        this.f658o = c0081j0;
        this.f659p = z4;
        this.f660q = z5;
        this.f661r = zVar;
        this.f662s = yVar;
        this.f663t = mVar;
        this.f664u = sVar;
        this.f665v = p4;
        this.f666w = interfaceC0417w;
        this.f667x = c1780c;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        R0 d5;
        e0.r rVar = (e0.r) obj;
        C0081j0 c0081j0 = this.f658o;
        if (c0081j0.b() != rVar.a()) {
            c0081j0.f920f.setValue(Boolean.valueOf(rVar.a()));
            if (c0081j0.b() && this.f659p && !this.f660q) {
                AbstractC0073f0.j(this.f661r, c0081j0, this.f662s, this.f663t, this.f664u);
            } else {
                AbstractC0073f0.g(c0081j0);
            }
            if (rVar.a() && (d5 = c0081j0.d()) != null) {
                AbstractC0419y.s(this.f666w, null, null, new A(this.f667x, this.f662s, this.f658o, d5, this.f664u, null), 3);
            }
            if (!rVar.a()) {
                this.f665v.g(null);
            }
        }
        return o3.z.f13166a;
    }
}
