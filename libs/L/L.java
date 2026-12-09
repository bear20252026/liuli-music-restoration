package L;

import N.C0346d;
import N.C0372q;

/* loaded from: classes.dex */
public final class L extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f4750o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.e f4751p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f4752q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(long j5, B3.e eVar, int i5) {
        super(2);
        this.f4750o = j5;
        this.f4751p = eVar;
        this.f4752q = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f4752q | 1);
        N.c(this.f4750o, this.f4751p, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
