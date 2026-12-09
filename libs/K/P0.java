package K;

import N.C0346d;
import N.C0372q;

/* loaded from: classes.dex */
public final class P0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Z.o f3758o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f3759p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f3760q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f3761r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3762s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f3763t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P0(Z.o oVar, long j5, float f5, long j6, int i5, int i6) {
        super(2);
        this.f3758o = oVar;
        this.f3759p = j5;
        this.f3760q = f5;
        this.f3761r = j6;
        this.f3762s = i5;
        this.f3763t = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f3763t | 1);
        long j5 = this.f3759p;
        float f5 = this.f3760q;
        V0.b(this.f3758o, j5, f5, this.f3761r, this.f3762s, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
