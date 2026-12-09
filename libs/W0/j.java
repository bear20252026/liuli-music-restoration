package W0;

import N.C0346d;
import N.C0372q;
import o3.z;

/* loaded from: classes.dex */
public final class j extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ x f7578o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B3.a f7579p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ y f7580q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.e f7581r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7582s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ int f7583t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(x xVar, B3.a aVar, y yVar, V.a aVar2, int i5, int i6) {
        super(2);
        this.f7578o = xVar;
        this.f7579p = aVar;
        this.f7580q = yVar;
        this.f7581r = aVar2;
        this.f7582s = i5;
        this.f7583t = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int c02 = C0346d.c0(this.f7582s | 1);
        int i5 = this.f7583t;
        V.a aVar = (V.a) this.f7581r;
        k.a(this.f7578o, this.f7579p, this.f7580q, aVar, (C0372q) obj, c02, i5);
        return z.f13166a;
    }
}
