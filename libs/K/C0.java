package K;

import N.C0372q;

/* loaded from: classes.dex */
public final class C0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f3467o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f3468p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ u.l f3469q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ K1 f3470r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ g0.S f3471s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(boolean z4, boolean z5, u.l lVar, K1 k12, g0.S s5) {
        super(2);
        this.f3467o = z4;
        this.f3468p = z5;
        this.f3469q = lVar;
        this.f3470r = k12;
        this.f3471s = s5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            B0.f3457a.a(this.f3467o, this.f3468p, this.f3469q, null, this.f3470r, this.f3471s, 0.0f, 0.0f, c0372q, 100663296, 200);
        }
        return o3.z.f13166a;
    }
}
