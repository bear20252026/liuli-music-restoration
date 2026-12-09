package K;

import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0373q0;
import N.C0374r0;
import g0.C0743u;

/* loaded from: classes.dex */
public abstract class N {
    static {
        new N.T(C0291y.f4276u);
    }

    public static final void a(C0289x c0289x, C0225a1 c0225a1, T1 t12, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        C0225a1 c0225a12;
        c0372q.Z(-2127166334);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.g(c0289x) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.g(t12) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0372q.i(aVar) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0372q.D()) {
            c0372q.S();
            c0225a12 = c0225a1;
        } else {
            c0372q.U();
            if ((i5 & 1) == 0 || c0372q.B()) {
                c0225a12 = (C0225a1) c0372q.l(AbstractC0228b1.f3872a);
            } else {
                c0372q.S();
                c0225a12 = c0225a1;
            }
            c0372q.r();
            q.X a5 = X0.a(0.0f, c0372q, 0, 7);
            long j5 = c0289x.f4238a;
            boolean f5 = c0372q.f(j5);
            Object N4 = c0372q.N();
            if (f5 || N4 == C0364m.f5651a) {
                N4 = new G.X(j5, C0743u.c(0.4f, j5));
                c0372q.h0(N4);
            }
            C0346d.b(new C0373q0[]{AbstractC0293z.f4286a.a(c0289x), androidx.compose.foundation.d.f8296a.a(a5), J.A.f3241a.a(A.f3424a), AbstractC0228b1.f3872a.a(c0225a12), G.Y.f2591a.a((G.X) N4), U1.f3823a.a(t12)}, V.f.b(-1066563262, new C2.l(t12, 5, aVar), c0372q), c0372q, 56);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new C0250j(c0289x, c0225a12, t12, aVar, i5, 1);
        }
    }
}
