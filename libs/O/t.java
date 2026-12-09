package O;

import G.C0185n;
import N.C0344c;
import N.C0346d;
import N.C0379u;
import N.G0;
import N.InterfaceC0348e;
import java.util.ArrayList;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class t extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final t f6176c = new G(1, 0, 2);

    @Override // O.G
    public final void a(C0185n c0185n, InterfaceC0348e interfaceC0348e, G0 g02, C0379u c0379u) {
        C0344c c0344c;
        int c5;
        int e5 = c0185n.e(0);
        if (!(g02.f5520n == 0)) {
            C0346d.y("Cannot move a group while inserting");
            throw null;
        }
        if (!(e5 >= 0)) {
            C0346d.y("Parameter offset is out of bounds");
            throw null;
        }
        if (e5 == 0) {
            return;
        }
        int i5 = g02.f5526t;
        int i6 = g02.f5528v;
        int i7 = g02.f5527u;
        int i8 = i5;
        while (e5 > 0) {
            i8 += C0346d.j(g02.f5508b, g02.p(i8));
            if (i8 > i7) {
                C0346d.y("Parameter offset is out of bounds");
                throw null;
            }
            e5--;
        }
        int j5 = C0346d.j(g02.f5508b, g02.p(i8));
        int f5 = g02.f(g02.f5508b, g02.p(g02.f5526t));
        int f6 = g02.f(g02.f5508b, g02.p(i8));
        int i9 = i8 + j5;
        int f7 = g02.f(g02.f5508b, g02.p(i9));
        int i10 = f7 - f6;
        g02.t(i10, Math.max(g02.f5526t - 1, 0));
        g02.s(j5);
        int[] iArr = g02.f5508b;
        int p4 = g02.p(i9) * 5;
        AbstractC1304l.H(g02.p(i5) * 5, p4, (j5 * 5) + p4, iArr, iArr);
        if (i10 > 0) {
            Object[] objArr = g02.f5509c;
            AbstractC1304l.I(f5, g02.g(f6 + i10), g02.g(f7 + i10), objArr, objArr);
        }
        int i11 = f6 + i10;
        int i12 = i11 - f5;
        int i13 = g02.f5517k;
        int i14 = g02.f5518l;
        int length = g02.f5509c.length;
        int i15 = g02.f5519m;
        int i16 = i5 + j5;
        int i17 = i5;
        while (i17 < i16) {
            int p5 = g02.p(i17);
            int i18 = i16;
            int i19 = i12;
            iArr[(p5 * 5) + 4] = G0.h(G0.h(g02.f(iArr, p5) - i12, i15 < p5 ? 0 : i13, i14, length), g02.f5517k, g02.f5518l, g02.f5509c.length);
            i17++;
            i12 = i19;
            i16 = i18;
            i13 = i13;
            i14 = i14;
        }
        int i20 = i9 + j5;
        int n5 = g02.n();
        int n6 = C0346d.n(g02.f5510d, i9, n5);
        ArrayList arrayList = new ArrayList();
        if (n6 >= 0) {
            while (n6 < g02.f5510d.size() && (c5 = g02.c((c0344c = (C0344c) g02.f5510d.get(n6)))) >= i9 && c5 < i20) {
                arrayList.add(c0344c);
                g02.f5510d.remove(n6);
            }
        }
        int i21 = i5 - i9;
        int size = arrayList.size();
        for (int i22 = 0; i22 < size; i22++) {
            C0344c c0344c2 = (C0344c) arrayList.get(i22);
            int c6 = g02.c(c0344c2) + i21;
            if (c6 >= g02.f5513g) {
                c0344c2.f5608a = -(n5 - c6);
            } else {
                c0344c2.f5608a = c6;
            }
            g02.f5510d.add(C0346d.n(g02.f5510d, c6, n5), c0344c2);
        }
        if (!(!g02.D(i9, j5))) {
            C0346d.y("Unexpectedly removed anchors");
            throw null;
        }
        g02.l(i6, g02.f5527u, i5);
        if (i10 > 0) {
            g02.E(i11, i10, i9 - 1);
        }
    }

    @Override // O.G
    public final String b(int i5) {
        return q0.c.p(i5, 0) ? "offset" : super.b(i5);
    }
}
