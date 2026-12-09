package O;

import G.C0185n;
import N.C0344c;
import N.C0379u;
import N.E0;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class r extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final r f6174c = new G(0, 2, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        E0 e02 = (E0) c0185n.f(1);
        C0344c c0344c = (C0344c) c0185n.f(0);
        g02.d();
        c0344c.getClass();
        g02.v(e02, e02.a(c0344c));
        g02.j();
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "anchor" : E3.a.N(i5, 1) ? "from" : super.c(i5);
    }
}
