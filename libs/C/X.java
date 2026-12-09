package C;

import N.C0364m;
import N.C0372q;
import a.AbstractC0474a;
import z0.AbstractC1819g0;

/* loaded from: classes.dex */
public final class X extends C3.m implements B3.f {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f828o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f829p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ H0.J f830q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(int i5, int i6, H0.J j5) {
        super(3);
        this.f828o = i5;
        this.f829p = i6;
        this.f830q = j5;
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0372q c0372q = (C0372q) obj2;
        ((Number) obj3).intValue();
        c0372q.X(408240218);
        int i5 = this.f828o;
        int i6 = this.f829p;
        AbstractC0073f0.s(i5, i6);
        Z.l lVar = Z.l.f7932b;
        if (i5 == 1 && i6 == Integer.MAX_VALUE) {
            c0372q.q(false);
            return lVar;
        }
        T0.b bVar = (T0.b) c0372q.l(AbstractC1819g0.f17535f);
        M0.d dVar = (M0.d) c0372q.l(AbstractC1819g0.f17538i);
        T0.k kVar = (T0.k) c0372q.l(AbstractC1819g0.f17541l);
        H0.J j5 = this.f830q;
        boolean g5 = c0372q.g(j5) | c0372q.g(kVar);
        Object N4 = c0372q.N();
        N.V v4 = C0364m.f5651a;
        if (g5 || N4 == v4) {
            N4 = AbstractC0474a.F(j5, kVar);
            c0372q.h0(N4);
        }
        H0.J j6 = (H0.J) N4;
        boolean g6 = c0372q.g(dVar) | c0372q.g(j6);
        Object N5 = c0372q.N();
        if (g6 || N5 == v4) {
            H0.C c5 = j6.f2850a;
            M0.q qVar = c5.f2809f;
            M0.k kVar2 = c5.f2806c;
            if (kVar2 == null) {
                kVar2 = M0.k.f5261r;
            }
            M0.i iVar = c5.f2807d;
            int i7 = iVar != null ? iVar.f5256a : 0;
            M0.j jVar = c5.f2808e;
            N5 = ((M0.e) dVar).b(qVar, kVar2, i7, jVar != null ? jVar.f5257a : 1);
            c0372q.h0(N5);
        }
        N.U0 u02 = (N.U0) N5;
        boolean g7 = c0372q.g(u02.getValue()) | c0372q.g(bVar) | c0372q.g(dVar) | c0372q.g(j5) | c0372q.g(kVar);
        Object N6 = c0372q.N();
        if (g7 || N6 == v4) {
            N6 = Integer.valueOf((int) (x0.a(j6, bVar, dVar, x0.f1088a, 1) & 4294967295L));
            c0372q.h0(N6);
        }
        int intValue = ((Number) N6).intValue();
        boolean g8 = c0372q.g(u02.getValue()) | c0372q.g(bVar) | c0372q.g(dVar) | c0372q.g(j5) | c0372q.g(kVar);
        Object N7 = c0372q.N();
        if (g8 || N7 == v4) {
            StringBuilder sb = new StringBuilder();
            String str = x0.f1088a;
            sb.append(str);
            sb.append('\n');
            sb.append(str);
            N7 = Integer.valueOf((int) (x0.a(j6, bVar, dVar, sb.toString(), 2) & 4294967295L));
            c0372q.h0(N7);
        }
        int intValue2 = ((Number) N7).intValue() - intValue;
        Integer valueOf = i5 == 1 ? null : Integer.valueOf(((i5 - 1) * intValue2) + intValue);
        Integer valueOf2 = i6 != Integer.MAX_VALUE ? Integer.valueOf(((i6 - 1) * intValue2) + intValue) : null;
        Z.o g9 = androidx.compose.foundation.layout.d.g(lVar, valueOf != null ? bVar.y0(valueOf.intValue()) : Float.NaN, valueOf2 != null ? bVar.y0(valueOf2.intValue()) : Float.NaN);
        c0372q.q(false);
        return g9;
    }
}
