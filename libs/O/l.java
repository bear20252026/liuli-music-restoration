package O;

import G.C0185n;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class l extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final l f6164c = new G(0, 2, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        ((B3.c) c0185n.f(0)).invoke((N.r) c0185n.f(1));
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "anchor" : E3.a.N(i5, 1) ? "composition" : super.c(i5);
    }
}
