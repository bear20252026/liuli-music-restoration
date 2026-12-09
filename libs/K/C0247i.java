package K;

import N.C0346d;
import N.C0372q;

/* renamed from: K.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0247i extends C3.m implements B3.e {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ long f3982A;

    /* renamed from: B, reason: collision with root package name */
    public final /* synthetic */ float f3983B;

    /* renamed from: C, reason: collision with root package name */
    public final /* synthetic */ W0.q f3984C;

    /* renamed from: D, reason: collision with root package name */
    public final /* synthetic */ int f3985D;

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ int f3986E;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3987o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f3988p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.e f3989q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Z.o f3990r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ B3.e f3991s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.e f3992t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.e f3993u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ B3.e f3994v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ g0.S f3995w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ long f3996x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ long f3997y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ long f3998z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0247i(B3.a aVar, V.a aVar2, Z.o oVar, B3.e eVar, B3.e eVar2, B3.e eVar3, B3.e eVar4, g0.S s5, long j5, long j6, long j7, long j8, float f5, W0.q qVar, int i5, int i6, int i7) {
        super(2);
        this.f3987o = i7;
        this.f3988p = aVar;
        this.f3989q = aVar2;
        this.f3990r = oVar;
        this.f3991s = eVar;
        this.f3992t = eVar2;
        this.f3993u = eVar3;
        this.f3994v = eVar4;
        this.f3995w = s5;
        this.f3996x = j5;
        this.f3997y = j6;
        this.f3998z = j7;
        this.f3982A = j8;
        this.f3983B = f5;
        this.f3984C = qVar;
        this.f3985D = i5;
        this.f3986E = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        switch (this.f3987o) {
            case 0:
                ((Number) obj2).intValue();
                int c02 = C0346d.c0(this.f3985D | 1);
                int c03 = C0346d.c0(this.f3986E);
                long j5 = this.f3982A;
                AbstractC0253k.c(this.f3988p, (V.a) this.f3989q, this.f3990r, this.f3991s, this.f3992t, this.f3993u, this.f3994v, this.f3995w, this.f3996x, this.f3997y, this.f3998z, j5, this.f3983B, this.f3984C, c0372q, c02, c03);
                return o3.z.f13166a;
            default:
                ((Number) obj2).intValue();
                int c04 = C0346d.c0(this.f3985D | 1);
                int c05 = C0346d.c0(this.f3986E);
                long j6 = this.f3982A;
                P.a(this.f3988p, (V.a) this.f3989q, this.f3990r, this.f3991s, this.f3992t, this.f3993u, this.f3994v, this.f3995w, this.f3996x, this.f3997y, this.f3998z, j6, this.f3983B, this.f3984C, c0372q, c04, c05);
                return o3.z.f13166a;
        }
    }
}
