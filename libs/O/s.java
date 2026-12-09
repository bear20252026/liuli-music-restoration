package O;

import G.C0185n;
import N.C0344c;
import N.C0346d;
import N.C0379u;
import N.E0;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class s extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final s f6175c = new G(0, 3, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        E0 e02 = (E0) c0185n.f(1);
        C0344c c0344c = (C0344c) c0185n.f(0);
        C0423c c0423c = (C0423c) c0185n.f(2);
        G0 g5 = e02.g();
        try {
            if (!c0423c.f6155p.K()) {
                C0346d.y("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c0423c.f6154o.J(interfaceC0348e, g5, c0379u);
            g5.e(true);
            g02.d();
            c0344c.getClass();
            g02.v(e02, e02.a(c0344c));
            g02.j();
        } catch (Throwable th) {
            g5.e(false);
            throw th;
        }
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "anchor" : E3.a.N(i5, 1) ? "from" : E3.a.N(i5, 2) ? "fixups" : super.c(i5);
    }
}
