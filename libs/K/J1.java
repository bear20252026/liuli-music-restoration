package K;

import N.C0346d;
import N.C0372q;

/* loaded from: classes.dex */
public final class J1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3645o = 1;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f3646p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f3647q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f3648r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ I1 f3649s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.e f3650t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ u.l f3651u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f3652v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f3653w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J1(Z.o oVar, boolean z4, boolean z5, I1 i12, B3.e eVar, u.l lVar, g0.S s5, int i5) {
        super(2);
        this.f3646p = oVar;
        this.f3647q = z4;
        this.f3648r = z5;
        this.f3649s = i12;
        this.f3650t = eVar;
        this.f3651u = lVar;
        this.f3653w = s5;
        this.f3652v = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3645o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f3652v | 1);
                B3.e eVar = this.f3650t;
                boolean z4 = this.f3648r;
                androidx.compose.material3.a.a(this.f3647q, (B3.c) this.f3653w, this.f3646p, eVar, z4, this.f3649s, this.f3651u, (C0372q) obj, c02);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f3652v | 1);
                B3.e eVar2 = this.f3650t;
                u.l lVar = this.f3651u;
                androidx.compose.material3.a.b(this.f3646p, this.f3647q, this.f3648r, this.f3649s, eVar2, lVar, (g0.S) this.f3653w, (C0372q) obj, c03);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J1(boolean z4, B3.c cVar, Z.o oVar, B3.e eVar, boolean z5, I1 i12, u.l lVar, int i5) {
        super(2);
        this.f3647q = z4;
        this.f3653w = cVar;
        this.f3646p = oVar;
        this.f3650t = eVar;
        this.f3648r = z5;
        this.f3649s = i12;
        this.f3651u = lVar;
        this.f3652v = i5;
    }
}
