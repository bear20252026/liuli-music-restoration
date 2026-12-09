package O;

import G.C0185n;
import N.A0;
import N.C0344c;
import N.C0346d;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;
import java.util.ArrayList;

/* renamed from: O.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0425e extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final C0425e f6157c = new G(0, 2, 1);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        C0344c c0344c = (C0344c) c0185n.f(0);
        Object f5 = c0185n.f(1);
        if (f5 instanceof A0) {
            ((ArrayList) c0379u.f5730c).add(((A0) f5).f5459a);
        }
        if (g02.f5520n != 0) {
            C0346d.y("Can only append a slot if not current inserting");
            throw null;
        }
        int i5 = g02.f5515i;
        int i6 = g02.f5516j;
        int c5 = g02.c(c0344c);
        int f6 = g02.f(g02.f5508b, g02.p(c5 + 1));
        g02.f5515i = f6;
        g02.f5516j = f6;
        g02.t(1, c5);
        if (i5 >= f6) {
            i5++;
            i6++;
        }
        g02.f5509c[f6] = f5;
        g02.f5515i = i5;
        g02.f5516j = i6;
    }

    @Override // O.G
    public final String c(int i5) {
        return E3.a.N(i5, 0) ? "anchor" : E3.a.N(i5, 1) ? "value" : super.c(i5);
    }
}
