package F;

import C3.l;
import C3.m;
import H0.C0205f;
import H0.F;
import H0.G;
import H0.J;
import g0.C0743u;
import g0.InterfaceC0744v;
import java.util.List;
import o3.z;
import y0.AbstractC1753f;

/* loaded from: classes.dex */
public final class g extends m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2079o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h f2080p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(h hVar, int i5) {
        super(1);
        this.f2079o = i5;
        this.f2080p = hVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        G g5;
        switch (this.f2079o) {
            case 0:
                List list = (List) obj;
                h hVar = this.f2080p;
                G g6 = hVar.Q0().f2054n;
                if (g6 != null) {
                    F f5 = g6.f2836a;
                    C0205f c0205f = f5.f2826a;
                    J j5 = hVar.f2082B;
                    InterfaceC0744v interfaceC0744v = hVar.f2089K;
                    g5 = new G(new F(c0205f, J.e(j5, interfaceC0744v != null ? interfaceC0744v.a() : C0743u.f9687g, 0L, null, null, null, 0L, null, 0, 0L, 16777214), f5.f2828c, f5.f2829d, f5.f2830e, f5.f2831f, f5.f2832g, f5.f2833h, f5.f2834i, f5.f2835j), g6.f2837b, g6.f2838c);
                    list.add(g5);
                } else {
                    g5 = null;
                }
                return Boolean.valueOf(g5 != null);
            case 1:
                C0205f c0205f2 = (C0205f) obj;
                h hVar2 = this.f2080p;
                f fVar = hVar2.f2094P;
                if (fVar == null) {
                    f fVar2 = new f(hVar2.f2081A, c0205f2);
                    d dVar = new d(c0205f2, hVar2.f2082B, hVar2.f2083C, hVar2.f2085E, hVar2.f2086F, hVar2.f2087G, hVar2.H, hVar2.I);
                    dVar.c(hVar2.Q0().f2051k);
                    fVar2.f2078d = dVar;
                    hVar2.f2094P = fVar2;
                } else if (!l.a(c0205f2, fVar.f2076b)) {
                    fVar.f2076b = c0205f2;
                    d dVar2 = fVar.f2078d;
                    if (dVar2 != null) {
                        J j6 = hVar2.f2082B;
                        M0.d dVar3 = hVar2.f2083C;
                        int i5 = hVar2.f2085E;
                        boolean z4 = hVar2.f2086F;
                        int i6 = hVar2.f2087G;
                        int i7 = hVar2.H;
                        List list2 = hVar2.I;
                        dVar2.f2041a = c0205f2;
                        dVar2.f2042b = j6;
                        dVar2.f2043c = dVar3;
                        dVar2.f2044d = i5;
                        dVar2.f2045e = z4;
                        dVar2.f2046f = i6;
                        dVar2.f2047g = i7;
                        dVar2.f2048h = list2;
                        dVar2.f2052l = null;
                        dVar2.f2054n = null;
                        dVar2.f2056p = -1;
                        dVar2.f2055o = -1;
                        z zVar = z.f13166a;
                    }
                }
                AbstractC1753f.o(hVar2);
                AbstractC1753f.n(hVar2);
                AbstractC1753f.m(hVar2);
                return Boolean.TRUE;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                h hVar3 = this.f2080p;
                f fVar3 = hVar3.f2094P;
                if (fVar3 == null) {
                    return Boolean.FALSE;
                }
                B3.c cVar = hVar3.f2090L;
                if (cVar != null) {
                    cVar.invoke(fVar3);
                }
                f fVar4 = hVar3.f2094P;
                if (fVar4 != null) {
                    fVar4.f2077c = booleanValue;
                }
                AbstractC1753f.o(hVar3);
                AbstractC1753f.n(hVar3);
                AbstractC1753f.m(hVar3);
                return Boolean.TRUE;
        }
    }
}
