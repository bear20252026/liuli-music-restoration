package O;

import G.C0185n;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class E extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final E f6129c = new G(1, 0, 2);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        int e5 = c0185n.e(0);
        for (int i5 = 0; i5 < e5; i5++) {
            interfaceC0348e.h();
        }
    }

    @Override // O.G
    public final String b(int i5) {
        return q0.c.p(i5, 0) ? "count" : super.b(i5);
    }
}
