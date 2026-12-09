package L;

import K.O1;
import N.C0346d;
import N.C0372q;
import N.C0373q0;
import N.C0374r0;
import N.C0389z;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import g0.C0743u;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final H0.x f4839a = new H0.x(null, new H0.v());

    public static final void a(long j5, H0.J j6, B3.e eVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-716124955);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.f(j5) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.g(j6) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(eVar) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            C0389z c0389z = O1.f3755a;
            C0346d.b(new C0373q0[]{K.D.f3474a.a(new C0743u(j5)), c0389z.a(((H0.J) c0372q.l(c0389z)).d(j6))}, eVar, c0372q, ((i6 >> 3) & 112) | 8);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new D(j5, j6, eVar, i5, 0);
        }
    }

    public static final String b(int i5, C0372q c0372q) {
        c0372q.l(AndroidCompositionLocals_androidKt.f8489a);
        return ((Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b)).getResources().getString(i5);
    }
}
