package K;

import N.C0346d;
import N.C0372q;
import q.C1351u;

/* renamed from: K.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0287w extends C3.m implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ int f4209A;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f4210o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f4211p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f4212q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ boolean f4213r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g0.S f4214s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ C0265o f4215t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0279t f4216u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C1351u f4217v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ v.L f4218w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ u.l f4219x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ B3.f f4220y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ int f4221z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0287w(B3.a aVar, Z.o oVar, boolean z4, g0.S s5, C0265o c0265o, C0279t c0279t, C1351u c1351u, v.L l5, u.l lVar, V.a aVar2, int i5, int i6, int i7) {
        super(2);
        this.f4210o = i7;
        this.f4211p = aVar;
        this.f4212q = oVar;
        this.f4213r = z4;
        this.f4214s = s5;
        this.f4215t = c0265o;
        this.f4216u = c0279t;
        this.f4217v = c1351u;
        this.f4218w = l5;
        this.f4219x = lVar;
        this.f4220y = aVar2;
        this.f4221z = i5;
        this.f4209A = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        switch (this.f4210o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f4221z | 1);
                int i5 = this.f4209A;
                P.b(this.f4211p, this.f4212q, this.f4213r, this.f4214s, this.f4215t, this.f4216u, this.f4217v, this.f4218w, this.f4219x, (V.a) this.f4220y, c0372q, c02, i5);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c03 = C0346d.c0(this.f4221z | 1);
                int i6 = this.f4209A;
                P.e(this.f4211p, this.f4212q, this.f4213r, this.f4214s, this.f4215t, this.f4216u, this.f4217v, this.f4218w, this.f4219x, (V.a) this.f4220y, c0372q, c03, i6);
                return o3.z.f13166a;
        }
    }
}
