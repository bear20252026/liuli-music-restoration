package K;

import N.C0346d;
import N.C0372q;

/* renamed from: K.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0280t0 extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f4172o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f4173p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f4174q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f4175r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0280t0(long j5, B3.a aVar, boolean z4, int i5) {
        super(2);
        this.f4172o = j5;
        this.f4173p = aVar;
        this.f4174q = z4;
        this.f4175r = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f4175r | 1);
        B3.a aVar = this.f4173p;
        boolean z4 = this.f4174q;
        AbstractC0286v0.c(this.f4172o, aVar, z4, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
