package l3;

import N.C0346d;
import N.C0372q;
import g0.C0743u;
import o3.InterfaceC1230e;

/* renamed from: l3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0968j implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f11268n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f11269o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f11270p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f11271q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11272r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f11273s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f11274t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f11275u;

    public /* synthetic */ C0968j(Z.o oVar, g0.S s5, boolean z4, C0743u c0743u, V.a aVar, int i5, int i6) {
        this.f11269o = oVar;
        this.f11273s = s5;
        this.f11270p = z4;
        this.f11274t = c0743u;
        this.f11275u = aVar;
        this.f11271q = i5;
        this.f11272r = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11268n) {
            case 0:
                ((Integer) obj2).intValue();
                e3.d.v((String) this.f11273s, this.f11269o, (String) this.f11274t, this.f11270p, (B3.a) this.f11275u, (C0372q) obj, C0346d.c0(this.f11271q | 1), this.f11272r);
                return o3.z.f13166a;
            default:
                ((Integer) obj2).getClass();
                int c02 = C0346d.c0(this.f11271q | 1);
                int i5 = this.f11272r;
                V.a aVar = (V.a) ((B3.f) this.f11275u);
                e3.d.i(this.f11269o, (g0.S) this.f11273s, this.f11270p, (C0743u) this.f11274t, aVar, (C0372q) obj, c02, i5);
                return o3.z.f13166a;
        }
    }

    public /* synthetic */ C0968j(String str, Z.o oVar, String str2, boolean z4, B3.a aVar, int i5, int i6) {
        this.f11273s = str;
        this.f11269o = oVar;
        this.f11274t = str2;
        this.f11270p = z4;
        this.f11275u = aVar;
        this.f11271q = i5;
        this.f11272r = i6;
    }
}
