package O;

import G.C0185n;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;
import java.util.List;

/* renamed from: O.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0427g extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final C0427g f6159c = new G(0, 2, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        int i5 = ((V.b) c0185n.f(0)).f7324a;
        List list = (List) c0185n.f(1);
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = list.get(i6);
            C3.l.d(interfaceC0348e, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
            int i7 = i5 + i6;
            interfaceC0348e.a(i7, obj);
            interfaceC0348e.c(i7, obj);
        }
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "effectiveNodeIndex" : E3.a.N(i5, 1) ? "nodes" : super.c(i5);
    }
}
