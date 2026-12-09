package K;

import N.C0346d;
import N.C0372q;

/* loaded from: classes.dex */
public final class U0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f3815o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f3816p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f3817q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f3818r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3819s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f3820t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.c f3821u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f3822v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(B3.a aVar, Z.o oVar, long j5, long j6, int i5, float f5, B3.c cVar, int i6) {
        super(2);
        this.f3815o = aVar;
        this.f3816p = oVar;
        this.f3817q = j5;
        this.f3818r = j6;
        this.f3819s = i5;
        this.f3820t = f5;
        this.f3821u = cVar;
        this.f3822v = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f3822v | 1);
        long j5 = this.f3818r;
        int i5 = this.f3819s;
        V0.c(this.f3815o, this.f3816p, this.f3817q, j5, i5, this.f3820t, this.f3821u, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
