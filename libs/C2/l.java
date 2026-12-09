package C2;

import B2.C0049m;
import K.AbstractC0253k;
import K.AbstractC0268p;
import K.C0290x0;
import K.O1;
import K.T1;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.D0;
import N.InterfaceC0341a0;
import N.InterfaceC0348e;
import N.InterfaceC0365m0;
import N.U0;
import O.C0421a;
import O.C0422b;
import com.liuli.music.R;
import f0.C0699c;
import f1.AbstractC0703a;
import o.C1197k;
import p3.AbstractC1291E;
import r.C1370d;
import s.AbstractC1412Q;
import s.C1450t;
import s.InterfaceC1426g0;
import t0.C1500c;
import v.AbstractC1557c;
import v.AbstractC1564j;
import v.AbstractC1569o;
import v.L;
import v.P;
import v.Q;
import v.S;
import w0.C1654x;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.b0;
import x.C1681B;
import x.C1695P;
import x.C1722w;
import x.C1723x;
import x.InterfaceC1725z;
import y0.C1755h;
import y0.C1756i;
import y0.C1761n;
import y0.InterfaceC1757j;

/* loaded from: classes.dex */
public final class l extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1215o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1216p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1217q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(C0049m c0049m, C1197k c1197k) {
        super(2);
        this.f1215o = 2;
        this.f1217q = c0049m;
        this.f1216p = c1197k;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1215o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    ((q) this.f1216p).f1234y.c((C0049m) this.f1217q, c0372q, 0);
                }
                return o3.z.f13166a;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    E3.a.G((W.c) this.f1216p, (V.a) ((B3.e) this.f1217q), c0372q2, 0);
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    C0049m c0049m = (C0049m) this.f1217q;
                    B2.F f5 = c0049m.f597o;
                    C3.l.d(f5, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                    ((C0115h) f5).f1200x.i((C1197k) this.f1216p, c0049m, c0372q3, 0);
                }
                return o3.z.f13166a;
            case 3:
                C0372q c0372q4 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    String b5 = L.u.b(R.string.m3c_dialog, c0372q4);
                    Z.o m2 = androidx.compose.foundation.layout.d.m((Z.o) this.f1216p, AbstractC0253k.f4016a, Float.NaN, AbstractC0253k.f4017b, Float.NaN);
                    Z.l lVar = Z.l.f7932b;
                    boolean g5 = c0372q4.g(b5);
                    Object N4 = c0372q4.N();
                    if (g5 || N4 == C0364m.f5651a) {
                        N4 = new F0.k(b5, 1);
                        c0372q4.h0(N4);
                    }
                    Z.o i5 = m2.i(F0.j.a(lVar, false, (B3.c) N4));
                    InterfaceC1616J e5 = AbstractC1569o.e(Z.b.f7908n, true);
                    int i6 = c0372q4.f5679P;
                    InterfaceC0365m0 n5 = c0372q4.n();
                    Z.o d5 = Z.a.d(c0372q4, i5);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n = C1756i.f17171b;
                    if (!(c0372q4.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q4.b0();
                    if (c0372q4.f5678O) {
                        c0372q4.m(c1761n);
                    } else {
                        c0372q4.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q4, e5);
                    C0346d.Y(C1756i.f17173d, c0372q4, n5);
                    C1755h c1755h = C1756i.f17175f;
                    if (c0372q4.f5678O || !C3.l.a(c0372q4.N(), Integer.valueOf(i6))) {
                        AbstractC0703a.l(i6, c0372q4, i6, c1755h);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q4, d5);
                    ((B3.e) this.f1217q).invoke(c0372q4, 0);
                    c0372q4.q(true);
                }
                return o3.z.f13166a;
            case 4:
                C0372q c0372q5 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    Z.o i7 = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.d.a(Z.l.f7932b, AbstractC0268p.f4088c, AbstractC0268p.f4089d), (L) this.f1216p);
                    Q a5 = P.a(AbstractC1564j.f15678e, Z.b.f7918x, c0372q5, 54);
                    int i8 = c0372q5.f5679P;
                    InterfaceC0365m0 n6 = c0372q5.n();
                    Z.o d6 = Z.a.d(c0372q5, i7);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n2 = C1756i.f17171b;
                    if (!(c0372q5.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q5.b0();
                    if (c0372q5.f5678O) {
                        c0372q5.m(c1761n2);
                    } else {
                        c0372q5.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q5, a5);
                    C0346d.Y(C1756i.f17173d, c0372q5, n6);
                    C1755h c1755h2 = C1756i.f17175f;
                    if (c0372q5.f5678O || !C3.l.a(c0372q5.N(), Integer.valueOf(i8))) {
                        AbstractC0703a.l(i8, c0372q5, i8, c1755h2);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q5, d6);
                    ((B3.f) this.f1217q).c(S.f15610a, c0372q5, 6);
                    c0372q5.q(true);
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15657f /* 5 */:
                C0372q c0372q6 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q6.D()) {
                    c0372q6.S();
                } else {
                    O1.a(((T1) this.f1216p).f3806j, (V.a) ((B3.e) this.f1217q), c0372q6, 0);
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15655d /* 6 */:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                L.t tVar = ((L.r) this.f1216p).f4821a;
                tVar.f4834j.k(floatValue);
                tVar.f4835k.k(floatValue2);
                ((C3.t) this.f1217q).f1298n = floatValue;
                return o3.z.f13166a;
            case 7:
                C0372q c0372q7 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q7.D()) {
                    c0372q7.S();
                } else {
                    Z.o a6 = F0.j.a(Z.l.f7932b, false, W0.b.f7555s);
                    W0.u uVar = (W0.u) this.f1216p;
                    boolean i9 = c0372q7.i(uVar);
                    Object N5 = c0372q7.N();
                    if (i9 || N5 == C0364m.f5651a) {
                        N5 = new W0.h(uVar, 1);
                        c0372q7.h0(N5);
                    }
                    Z.o H = E3.a.H(androidx.compose.ui.layout.a.e(a6, (B3.c) N5), uVar.getCanCalculatePosition() ? 1.0f : 0.0f);
                    V.a b6 = V.f.b(606497925, new C0290x0(3, (InterfaceC0341a0) ((U0) this.f1217q)), c0372q7);
                    W0.d dVar = W0.d.f7564c;
                    int i10 = c0372q7.f5679P;
                    InterfaceC0365m0 n7 = c0372q7.n();
                    Z.o d7 = Z.a.d(c0372q7, H);
                    InterfaceC1757j.f17178l.getClass();
                    C1761n c1761n3 = C1756i.f17171b;
                    if (!(c0372q7.f5680a instanceof InterfaceC0348e)) {
                        C0346d.K();
                        throw null;
                    }
                    c0372q7.b0();
                    if (c0372q7.f5678O) {
                        c0372q7.m(c1761n3);
                    } else {
                        c0372q7.k0();
                    }
                    C0346d.Y(C1756i.f17174e, c0372q7, dVar);
                    C0346d.Y(C1756i.f17173d, c0372q7, n7);
                    C1755h c1755h3 = C1756i.f17175f;
                    if (c0372q7.f5678O || !C3.l.a(c0372q7.N(), Integer.valueOf(i10))) {
                        AbstractC0703a.l(i10, c0372q7, i10, c1755h3);
                    }
                    C0346d.Y(C1756i.f17172c, c0372q7, d7);
                    b6.invoke(c0372q7, 6);
                    c0372q7.q(true);
                }
                return o3.z.f13166a;
            case 8:
                long j5 = ((C0699c) obj2).f9515a;
                e3.d.B((C1500c) this.f1216p, (s0.q) obj);
                P3.k kVar = ((AbstractC1412Q) this.f1217q).f14348G;
                if (kVar != null) {
                    kVar.p(new C1450t(j5));
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15654c /* 9 */:
                C0372q c0372q8 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q8.D()) {
                    c0372q8.S();
                } else {
                    ((B3.f) this.f1216p).c((androidx.compose.foundation.layout.c) this.f1217q, c0372q8, 0);
                }
                return o3.z.f13166a;
            case AbstractC1557c.f15656e /* 10 */:
                b0 b0Var = (b0) obj;
                long j6 = ((T0.a) obj2).f7189a;
                return ((InterfaceC1616J) this.f1216p).b(b0Var, b0Var.S(o3.z.f13166a, new V.a(-1945019079, new l((V.a) ((B3.f) this.f1217q), 9, new androidx.compose.foundation.layout.c(j6, b0Var)), true)), j6);
            case 11:
                C0372q c0372q9 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q9.D()) {
                    c0372q9.S();
                } else {
                    Boolean bool = (Boolean) ((C1654x) this.f1216p).f16097f.getValue();
                    boolean booleanValue = bool.booleanValue();
                    c0372q9.a0(bool);
                    boolean h5 = c0372q9.h(booleanValue);
                    c0372q9.X(-869707859);
                    if (booleanValue) {
                        ((B3.e) this.f1217q).invoke(c0372q9, 0);
                    } else {
                        if (!(c0372q9.f5690k == 0)) {
                            C0346d.y("No nodes can be emitted before calling dactivateToEndGroup");
                            throw null;
                        }
                        if (!c0372q9.f5678O) {
                            if (h5) {
                                D0 d02 = c0372q9.f5671F;
                                int i11 = d02.f5475g;
                                int i12 = d02.f5476h;
                                C0422b c0422b = c0372q9.f5675L;
                                c0422b.getClass();
                                c0422b.h(false);
                                C0421a c0421a = c0422b.f6143b;
                                c0421a.getClass();
                                c0421a.f6141o.N(O.i.f6161c);
                                C0346d.q(i11, i12, c0372q9.f5697r);
                                c0372q9.f5671F.m();
                            } else {
                                c0372q9.R();
                            }
                        }
                    }
                    c0372q9.q(false);
                    if (c0372q9.f5703x && c0372q9.f5671F.f5477i == c0372q9.f5704y) {
                        c0372q9.f5704y = -1;
                        c0372q9.f5703x = false;
                    }
                    c0372q9.q(false);
                }
                return o3.z.f13166a;
            case 12:
                C0372q c0372q10 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q10.D()) {
                    c0372q10.S();
                } else {
                    C1723x c1723x = (C1723x) this.f1216p;
                    InterfaceC1725z interfaceC1725z = (InterfaceC1725z) c1723x.f16645b.a();
                    C1722w c1722w = (C1722w) this.f1217q;
                    int i13 = c1722w.f16641c;
                    int a7 = interfaceC1725z.a();
                    Object obj3 = c1722w.f16639a;
                    if ((i13 >= a7 || !interfaceC1725z.b(i13).equals(obj3)) && (i13 = interfaceC1725z.c(obj3)) != -1) {
                        c1722w.f16641c = i13;
                    }
                    int i14 = i13;
                    if (i14 != -1) {
                        c0372q10.X(-660479623);
                        AbstractC1291E.g(interfaceC1725z, c1723x.f16644a, i14, c1722w.f16639a, c0372q10, 0);
                        c0372q10.q(false);
                    } else {
                        c0372q10.X(-660272047);
                        c0372q10.q(false);
                    }
                    boolean i15 = c0372q10.i(c1722w);
                    Object N6 = c0372q10.N();
                    if (i15 || N6 == C0364m.f5651a) {
                        N6 = new C1370d(5, c1722w);
                        c0372q10.h0(N6);
                    }
                    C0346d.c(obj3, (B3.c) N6, c0372q10);
                }
                return o3.z.f13166a;
            case 13:
                return (InterfaceC1617K) ((B3.e) this.f1217q).invoke(new C1681B((C1723x) this.f1216p, (b0) obj), new T0.a(((T0.a) obj2).f7189a));
            case 14:
                C0372q c0372q11 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q11.D()) {
                    c0372q11.S();
                } else {
                    W.g B4 = android.support.v4.media.session.b.B(c0372q11);
                    C1695P c1695p = (C1695P) this.f1216p;
                    c1695p.f16561b.setValue(B4);
                    ((B3.f) this.f1217q).c(c1695p, c0372q11, 0);
                }
                return o3.z.f13166a;
            default:
                float floatValue3 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C3.t tVar2 = (C3.t) this.f1216p;
                tVar2.f1298n += ((InterfaceC1426g0) this.f1217q).a(floatValue3 - tVar2.f1298n);
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, int i5, Object obj2) {
        super(2);
        this.f1215o = i5;
        this.f1216p = obj;
        this.f1217q = obj2;
    }
}
