package r;

import C.C0086m;
import C.C0088n;
import C.G;
import N.C0372q;
import N.C0374r0;
import X.s;

/* renamed from: r.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1375i {

    /* renamed from: a, reason: collision with root package name */
    public final s f14024a = new s();

    public static void b(C1375i c1375i, C0088n c0088n, boolean z4, B3.a aVar) {
        Z.l lVar = Z.l.f7932b;
        c1375i.getClass();
        c1375i.f14024a.add(new V.a(262103052, new G(1, c0088n, lVar, null, aVar, z4), true));
    }

    public final void a(C1368b c1368b, C0372q c0372q, int i5) {
        c0372q.Z(1320309496);
        int i6 = (i5 & 6) == 0 ? (c0372q.g(c1368b) ? 4 : 2) | i5 : i5;
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(this) ? 32 : 16;
        }
        if ((i6 & 19) == 18 && c0372q.D()) {
            c0372q.S();
        } else {
            s sVar = this.f14024a;
            int size = sVar.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((B3.f) sVar.get(i7)).c(c1368b, c0372q, Integer.valueOf(i6 & 14));
            }
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0086m(this, c1368b, i5, 9);
        }
    }
}
