package O;

import G.C0185n;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class u extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final u f6177c = new G(3, 0, 2);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        interfaceC0348e.e(c0185n.e(0), c0185n.e(1), c0185n.e(2));
    }

    @Override // O.G
    public final String b(int i5) {
        return q0.c.p(i5, 0) ? "from" : q0.c.p(i5, 1) ? "to" : q0.c.p(i5, 2) ? "count" : super.b(i5);
    }
}
