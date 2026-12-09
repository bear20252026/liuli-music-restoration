package O;

import G.C0185n;
import N.C0343b0;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* renamed from: O.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0426f extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final C0426f f6158c = new G(0, 2, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        V.b bVar = (V.b) c0185n.f(1);
        int i5 = bVar != null ? bVar.f7324a : 0;
        C0421a c0421a = (C0421a) c0185n.f(0);
        if (i5 > 0) {
            interfaceC0348e = new C0343b0(interfaceC0348e, i5);
        }
        c0421a.H(interfaceC0348e, g02, c0379u);
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "changes" : E3.a.N(i5, 1) ? "effectiveNodeIndex" : super.c(i5);
    }
}
