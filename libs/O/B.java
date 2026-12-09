package O;

import G.C0185n;
import N.A0;
import N.C0346d;
import N.C0374r0;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class B extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final B f6126c = new G(1, 0, 2);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        int e5 = c0185n.e(0);
        int o5 = g02.o();
        int i5 = g02.f5528v;
        int H = g02.H(g02.f5508b, g02.p(i5));
        int f5 = g02.f(g02.f5508b, g02.p(i5 + 1));
        for (int max = Math.max(H, f5 - e5); max < f5; max++) {
            Object obj = g02.f5509c[g02.g(max)];
            if (obj instanceof A0) {
                c0379u.h(((A0) obj).f5459a, o5 - max, -1, -1);
            } else if (obj instanceof C0374r0) {
                ((C0374r0) obj).d();
            }
        }
        C0346d.W(e5 > 0);
        int i6 = g02.f5528v;
        int H2 = g02.H(g02.f5508b, g02.p(i6));
        int f6 = g02.f(g02.f5508b, g02.p(i6 + 1)) - e5;
        C0346d.W(f6 >= H2);
        g02.E(f6, e5, i6);
        int i7 = g02.f5515i;
        if (i7 >= H2) {
            g02.f5515i = i7 - e5;
        }
    }

    @Override // O.G
    public final String b(int i5) {
        return q0.c.p(i5, 0) ? "count" : super.b(i5);
    }
}
