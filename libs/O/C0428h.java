package O;

import G.C0185n;
import N.AbstractC0375s;
import N.C0346d;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;
import N.Y;

/* renamed from: O.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0428h extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final C0428h f6160c = new G(0, 4, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        Y y2 = (Y) c0185n.f(2);
        AbstractC0375s abstractC0375s = (AbstractC0375s) c0185n.f(1);
        abstractC0375s.j(y2);
        C0346d.z("Could not resolve state for movable content");
        throw null;
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "resolvedState" : E3.a.N(i5, 1) ? "resolvedCompositionContext" : E3.a.N(i5, 2) ? "from" : E3.a.N(i5, 3) ? "to" : super.c(i5);
    }
}
