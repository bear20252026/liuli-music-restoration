package K;

import J.C0221f;
import N.AbstractC0371p0;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0389z;
import N.InterfaceC0341a0;
import g0.C0743u;

/* loaded from: classes.dex */
public abstract class X0 {

    /* renamed from: a, reason: collision with root package name */
    public static final N.V0 f3838a = new AbstractC0371p0(C0291y.f4279x);

    /* renamed from: b, reason: collision with root package name */
    public static final C0389z f3839b = new C0389z(C0291y.f4278w, N.V.f5595s);

    /* renamed from: c, reason: collision with root package name */
    public static final Y0 f3840c;

    /* renamed from: d, reason: collision with root package name */
    public static final Y0 f3841d;

    /* JADX WARN: Type inference failed for: r1v0, types: [N.p0, N.V0] */
    static {
        long j5 = C0743u.f9687g;
        f3840c = new Y0(true, Float.NaN, j5);
        f3841d = new Y0(false, Float.NaN, j5);
    }

    public static final q.X a(float f5, C0372q c0372q, int i5, int i6) {
        q.X y02;
        boolean z4 = true;
        boolean z5 = (i6 & 1) != 0;
        if ((i6 & 2) != 0) {
            f5 = Float.NaN;
        }
        long j5 = C0743u.f9687g;
        c0372q.X(-1280632857);
        if (((Boolean) c0372q.l(f3838a)).booleanValue()) {
            p.A0 a02 = J.v.f3334a;
            InterfaceC0341a0 U4 = C0346d.U(new C0743u(j5), c0372q);
            boolean z6 = (((i5 & 14) ^ 6) > 4 && c0372q.h(z5)) || (i5 & 6) == 4;
            if ((((i5 & 112) ^ 48) <= 32 || !c0372q.d(f5)) && (i5 & 48) != 32) {
                z4 = false;
            }
            boolean z7 = z6 | z4;
            Object N4 = c0372q.N();
            if (z7 || N4 == C0364m.f5651a) {
                N4 = new C0221f(z5, f5, U4);
                c0372q.h0(N4);
            }
            y02 = (C0221f) N4;
        } else {
            y02 = (T0.e.a(f5, Float.NaN) && C0743u.d(j5, j5)) ? z5 ? f3840c : f3841d : new Y0(z5, f5, j5);
        }
        c0372q.q(false);
        return y02;
    }
}
