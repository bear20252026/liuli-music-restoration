package C;

import K.C0246h1;
import K.C0267o1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import s.EnumC1418c0;
import s.InterfaceC1461y0;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public final class L0 extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f764o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ u.l f765p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f766q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f767r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(N0 n02, boolean z4, u.l lVar) {
        super(3);
        this.f767r = n02;
        this.f766q = z4;
        this.f765p = lVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.f764o) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q.X(805428266);
                boolean z4 = c0372q.l(AbstractC1819g0.f17541l) == T0.k.f7206o;
                N0 n02 = (N0) this.f767r;
                boolean z5 = ((EnumC1418c0) n02.f778e.getValue()) == EnumC1418c0.f14418n || !z4;
                boolean g5 = c0372q.g(n02);
                Object N4 = c0372q.N();
                Object obj4 = C0364m.f5651a;
                if (g5 || N4 == obj4) {
                    N4 = new B2.b0(3, n02);
                    c0372q.h0(N4);
                }
                InterfaceC0341a0 U4 = C0346d.U((B3.c) N4, c0372q);
                Object N5 = c0372q.N();
                if (N5 == obj4) {
                    Object rVar = new s.r(new G0(U4, 5));
                    c0372q.h0(rVar);
                    N5 = rVar;
                }
                InterfaceC1461y0 interfaceC1461y0 = (InterfaceC1461y0) N5;
                boolean g6 = c0372q.g(interfaceC1461y0) | c0372q.g(n02);
                Object N6 = c0372q.N();
                if (g6 || N6 == obj4) {
                    N6 = new K0(interfaceC1461y0, n02);
                    c0372q.h0(N6);
                }
                Z.o b5 = androidx.compose.foundation.gestures.a.b(Z.l.f7932b, (K0) N6, (EnumC1418c0) n02.f778e.getValue(), null, this.f766q && n02.f775b.j() != 0.0f, z5, null, this.f765p, null);
                c0372q.q(false);
                return b5;
            default:
                ((Number) obj3).intValue();
                C0267o1.f4082a.a(this.f765p, null, (C0246h1) this.f767r, this.f766q, 0L, (C0372q) obj2, 196608);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(u.l lVar, C0246h1 c0246h1, boolean z4) {
        super(3);
        this.f765p = lVar;
        this.f767r = c0246h1;
        this.f766q = z4;
    }
}
