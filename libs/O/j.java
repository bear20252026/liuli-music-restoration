package O;

import G.C0185n;
import N.C0344c;
import N.C0346d;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class j extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final j f6162c = new G(0, 2, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        int i5;
        V.b bVar = (V.b) c0185n.f(0);
        C0344c c0344c = (C0344c) c0185n.f(1);
        C3.l.d(interfaceC0348e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        int c5 = g02.c(c0344c);
        C0346d.W(g02.f5526t < c5);
        J2.a.n0(g02, interfaceC0348e, c5);
        int i6 = g02.f5526t;
        int i7 = g02.f5528v;
        while (i7 >= 0 && !C0346d.m(g02.f5508b, g02.p(i7))) {
            i7 = g02.z(g02.f5508b, i7);
        }
        int i8 = i7 + 1;
        int i9 = 0;
        while (i8 < i6) {
            if (g02.r(i6, i8)) {
                if (C0346d.m(g02.f5508b, g02.p(i8))) {
                    i9 = 0;
                }
                i8++;
            } else {
                i9 += C0346d.m(g02.f5508b, g02.p(i8)) ? 1 : C0346d.o(g02.f5508b, g02.p(i8));
                i8 += g02.q(i8);
            }
        }
        while (true) {
            i5 = g02.f5526t;
            if (i5 >= c5) {
                break;
            }
            if (g02.r(c5, i5)) {
                int i10 = g02.f5526t;
                if (i10 < g02.f5527u && C0346d.m(g02.f5508b, g02.p(i10))) {
                    interfaceC0348e.b(g02.y(g02.f5526t));
                    i9 = 0;
                }
                g02.K();
            } else {
                i9 += g02.F();
            }
        }
        C0346d.W(i5 == c5);
        bVar.f7324a = i9;
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "effectiveNodeIndexOut" : E3.a.N(i5, 1) ? "anchor" : super.c(i5);
    }
}
