package K;

import N.C0346d;
import N.C0372q;
import l0.AbstractC0944b;
import m0.C1019H;

/* loaded from: classes.dex */
public final class K extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AbstractC0944b f3654o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f3655p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z.o f3656q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ long f3657r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3658s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(C1019H c1019h, String str, Z.o oVar, long j5, int i5) {
        super(2);
        this.f3654o = c1019h;
        this.f3655p = str;
        this.f3656q = oVar;
        this.f3657r = j5;
        this.f3658s = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f3658s | 1);
        String str = this.f3655p;
        L.b((C1019H) this.f3654o, str, this.f3656q, this.f3657r, (C0372q) obj, c02);
        return o3.z.f13166a;
    }
}
