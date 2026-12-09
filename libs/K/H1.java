package K;

import N.C0346d;
import N.C0372q;
import N.C0373q0;
import N.C0389z;
import a.AbstractC0474a;
import g0.C0743u;
import q.C1351u;

/* loaded from: classes.dex */
public abstract class H1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0389z f3599a = new C0389z(C0291y.f4281z, N.V.f5595s);

    public static final void a(Z.o oVar, g0.S s5, long j5, long j6, float f5, V.a aVar, C0372q c0372q, int i5, int i6) {
        long a5 = (i6 & 8) != 0 ? AbstractC0293z.a(j5, c0372q) : j6;
        float f6 = (i6 & 16) != 0 ? 0 : f5;
        C0389z c0389z = f3599a;
        float f7 = ((T0.e) c0372q.l(c0389z)).f7195n + f6;
        C0346d.b(new C0373q0[]{D.f3474a.a(new C0743u(a5)), c0389z.a(new T0.e(f7))}, V.f.b(-70914509, new F1(oVar, s5, j5, f7, null, 0, aVar), c0372q), c0372q, 56);
    }

    public static final Z.o b(Z.o oVar, g0.S s5, long j5, C1351u c1351u, float f5) {
        Z.o oVar2 = Z.l.f7932b;
        Z.o i5 = oVar.i(f5 > 0.0f ? androidx.compose.ui.graphics.a.b(oVar2, 0.0f, f5, 0.0f, s5, false, 124895) : oVar2);
        if (c1351u != null) {
            oVar2 = e3.d.E(oVar2, c1351u.f13899a, c1351u.f13900b, s5);
        }
        return AbstractC0474a.n(androidx.compose.foundation.a.b(i5.i(oVar2), j5, s5), s5);
    }

    public static final long c(long j5, float f5, C0372q c0372q) {
        C0289x c0289x = (C0289x) c0372q.l(AbstractC0293z.f4286a);
        boolean booleanValue = ((Boolean) c0372q.l(AbstractC0293z.f4287b)).booleanValue();
        if (!C0743u.d(j5, c0289x.f4253p) || !booleanValue) {
            return j5;
        }
        boolean a5 = T0.e.a(f5, 0);
        long j6 = c0289x.f4253p;
        return a5 ? j6 : g0.L.m(C0743u.c(((((float) Math.log(f5 + 1)) * 4.5f) + 2.0f) / 100.0f, c0289x.f4257t), j6);
    }
}
