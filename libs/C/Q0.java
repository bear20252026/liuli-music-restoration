package C;

import B2.C0055t;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import a.AbstractC0474a;
import f0.C0699c;
import o.C1210x;
import p.C1264o;
import p3.C1315w;
import v.C1552D;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1618L;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public final class Q0 extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f798o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f799p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Q0(int i5, Object obj) {
        super(3);
        this.f798o = i5;
        this.f799p = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [C.O0, java.lang.Object] */
    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long a5;
        long a6;
        C1315w c1315w = C1315w.f13648n;
        Object obj4 = C0364m.f5651a;
        int i5 = 0;
        Object obj5 = this.f799p;
        switch (this.f798o) {
            case 0:
                long j5 = ((T0.a) obj3).f7189a;
                long j6 = ((O0) obj5).f787f;
                AbstractC1624S b5 = ((InterfaceC1615I) obj2).b(T0.a.a(j5, m4.d.q((int) (j6 >> 32), T0.a.j(j5), T0.a.h(j5)), 0, m4.d.q((int) (j6 & 4294967295L), T0.a.i(j5), T0.a.g(j5)), 0, 10));
                return ((InterfaceC1618L) obj).l(b5.f16034n, b5.f16035o, c1315w, new P0(b5, 0));
            case 1:
                C0372q c0372q = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q.X(1582736677);
                T0.b bVar = (T0.b) c0372q.l(AbstractC1819g0.f17535f);
                M0.d dVar = (M0.d) c0372q.l(AbstractC1819g0.f17538i);
                T0.k kVar = (T0.k) c0372q.l(AbstractC1819g0.f17541l);
                H0.J j7 = (H0.J) obj5;
                boolean g5 = c0372q.g(j7) | c0372q.g(kVar);
                Object N4 = c0372q.N();
                if (g5 || N4 == obj4) {
                    N4 = AbstractC0474a.F(j7, kVar);
                    c0372q.h0(N4);
                }
                H0.J j8 = (H0.J) N4;
                boolean g6 = c0372q.g(dVar) | c0372q.g(j8);
                Object N5 = c0372q.N();
                if (g6 || N5 == obj4) {
                    H0.C c5 = j8.f2850a;
                    M0.q qVar = c5.f2809f;
                    M0.k kVar2 = c5.f2806c;
                    if (kVar2 == null) {
                        kVar2 = M0.k.f5261r;
                    }
                    M0.i iVar = c5.f2807d;
                    int i6 = iVar != null ? iVar.f5256a : 0;
                    M0.j jVar = c5.f2808e;
                    N5 = ((M0.e) dVar).b(qVar, kVar2, i6, jVar != null ? jVar.f5257a : 1);
                    c0372q.h0(N5);
                }
                N.U0 u02 = (N.U0) N5;
                Object N6 = c0372q.N();
                Object obj6 = N6;
                if (N6 == obj4) {
                    Object value = u02.getValue();
                    ?? obj7 = new Object();
                    obj7.f782a = kVar;
                    obj7.f783b = bVar;
                    obj7.f784c = dVar;
                    obj7.f785d = j7;
                    obj7.f786e = value;
                    a6 = x0.a(j7, bVar, dVar, x0.f1088a, 1);
                    obj7.f787f = a6;
                    c0372q.h0(obj7);
                    obj6 = obj7;
                }
                O0 o02 = (O0) obj6;
                Object value2 = u02.getValue();
                if (kVar != o02.f782a || !C3.l.a(bVar, o02.f783b) || !C3.l.a(dVar, o02.f784c) || !C3.l.a(j8, o02.f785d) || !C3.l.a(value2, o02.f786e)) {
                    o02.f782a = kVar;
                    o02.f783b = bVar;
                    o02.f784c = dVar;
                    o02.f785d = j8;
                    o02.f786e = value2;
                    a5 = x0.a(j8, bVar, dVar, x0.f1088a, 1);
                    o02.f787f = a5;
                }
                Z.l lVar = Z.l.f7932b;
                boolean i7 = c0372q.i(o02);
                Object N7 = c0372q.N();
                if (i7 || N7 == obj4) {
                    N7 = new Q0(i5, o02);
                    c0372q.h0(N7);
                }
                Z.o b6 = androidx.compose.ui.layout.a.b(lVar, (B3.f) N7);
                c0372q.q(false);
                return b6;
            case 2:
                Z.o oVar = (Z.o) obj;
                C0372q c0372q2 = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q2.X(1980580247);
                T0.b bVar2 = (T0.b) c0372q2.l(AbstractC1819g0.f17535f);
                Object N8 = c0372q2.N();
                if (N8 == obj4) {
                    N8 = C0346d.Q(new T0.j(0L), N.V.f5595s);
                    c0372q2.h0(N8);
                }
                InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) N8;
                G.P p4 = (G.P) obj5;
                boolean i8 = c0372q2.i(p4);
                Object N9 = c0372q2.N();
                if (i8 || N9 == obj4) {
                    N9 = new C0074g(p4, 3, interfaceC0341a0);
                    c0372q2.h0(N9);
                }
                B3.a aVar = (B3.a) N9;
                boolean g7 = c0372q2.g(bVar2);
                Object N10 = c0372q2.N();
                if (g7 || N10 == obj4) {
                    N10 = new G.V(bVar2, interfaceC0341a0, r0);
                    c0372q2.h0(N10);
                }
                C1264o c1264o = G.G.f2526a;
                Z.o b7 = Z.a.b(oVar, new I0(aVar, (B3.c) N10));
                c0372q2.q(false);
                return b7;
            case 3:
                AbstractC1624S b8 = ((InterfaceC1615I) obj2).b(((T0.a) obj3).f7189a);
                return ((InterfaceC1618L) obj).l(b8.f16034n, b8.f16035o, c1315w, new C0055t(b8, 22, (C1210x) obj5));
            case 4:
                long j9 = ((C0699c) obj3).f9515a;
                ((B3.c) obj5).invoke(new C0699c(((s0.q) obj2).f14640c));
                return o3.z.f13166a;
            default:
                C0372q c0372q3 = (C0372q) obj2;
                ((Number) obj3).intValue();
                c0372q3.X(-1415685722);
                v.X x4 = (v.X) obj5;
                boolean g8 = c0372q3.g(x4);
                Object N11 = c0372q3.N();
                if (g8 || N11 == obj4) {
                    N11 = new C1552D(x4);
                    c0372q3.h0(N11);
                }
                C1552D c1552d = (C1552D) N11;
                c0372q3.q(false);
                return c1552d;
        }
    }
}
