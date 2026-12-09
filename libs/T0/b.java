package T0;

import e4.AbstractC0691c;
import f0.C0702f;

/* loaded from: classes.dex */
public interface b {
    default long A(long j5) {
        if (j5 != 9205357640488583168L) {
            return android.support.v4.media.session.b.a(z0(C0702f.d(j5)), z0(C0702f.b(j5)));
        }
        return 9205357640488583168L;
    }

    default float B(float f5) {
        return a() * f5;
    }

    default float L(long j5) {
        if (!n.a(m.b(j5), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = U0.b.f7244a;
        if (r() < 1.03f) {
            return r() * m.c(j5);
        }
        U0.a a5 = U0.b.a(r());
        float c5 = m.c(j5);
        return a5 == null ? r() * c5 : a5.b(c5);
    }

    default int Q(float f5) {
        float B4 = B(f5);
        if (Float.isInfinite(B4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(B4);
    }

    float a();

    default long d0(long j5) {
        if (j5 != 9205357640488583168L) {
            return AbstractC0691c.i(B(g.b(j5)), B(g.a(j5)));
        }
        return 9205357640488583168L;
    }

    default float j0(long j5) {
        if (n.a(m.b(j5), 4294967296L)) {
            return B(L(j5));
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    float r();

    default long s0(float f5) {
        return z(z0(f5));
    }

    default float y0(int i5) {
        return i5 / a();
    }

    default long z(float f5) {
        float[] fArr = U0.b.f7244a;
        if (!(r() >= 1.03f)) {
            return E3.a.d0(f5 / r(), 4294967296L);
        }
        U0.a a5 = U0.b.a(r());
        return E3.a.d0(a5 != null ? a5.a(f5) : f5 / r(), 4294967296L);
    }

    default float z0(float f5) {
        return f5 / a();
    }
}
