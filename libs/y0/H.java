package y0;

import w0.AbstractC1623Q;
import z0.C1842s;

/* loaded from: classes.dex */
public final class H extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ K f16991o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ e0 f16992p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f16993q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(K k5, e0 e0Var, long j5) {
        super(0);
        this.f16991o = k5;
        this.f16992p = e0Var;
        this.f16993q = j5;
    }

    @Override // B3.a
    public final Object a() {
        N V0;
        K k5 = this.f16991o;
        AbstractC1623Q abstractC1623Q = null;
        if (AbstractC1753f.p(k5.f17037a)) {
            Y y2 = k5.a().f17112B;
            if (y2 != null) {
                abstractC1623Q = y2.f17062v;
            }
        } else {
            Y y4 = k5.a().f17112B;
            if (y4 != null && (V0 = y4.V0()) != null) {
                abstractC1623Q = V0.f17062v;
            }
        }
        if (abstractC1623Q == null) {
            abstractC1623Q = ((C1842s) this.f16992p).getPlacementScope();
        }
        N V02 = k5.a().V0();
        C3.l.c(V02);
        AbstractC1623Q.e(abstractC1623Q, V02, this.f16993q);
        return o3.z.f13166a;
    }
}
