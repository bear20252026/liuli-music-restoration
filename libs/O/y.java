package O;

import G.C0185n;
import N.C0346d;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;

/* loaded from: classes.dex */
public final class y extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final y f6181c = new G(0, 0, 3);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        if (g02.f5520n != 0) {
            C0346d.y("Cannot reset when inserting");
            throw null;
        }
        g02.B();
        g02.f5526t = 0;
        g02.f5527u = g02.m() - g02.f5514h;
        g02.f5515i = 0;
        g02.f5516j = 0;
        g02.f5521o = 0;
    }
}
