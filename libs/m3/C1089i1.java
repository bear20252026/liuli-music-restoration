package m3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import n3.C1159d;

/* renamed from: m3.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1089i1 implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12424n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12425o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1159d f12426p;

    public /* synthetic */ C1089i1(int i5, InterfaceC0341a0 interfaceC0341a0, C1159d c1159d) {
        this.f12424n = i5;
        this.f12425o = interfaceC0341a0;
        this.f12426p = c1159d;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12424n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    c0372q.X(260609320);
                    Object N4 = c0372q.N();
                    if (N4 == C0364m.f5651a) {
                        N4 = new l3.H(13, this.f12425o);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    K.P.e((B3.a) N4, null, false, null, null, null, null, null, null, V.f.b(-522172205, new C1084h(this.f12426p, 5), c0372q), c0372q, 805306374, 510);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    c0372q2.X(260587714);
                    Object N5 = c0372q2.N();
                    if (N5 == C0364m.f5651a) {
                        N5 = new l3.H(16, this.f12425o);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    K.P.e((B3.a) N5, null, false, null, null, null, null, null, null, V.f.b(-1005922596, new C1084h(this.f12426p, 7), c0372q2), c0372q2, 805306374, 510);
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    c0372q3.X(753941398);
                    Object N6 = c0372q3.N();
                    if (N6 == C0364m.f5651a) {
                        N6 = new l3.H(22, this.f12425o);
                        c0372q3.h0(N6);
                    }
                    c0372q3.q(false);
                    K.P.e((B3.a) N6, null, false, null, null, null, null, null, null, V.f.b(1442394640, new C1084h(this.f12426p, 12), c0372q3), c0372q3, 805306374, 510);
                }
                return o3.z.f13166a;
        }
    }
}
