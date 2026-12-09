package C;

import H0.C0205f;

/* loaded from: classes.dex */
public final class I extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ N0.E f733o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N0.y f734p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f735q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f736r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ N0.m f737s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0081j0 f738t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ N0.s f739u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ G.P f740v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ e0.o f741w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(N0.E e5, N0.y yVar, boolean z4, boolean z5, N0.m mVar, C0081j0 c0081j0, N0.s sVar, G.P p4, e0.o oVar) {
        super(1);
        this.f733o = e5;
        this.f734p = yVar;
        this.f735q = z4;
        this.f736r = z5;
        this.f737s = mVar;
        this.f738t = c0081j0;
        this.f739u = sVar;
        this.f740v = p4;
        this.f741w = oVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        String str;
        int i5 = 2;
        F0.i iVar = (F0.i) obj;
        C0205f c0205f = this.f733o.f5839a;
        I3.d[] dVarArr = F0.s.f2218a;
        F0.t tVar = F0.p.f2212x;
        I3.d[] dVarArr2 = F0.s.f2218a;
        I3.d dVar = dVarArr2[16];
        tVar.a(iVar, c0205f);
        N0.y yVar = this.f734p;
        long j5 = yVar.f5907b;
        F0.t tVar2 = F0.p.f2213y;
        I3.d dVar2 = dVarArr2[17];
        tVar2.a(iVar, new H0.I(j5));
        o3.z zVar = o3.z.f13166a;
        boolean z4 = this.f735q;
        if (!z4) {
            iVar.e(F0.p.f2197i, zVar);
        }
        boolean z5 = this.f736r;
        boolean z6 = z4 && !z5;
        F0.t tVar3 = F0.p.f2187F;
        I3.d dVar3 = dVarArr2[23];
        tVar3.a(iVar, Boolean.valueOf(z6));
        C0081j0 c0081j0 = this.f738t;
        F0.s.c(iVar, new C0107z(c0081j0, i5));
        if (z6) {
            iVar.e(F0.h.f2135i, new F0.a(null, new C0107z(c0081j0, iVar)));
            str = null;
            iVar.e(F0.h.f2139m, new F0.a(null, new F(this.f736r, this.f735q, this.f738t, iVar, this.f734p)));
        } else {
            str = null;
        }
        iVar.e(F0.h.f2134h, new F0.a(str, new G(0, this.f739u, this.f734p, this.f740v, this.f738t, this.f735q)));
        N0.m mVar = this.f737s;
        int i6 = mVar.f5885e;
        C0074g c0074g = new C0074g(c0081j0, 1, mVar);
        iVar.e(F0.p.f2214z, new N0.l(i6));
        iVar.e(F0.h.f2140n, new F0.a(str, c0074g));
        iVar.e(F0.h.f2128b, new F0.a(str, new H(c0081j0, this.f741w, z5)));
        G.P p4 = this.f740v;
        iVar.e(F0.h.f2129c, new F0.a(str, new E(p4, 1)));
        if (!H0.I.b(yVar.f5907b)) {
            iVar.e(F0.h.f2141o, new F0.a(str, new E(p4, 2)));
            if (z4 && !z5) {
                iVar.e(F0.h.f2142p, new F0.a(str, new E(p4, 3)));
            }
        }
        if (z4 && !z5) {
            iVar.e(F0.h.f2143q, new F0.a(str, new E(p4, 0)));
        }
        return zVar;
    }
}
