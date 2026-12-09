package K;

import N.C0346d;
import N.C0372q;

/* renamed from: K.p1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0270p1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D1 f4092o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Z.o f4093p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f4094q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0246h1 f4095r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ u.l f4096s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ B3.f f4097t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ B3.f f4098u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f4099v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0270p1(D1 d12, Z.o oVar, boolean z4, C0246h1 c0246h1, u.l lVar, B3.f fVar, B3.f fVar2, int i5) {
        super(2);
        this.f4092o = d12;
        this.f4093p = oVar;
        this.f4094q = z4;
        this.f4095r = c0246h1;
        this.f4096s = lVar;
        this.f4097t = fVar;
        this.f4098u = fVar2;
        this.f4099v = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f4099v | 1);
        C0246h1 c0246h1 = this.f4095r;
        u.l lVar = this.f4096s;
        A1.c(this.f4092o, this.f4093p, this.f4094q, c0246h1, lVar, this.f4097t, this.f4098u, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
