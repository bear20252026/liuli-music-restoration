package q;

import N.C0364m;
import N.C0372q;

/* renamed from: q.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1352v extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f13901o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f13902p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ F0.f f13903q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B3.a f13904r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1352v(boolean z4, String str, F0.f fVar, B3.a aVar) {
        super(3);
        this.f13901o = z4;
        this.f13902p = str;
        this.f13903q = fVar;
        this.f13904r = aVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        u.l lVar;
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        c0372q.X(-756081143);
        X x4 = (X) c0372q.l(androidx.compose.foundation.d.f8296a);
        if (x4 instanceof InterfaceC1328c0) {
            c0372q.X(617140216);
            c0372q.q(false);
            lVar = null;
        } else {
            c0372q.X(617248189);
            Object N4 = c0372q.N();
            if (N4 == C0364m.f5651a) {
                N4 = new u.l();
                c0372q.h0(N4);
            }
            lVar = (u.l) N4;
            c0372q.q(false);
        }
        u.l lVar2 = lVar;
        Z.o e5 = androidx.compose.foundation.a.e(Z.l.f7932b, lVar2, x4, this.f13901o, this.f13902p, this.f13903q, this.f13904r);
        c0372q.q(false);
        return e5;
    }
}
