package C;

import N.C0346d;
import N.C0349e0;
import N.C0357i0;
import f0.C0700d;
import s.EnumC1418c0;

/* loaded from: classes.dex */
public final class N0 {

    /* renamed from: f, reason: collision with root package name */
    public static final E.v f773f = J2.a.j0(M0.f769o, C0072f.f867z);

    /* renamed from: a, reason: collision with root package name */
    public final C0349e0 f774a;

    /* renamed from: b, reason: collision with root package name */
    public final C0349e0 f775b = C0346d.N(0.0f);

    /* renamed from: c, reason: collision with root package name */
    public C0700d f776c = C0700d.f9516e;

    /* renamed from: d, reason: collision with root package name */
    public long f777d = H0.I.f2846b;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f778e;

    public N0(EnumC1418c0 enumC1418c0, float f5) {
        this.f774a = C0346d.N(f5);
        this.f778e = C0346d.Q(enumC1418c0, N.V.f5595s);
    }

    public final float a() {
        return this.f774a.j();
    }

    public final void b(EnumC1418c0 enumC1418c0, C0700d c0700d, int i5, int i6) {
        float f5 = i6 - i5;
        this.f775b.k(f5);
        C0700d c0700d2 = this.f776c;
        float f6 = c0700d2.f9517a;
        float f7 = c0700d.f9517a;
        C0349e0 c0349e0 = this.f774a;
        float f8 = c0700d.f9518b;
        if (f7 != f6 || f8 != c0700d2.f9518b) {
            boolean z4 = enumC1418c0 == EnumC1418c0.f14418n;
            if (z4) {
                f7 = f8;
            }
            float f9 = z4 ? c0700d.f9520d : c0700d.f9519c;
            float j5 = c0349e0.j();
            float f10 = i5;
            float f11 = j5 + f10;
            c0349e0.k(c0349e0.j() + ((f9 <= f11 && (f7 >= j5 || f9 - f7 <= f10)) ? (f7 >= j5 || f9 - f7 > f10) ? 0.0f : f7 - j5 : f9 - f11));
            this.f776c = c0700d;
        }
        c0349e0.k(m4.d.p(c0349e0.j(), 0.0f, f5));
    }
}
