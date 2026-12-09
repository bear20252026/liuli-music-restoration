package F;

import H0.J;
import a.AbstractC0474a;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static b f2031h;

    /* renamed from: a, reason: collision with root package name */
    public final T0.k f2032a;

    /* renamed from: b, reason: collision with root package name */
    public final J f2033b;

    /* renamed from: c, reason: collision with root package name */
    public final T0.b f2034c;

    /* renamed from: d, reason: collision with root package name */
    public final M0.d f2035d;

    /* renamed from: e, reason: collision with root package name */
    public final J f2036e;

    /* renamed from: f, reason: collision with root package name */
    public float f2037f = Float.NaN;

    /* renamed from: g, reason: collision with root package name */
    public float f2038g = Float.NaN;

    public b(T0.k kVar, J j5, T0.c cVar, M0.d dVar) {
        this.f2032a = kVar;
        this.f2033b = j5;
        this.f2034c = cVar;
        this.f2035d = dVar;
        this.f2036e = AbstractC0474a.F(j5, kVar);
    }

    public final long a(long j5, int i5) {
        int i6;
        float f5 = this.f2038g;
        float f6 = this.f2037f;
        if (Float.isNaN(f5) || Float.isNaN(f6)) {
            float b5 = E3.a.F(c.f2039a, this.f2036e, J2.a.t(0, 0, 15), this.f2034c, this.f2035d, null, 1, 96).b();
            float b6 = E3.a.F(c.f2040b, this.f2036e, J2.a.t(0, 0, 15), this.f2034c, this.f2035d, null, 2, 96).b() - b5;
            this.f2038g = b5;
            this.f2037f = b6;
            f6 = b6;
            f5 = b5;
        }
        if (i5 != 1) {
            int round = Math.round((f6 * (i5 - 1)) + f5);
            i6 = round >= 0 ? round : 0;
            int g5 = T0.a.g(j5);
            if (i6 > g5) {
                i6 = g5;
            }
        } else {
            i6 = T0.a.i(j5);
        }
        return J2.a.s(T0.a.j(j5), T0.a.h(j5), i6, T0.a.g(j5));
    }
}
