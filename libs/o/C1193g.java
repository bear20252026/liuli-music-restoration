package o;

import N.C0346d;
import N.C0372q;
import o3.InterfaceC1230e;
import p.v0;

/* renamed from: o.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1193g extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12918o = 1;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ v0 f12919p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.c f12920q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Z.o f12921r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f12922s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f12923t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f12924u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f12925v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1193g(v0 v0Var, B3.c cVar, Z.o oVar, C1171J c1171j, C1172K c1172k, V.a aVar, int i5) {
        super(2);
        this.f12919p = v0Var;
        this.f12920q = cVar;
        this.f12921r = oVar;
        this.f12923t = c1171j;
        this.f12924u = c1172k;
        this.f12925v = aVar;
        this.f12922s = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12918o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f12922s | 1);
                Z.c cVar = (Z.c) this.f12924u;
                V.a aVar = (V.a) ((B3.g) this.f12925v);
                e3.g.b(this.f12919p, this.f12921r, this.f12920q, cVar, (B3.c) this.f12923t, aVar, (C0372q) obj, c02);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f12922s | 1);
                C1171J c1171j = (C1171J) this.f12923t;
                V.a aVar2 = (V.a) ((B3.f) this.f12925v);
                androidx.compose.animation.a.d(this.f12919p, this.f12920q, this.f12921r, c1171j, (C1172K) this.f12924u, aVar2, (C0372q) obj, c03);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1193g(v0 v0Var, Z.o oVar, B3.c cVar, Z.c cVar2, B3.c cVar3, V.a aVar, int i5) {
        super(2);
        this.f12919p = v0Var;
        this.f12921r = oVar;
        this.f12920q = cVar;
        this.f12924u = cVar2;
        this.f12923t = cVar3;
        this.f12925v = aVar;
        this.f12922s = i5;
    }
}
