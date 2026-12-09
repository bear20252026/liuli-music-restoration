package K;

import N.C0346d;
import N.C0372q;

/* renamed from: K.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0294z0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B0 f4288o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f4289p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f4290q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ u.l f4291r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Z.o f4292s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ K1 f4293t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ g0.S f4294u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ float f4295v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ float f4296w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f4297x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f4298y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0294z0(B0 b02, boolean z4, boolean z5, u.l lVar, Z.o oVar, K1 k12, g0.S s5, float f5, float f6, int i5, int i6) {
        super(2);
        this.f4288o = b02;
        this.f4289p = z4;
        this.f4290q = z5;
        this.f4291r = lVar;
        this.f4292s = oVar;
        this.f4293t = k12;
        this.f4294u = s5;
        this.f4295v = f5;
        this.f4296w = f6;
        this.f4297x = i5;
        this.f4298y = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f4297x | 1);
        float f5 = this.f4295v;
        float f6 = this.f4296w;
        this.f4288o.a(this.f4289p, this.f4290q, this.f4291r, this.f4292s, this.f4293t, this.f4294u, f5, f6, (C0372q) obj, c02, this.f4298y);
        return o3.z.f13166a;
    }
}
