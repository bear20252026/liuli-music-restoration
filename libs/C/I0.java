package C;

import B2.C0055t;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0387y;
import N.InterfaceC0341a0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.graphics.Typeface;
import android.text.Spannable;
import f0.C0699c;
import java.util.List;
import java.util.Map;
import p.AbstractC1254i;
import p.C1242c;
import p.C1262m;
import p3.AbstractC1306n;
import p3.C1315w;
import q.C1324a0;
import r.C1368b;
import r.C1375i;
import s.AbstractC1412Q;
import s.C1411P;
import s.C1452u;
import t0.C1500c;
import v.AbstractC1557c;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1618L;

/* loaded from: classes.dex */
public final class I0 extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f742o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f743p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f744q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(B3.a aVar, B3.c cVar) {
        super(3);
        this.f742o = 2;
        this.f744q = aVar;
        this.f743p = cVar;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long d5;
        switch (this.f742o) {
            case 0:
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q.X(-102778667);
                Object N4 = c0372q.N();
                N.V v4 = C0364m.f5651a;
                if (N4 == v4) {
                    C0387y c0387y = new C0387y(C0346d.B(c0372q));
                    c0372q.h0(c0387y);
                    N4 = c0387y;
                }
                InterfaceC0417w interfaceC0417w = ((C0387y) N4).f5790n;
                Object N5 = c0372q.N();
                if (N5 == v4) {
                    N5 = C0346d.Q(null, N.V.f5595s);
                    c0372q.h0(N5);
                }
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N5;
                InterfaceC0341a0 U4 = C0346d.U((B3.c) this.f743p, c0372q);
                u.l lVar = (u.l) this.f744q;
                boolean g5 = c0372q.g(lVar);
                Object N6 = c0372q.N();
                if (g5 || N6 == v4) {
                    N6 = new C0055t(interfaceC0341a0, 3, lVar);
                    c0372q.h0(N6);
                }
                C0346d.c(lVar, (B3.c) N6, c0372q);
                Z.l lVar2 = Z.l.f7932b;
                boolean i5 = c0372q.i(interfaceC0417w) | c0372q.g(lVar) | c0372q.g(U4);
                Object N7 = c0372q.N();
                if (i5 || N7 == v4) {
                    H0 h02 = new H0((S3.c) interfaceC0417w, interfaceC0341a0, (u.l) this.f744q, U4, null);
                    c0372q.h0(h02);
                    N7 = h02;
                }
                Z.o a5 = s0.v.a(lVar2, lVar, (B3.e) N7);
                c0372q.q(false);
                return a5;
            case 1:
                int intValue = ((Number) obj).intValue();
                String str = (String) obj2;
                B2.Z z4 = (B2.Z) obj3;
                C3.l.f(str, "argName");
                C3.l.f(z4, "navType");
                Object obj4 = ((Map) this.f743p).get(str);
                C3.l.c(obj4);
                List<String> list = (List) obj4;
                D2.a aVar = (D2.a) this.f744q;
                aVar.getClass();
                int c5 = AbstractC1254i.c(((z4 instanceof B2.S) || ((W3.a) aVar.f1760o).getDescriptor().l(intValue)) ? 2 : 1);
                if (c5 == 0) {
                    if (list.size() != 1) {
                        throw new IllegalArgumentException(("Expected one value for argument " + str + ", found " + list.size() + "values instead.").toString());
                    }
                    aVar.f1762q = ((String) aVar.f1762q) + '/' + ((String) AbstractC1306n.m0(list));
                } else if (c5 == 1) {
                    for (String str2 : list) {
                        aVar.f1763r = ((String) aVar.f1763r) + (((String) aVar.f1763r).length() == 0 ? "?" : "&") + str + '=' + str2;
                    }
                }
                return o3.z.f13166a;
            case 2:
                C0372q c0372q2 = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q2.X(759876635);
                Object N8 = c0372q2.N();
                N.V v5 = C0364m.f5651a;
                if (N8 == v5) {
                    N8 = C0346d.F((B3.a) this.f744q);
                    c0372q2.h0(N8);
                }
                N.U0 u02 = (N.U0) N8;
                Object N9 = c0372q2.N();
                if (N9 == v5) {
                    N9 = new C1242c(new C0699c(((C0699c) u02.getValue()).f9515a), G.G.f2527b, new C0699c(G.G.f2528c), 8);
                    c0372q2.h0(N9);
                }
                C1242c c1242c = (C1242c) N9;
                o3.z zVar = o3.z.f13166a;
                boolean i6 = c0372q2.i(c1242c);
                Object N10 = c0372q2.N();
                if (i6 || N10 == v5) {
                    N10 = new G.F(u02, c1242c, null);
                    c0372q2.h0(N10);
                }
                C0346d.e((B3.e) N10, c0372q2, zVar);
                C1262m c1262m = c1242c.f13331c;
                boolean g6 = c0372q2.g(c1262m);
                Object N11 = c0372q2.N();
                if (g6 || N11 == v5) {
                    N11 = new C0090o(c1262m, 2);
                    c0372q2.h0(N11);
                }
                Z.o oVar = (Z.o) ((B3.c) this.f743p).invoke((B3.a) N11);
                c0372q2.q(false);
                return oVar;
            case 3:
                H0.C c6 = (H0.C) obj;
                int intValue2 = ((Number) obj2).intValue();
                int intValue3 = ((Number) obj3).intValue();
                M0.q qVar = c6.f2809f;
                M0.k kVar = c6.f2806c;
                if (kVar == null) {
                    kVar = M0.k.f5261r;
                }
                M0.i iVar = c6.f2807d;
                M0.i iVar2 = new M0.i(iVar != null ? iVar.f5256a : 0);
                M0.j jVar = c6.f2808e;
                ((Spannable) this.f743p).setSpan(new K0.b(1, (Typeface) ((B3.g) this.f744q).i(qVar, kVar, iVar2, new M0.j(jVar != null ? jVar.f5257a : 1))), intValue2, intValue3, 33);
                return o3.z.f13166a;
            case 4:
                InterfaceC1618L interfaceC1618L = (InterfaceC1618L) obj;
                AbstractC1624S b5 = ((InterfaceC1615I) obj2).b(((T0.a) obj3).f7189a);
                if (interfaceC1618L.x()) {
                    if (!((Boolean) ((B3.c) this.f743p).invoke(((p.v0) this.f744q).f13534d.getValue())).booleanValue()) {
                        d5 = 0;
                        return interfaceC1618L.l((int) (d5 >> 32), (int) (d5 & 4294967295L), C1315w.f13648n, new P0(b5, 5));
                    }
                }
                d5 = q0.c.d(b5.f16034n, b5.f16035o);
                return interfaceC1618L.l((int) (d5 >> 32), (int) (d5 & 4294967295L), C1315w.f13648n, new P0(b5, 5));
            case AbstractC1557c.f15657f /* 5 */:
                C0372q c0372q3 = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q3.X(-353972293);
                q.Y a6 = ((q.X) this.f743p).a((u.l) this.f744q, c0372q3);
                boolean g7 = c0372q3.g(a6);
                Object N12 = c0372q3.N();
                if (g7 || N12 == C0364m.f5651a) {
                    N12 = new C1324a0(a6);
                    c0372q3.h0(N12);
                }
                C1324a0 c1324a0 = (C1324a0) N12;
                c0372q3.q(false);
                return c1324a0;
            case AbstractC1557c.f15655d /* 6 */:
                C0372q c0372q4 = (C0372q) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    Object N13 = c0372q4.N();
                    if (N13 == C0364m.f5651a) {
                        N13 = new C1375i();
                        c0372q4.h0(N13);
                    }
                    C1375i c1375i = (C1375i) N13;
                    c1375i.f14024a.clear();
                    ((B3.c) this.f743p).invoke(c1375i);
                    c1375i.a((C1368b) this.f744q, c0372q4, 0);
                }
                return o3.z.f13166a;
            default:
                s0.q qVar2 = (s0.q) obj;
                s0.q qVar3 = (s0.q) obj2;
                long j5 = ((C0699c) obj3).f9515a;
                AbstractC1412Q abstractC1412Q = (AbstractC1412Q) this.f743p;
                if (((Boolean) abstractC1412Q.f14345D.invoke(qVar2)).booleanValue()) {
                    if (!abstractC1412Q.I) {
                        if (abstractC1412Q.f14348G == null) {
                            abstractC1412Q.f14348G = q0.c.a(Integer.MAX_VALUE, 6, null);
                        }
                        abstractC1412Q.I = true;
                        AbstractC0419y.s(abstractC1412Q.D0(), null, null, new C1411P(abstractC1412Q, null), 3);
                    }
                    e3.d.B((C1500c) this.f744q, qVar2);
                    long g8 = C0699c.g(qVar3.f14640c, j5);
                    P3.k kVar2 = abstractC1412Q.f14348G;
                    if (kVar2 != null) {
                        kVar2.p(new C1452u(g8));
                    }
                }
                return o3.z.f13166a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ I0(Object obj, int i5, Object obj2) {
        super(3);
        this.f742o = i5;
        this.f743p = obj;
        this.f744q = obj2;
    }
}
