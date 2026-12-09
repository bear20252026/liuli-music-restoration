package K;

import N.C0346d;
import N.C0372q;

/* renamed from: K.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0255k1 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0267o1 f4028o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.l f4029p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f4030q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0246h1 f4031r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f4032s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ long f4033t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f4034u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0255k1(C0267o1 c0267o1, u.l lVar, Z.o oVar, C0246h1 c0246h1, boolean z4, long j5, int i5) {
        super(2);
        this.f4028o = c0267o1;
        this.f4029p = lVar;
        this.f4030q = oVar;
        this.f4031r = c0246h1;
        this.f4032s = z4;
        this.f4033t = j5;
        this.f4034u = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f4034u | 1);
        Z.o oVar = this.f4030q;
        C0246h1 c0246h1 = this.f4031r;
        this.f4028o.a(this.f4029p, oVar, c0246h1, this.f4032s, this.f4033t, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
