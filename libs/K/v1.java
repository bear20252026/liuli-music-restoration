package K;

import B2.C0055t;
import N.C0346d;
import N.C0372q;
import e4.AbstractC0691c;
import o3.InterfaceC1230e;
import r.C1368b;

/* loaded from: classes.dex */
public final class v1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4201o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f4202p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f4203q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f4204r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f4205s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f4206t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f4207u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1230e f4208v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Z.o oVar, D1 d12, boolean z4, u.l lVar, B3.f fVar, B3.f fVar2, int i5) {
        super(2);
        this.f4202p = oVar;
        this.f4205s = d12;
        this.f4203q = z4;
        this.f4206t = lVar;
        this.f4207u = fVar;
        this.f4208v = fVar2;
        this.f4204r = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4201o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f4204r | 1);
                B3.f fVar = (B3.f) this.f4207u;
                B3.f fVar2 = (B3.f) this.f4208v;
                A1.d(this.f4202p, (D1) this.f4205s, this.f4203q, (u.l) this.f4206t, fVar, fVar2, (C0372q) obj, c02);
                return o3.z.f13166a;
            case 1:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f4204r | 1);
                C0055t c0055t = (C0055t) ((B3.c) this.f4207u);
                V.a aVar = (V.a) ((B3.e) this.f4208v);
                AbstractC0691c.b((r.n) this.f4205s, (B3.a) this.f4206t, c0055t, this.f4202p, this.f4203q, aVar, (C0372q) obj, c03);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f4204r | 1);
                C1368b c1368b = (C1368b) this.f4206t;
                Z.o oVar = this.f4202p;
                r.o.b((String) this.f4205s, this.f4203q, c1368b, oVar, (B3.f) this.f4207u, (B3.a) this.f4208v, (C0372q) obj, c04);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(String str, boolean z4, C1368b c1368b, Z.o oVar, B3.f fVar, B3.a aVar, int i5) {
        super(2);
        this.f4205s = str;
        this.f4203q = z4;
        this.f4206t = c1368b;
        this.f4202p = oVar;
        this.f4207u = fVar;
        this.f4208v = aVar;
        this.f4204r = i5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(r.n nVar, B3.a aVar, C0055t c0055t, Z.o oVar, boolean z4, V.a aVar2, int i5) {
        super(2);
        this.f4205s = nVar;
        this.f4206t = aVar;
        this.f4207u = c0055t;
        this.f4202p = oVar;
        this.f4203q = z4;
        this.f4208v = aVar2;
        this.f4204r = i5;
    }
}
