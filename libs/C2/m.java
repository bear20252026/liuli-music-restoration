package C2;

import B2.C0049m;
import C.C0076h;
import N.C0346d;
import N.C0364m;
import N.C0372q;

/* loaded from: classes.dex */
public final class m extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0049m f1218o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r f1219p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ W.c f1220q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ X.s f1221r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ q f1222s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(C0049m c0049m, r rVar, W.g gVar, X.s sVar, q qVar) {
        super(2);
        this.f1218o = c0049m;
        this.f1219p = rVar;
        this.f1220q = gVar;
        this.f1221r = sVar;
        this.f1222s = qVar;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        C0372q c0372q = (C0372q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
            c0372q.S();
        } else {
            C0049m c0049m = this.f1218o;
            boolean i5 = c0372q.i(c0049m);
            r rVar = this.f1219p;
            boolean g5 = i5 | c0372q.g(rVar);
            Object N4 = c0372q.N();
            if (g5 || N4 == C0364m.f5651a) {
                N4 = new C0076h(this.f1221r, c0049m, rVar, 3);
                c0372q.h0(N4);
            }
            C0346d.c(c0049m, (B3.c) N4, c0372q);
            E3.a.E(c0049m, this.f1220q, V.f.b(-497631156, new l(this.f1222s, 0, c0049m), c0372q), c0372q, 384);
        }
        return o3.z.f13166a;
    }
}
