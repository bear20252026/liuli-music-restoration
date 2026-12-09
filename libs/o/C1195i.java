package o;

import w0.AbstractC1623Q;
import w0.AbstractC1624S;

/* renamed from: o.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1195i extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ AbstractC1624S[] f12929o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1196j f12930p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f12931q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f12932r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1195i(AbstractC1624S[] abstractC1624SArr, C1196j c1196j, int i5, int i6) {
        super(1);
        this.f12929o = abstractC1624SArr;
        this.f12930p = c1196j;
        this.f12931q = i5;
        this.f12932r = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        AbstractC1623Q abstractC1623Q = (AbstractC1623Q) obj;
        for (AbstractC1624S abstractC1624S : this.f12929o) {
            if (abstractC1624S != null) {
                long a5 = this.f12930p.f12933a.f12942b.a(q0.c.d(abstractC1624S.f16034n, abstractC1624S.f16035o), q0.c.d(this.f12931q, this.f12932r), T0.k.f7205n);
                AbstractC1623Q.d(abstractC1623Q, abstractC1624S, (int) (a5 >> 32), (int) (a5 & 4294967295L));
            }
        }
        return o3.z.f13166a;
    }
}
