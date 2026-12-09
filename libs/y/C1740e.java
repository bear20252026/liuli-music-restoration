package y;

import N.C0346d;
import N.C0372q;
import r0.InterfaceC1378a;
import v.L;

/* renamed from: y.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1740e extends C3.m implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1378a f16844A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ t.l f16845B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ B3.g f16846C;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ int f16847D;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ int f16848E;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16849o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D f16850p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f16851q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ L f16852r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ m f16853s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f16854t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ float f16855u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Z.f f16856v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ t.g f16857w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ boolean f16858x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ boolean f16859y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ B3.c f16860z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740e(Z.o oVar, C1739d c1739d, L l5, boolean z4, t.g gVar, boolean z5, int i5, float f5, m mVar, InterfaceC1378a interfaceC1378a, B3.c cVar, Z.f fVar, t.l lVar, V.a aVar, int i6, int i7) {
        super(2);
        this.f16851q = oVar;
        this.f16850p = c1739d;
        this.f16852r = l5;
        this.f16858x = z4;
        this.f16857w = gVar;
        this.f16859y = z5;
        this.f16854t = i5;
        this.f16855u = f5;
        this.f16853s = mVar;
        this.f16844A = interfaceC1378a;
        this.f16860z = cVar;
        this.f16856v = fVar;
        this.f16845B = lVar;
        this.f16846C = aVar;
        this.f16847D = i6;
        this.f16848E = i7;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        switch (this.f16849o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f16847D | 1);
                int c03 = C0346d.c0(this.f16848E);
                C1739d c1739d = (C1739d) this.f16850p;
                V.a aVar = (V.a) this.f16846C;
                Z.o oVar = this.f16851q;
                L l5 = this.f16852r;
                boolean z4 = this.f16858x;
                t.g gVar = this.f16857w;
                boolean z5 = this.f16859y;
                int i5 = this.f16854t;
                float f5 = this.f16855u;
                m mVar = this.f16853s;
                e3.d.t(f5, i5, c02, c03, this.f16860z, c0372q, aVar, this.f16856v, oVar, this.f16844A, gVar, this.f16845B, l5, c1739d, mVar, z4, z5);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f16847D | 1);
                int c05 = C0346d.c0(this.f16848E);
                C1739d c1739d2 = (C1739d) this.f16850p;
                V.a aVar2 = (V.a) this.f16846C;
                Z.o oVar2 = this.f16851q;
                L l6 = this.f16852r;
                m mVar2 = this.f16853s;
                int i6 = this.f16854t;
                e3.f.c(this.f16855u, i6, c04, c05, this.f16860z, c0372q, aVar2, this.f16856v, oVar2, this.f16844A, this.f16857w, this.f16845B, l6, c1739d2, mVar2, this.f16858x, this.f16859y);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1740e(C1739d c1739d, Z.o oVar, L l5, m mVar, int i5, float f5, Z.f fVar, t.g gVar, boolean z4, boolean z5, B3.c cVar, InterfaceC1378a interfaceC1378a, t.l lVar, V.a aVar, int i6, int i7) {
        super(2);
        this.f16850p = c1739d;
        this.f16851q = oVar;
        this.f16852r = l5;
        this.f16853s = mVar;
        this.f16854t = i5;
        this.f16855u = f5;
        this.f16856v = fVar;
        this.f16857w = gVar;
        this.f16858x = z4;
        this.f16859y = z5;
        this.f16860z = cVar;
        this.f16844A = interfaceC1378a;
        this.f16845B = lVar;
        this.f16846C = aVar;
        this.f16847D = i6;
        this.f16848E = i7;
    }
}
