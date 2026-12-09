package C2;

import B2.C0049m;
import K.O1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import f1.AbstractC0703a;
import g0.L;
import java.util.List;
import java.util.ListIterator;
import l3.q0;
import l3.w0;
import n3.C1159d;
import o.C1197k;
import v.AbstractC1564j;
import v.P;
import v.Q;
import w.C1597d;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class D extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1164o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1165p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1166q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f1167r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(Object obj, Object obj2, Object obj3, int i5) {
        super(4);
        this.f1164o = i5;
        this.f1166q = obj;
        this.f1165p = obj2;
        this.f1167r = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [N.q] */
    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        C0049m c0049m;
        int i5;
        int i6;
        C0372q c0372q;
        switch (this.f1164o) {
            case 0:
                C1197k c1197k = (C1197k) obj;
                C0049m c0049m2 = (C0049m) obj2;
                C0372q c0372q2 = (C0372q) obj3;
                ((Number) obj4).intValue();
                if (!android.support.v4.media.session.b.d((InterfaceC0341a0) this.f1165p)) {
                    List list = (List) ((U0) this.f1167r).getValue();
                    ListIterator listIterator = list.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            c0049m = listIterator.previous();
                            if (C3.l.a(c0049m2, (C0049m) c0049m)) {
                            }
                        } else {
                            c0049m = 0;
                        }
                    }
                    c0049m2 = c0049m;
                }
                if (c0049m2 != null) {
                    E3.a.E(c0049m2, (W.c) this.f1166q, V.f.b(-1263531443, new l(c0049m2, c1197k), c0372q2), c0372q2, 384);
                }
                return o3.z.f13166a;
            case 1:
                C1597d c1597d = (C1597d) obj;
                int intValue = ((Number) obj2).intValue();
                ?? r9 = (C0372q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i5 = (r9.g(c1597d) ? 4 : 2) | intValue2;
                } else {
                    i5 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i5 |= r9.e(intValue) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && r9.D()) {
                    r9.S();
                } else {
                    int intValue3 = ((Number) ((List) this.f1166q).get(intValue)).intValue();
                    r9.X(-258967782);
                    String str = intValue3 + " 分钟";
                    r9.X(545836180);
                    boolean e5 = r9.e(intValue3);
                    B3.a aVar = (B3.a) this.f1167r;
                    boolean g5 = e5 | r9.g(aVar);
                    Object N4 = r9.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new q0(intValue3, aVar, (InterfaceC0341a0) this.f1165p);
                        r9.h0(N4);
                    }
                    r9.q(false);
                    w0.f(str, false, null, (B3.a) N4, r9, 48);
                    r9.q(false);
                }
                return o3.z.f13166a;
            default:
                C1597d c1597d2 = (C1597d) obj;
                int intValue4 = ((Number) obj2).intValue();
                C0372q c0372q3 = (C0372q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                if ((intValue5 & 6) == 0) {
                    i6 = (c0372q3.g(c1597d2) ? 4 : 2) | intValue5;
                } else {
                    i6 = intValue5;
                }
                if ((intValue5 & 48) == 0) {
                    i6 |= c0372q3.e(intValue4) ? 32 : 16;
                }
                if ((i6 & 147) == 146 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    String str2 = (String) ((List) this.f1166q).get(intValue4);
                    c0372q3.X(2051293069);
                    Z.l lVar = Z.l.f7932b;
                    Z.o d5 = androidx.compose.foundation.layout.d.d(lVar, 1.0f);
                    c0372q3.X(2144381368);
                    B3.c cVar = (B3.c) this.f1165p;
                    boolean g6 = c0372q3.g(cVar) | c0372q3.g(str2);
                    Object N5 = c0372q3.N();
                    if (g6 || N5 == C0364m.f5651a) {
                        N5 = new l4.k(cVar, 6, str2);
                        c0372q3.h0(N5);
                    }
                    c0372q3.q(false);
                    Z.o k5 = androidx.compose.foundation.layout.a.k(e3.d.F(d5, true, (B3.a) N5), 16, 10);
                    Q a5 = P.a(AbstractC1564j.f15674a, Z.b.f7918x, c0372q3, 48);
                    int i7 = c0372q3.f5679P;
                    InterfaceC0365m0 n5 = c0372q3.n();
                    Z.o d6 = Z.a.d(c0372q3, k5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q3.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q3.b0();
                    if (c0372q3.f5678O) {
                        c0372q3.m(c1761n);
                    } else {
                        c0372q3.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q3, a5);
                    C0346d.Y(C1756i.f17173d, c0372q3, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q3.f5678O || !C3.l.a(c0372q3.N(), Integer.valueOf(i7))) {
                        AbstractC0703a.l(i7, c0372q3, i7, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q3, d6);
                    String valueOf = String.valueOf(intValue4 + 1);
                    C1159d c1159d = (C1159d) this.f1167r;
                    long j5 = intValue4 < 3 ? c1159d.f12769b : c1159d.f12773f;
                    long V4 = E3.a.V(15);
                    M0.k kVar = M0.k.f5264u;
                    O1.b(valueOf, androidx.compose.foundation.layout.d.n(lVar, 30), j5, V4, null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 199728, 0, 131024);
                    O1.b(str2, null, intValue4 < 3 ? c1159d.f12771d : c1159d.f12772e, E3.a.V(15), null, intValue4 < 3 ? M0.k.f5263t : M0.k.f5261r, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q3, 3072, 0, 131026);
                    c0372q3.X(-1776733747);
                    if (intValue4 < 3) {
                        c0372q = c0372q3;
                        O1.b("  HOT", null, L.d(4294924890L), E3.a.V(10), null, kVar, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q, 200070, 0, 131026);
                    } else {
                        c0372q = c0372q3;
                    }
                    B1.s.q(c0372q, false, true, false);
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(List list, B3.a aVar, InterfaceC0341a0 interfaceC0341a0) {
        super(4);
        this.f1164o = 1;
        this.f1166q = list;
        this.f1167r = aVar;
        this.f1165p = interfaceC0341a0;
    }
}
