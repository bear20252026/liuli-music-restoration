package K;

import N.C0346d;
import N.C0372q;

/* loaded from: classes.dex */
public final class I extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B3.a f3600o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f3601p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f3602q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ H f3603r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u.l f3604s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.e f3605t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f3606u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f3607v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(B3.a aVar, Z.o oVar, boolean z4, H h5, u.l lVar, V.a aVar2, int i5, int i6) {
        super(2);
        this.f3600o = aVar;
        this.f3601p = oVar;
        this.f3602q = z4;
        this.f3603r = h5;
        this.f3604s = lVar;
        this.f3605t = aVar2;
        this.f3606u = i5;
        this.f3607v = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f3606u | 1);
        int i5 = this.f3607v;
        V.a aVar = (V.a) this.f3605t;
        P.c(this.f3600o, this.f3601p, this.f3602q, this.f3603r, this.f3604s, aVar, (C0372q) obj, c02, i5);
        return o3.z.f13166a;
    }
}
