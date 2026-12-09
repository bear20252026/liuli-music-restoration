package O;

import G.C0185n;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class k extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final k f6163c = new G(0, 1, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        C3.l.d(interfaceC0348e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        for (Object obj : (Object[]) c0185n.f(0)) {
            interfaceC0348e.b(obj);
        }
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "nodes" : super.c(i5);
    }
}
