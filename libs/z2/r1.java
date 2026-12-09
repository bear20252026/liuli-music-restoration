package z2;

import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import c3.AbstractC0582K;
import java.util.List;
import u1.C1518e;
import u1.C1524k;
import v.AbstractC1557c;
import w1.C1659c;

/* loaded from: classes.dex */
public final class r1 implements u1.X {

    /* renamed from: a, reason: collision with root package name */
    public final u1.X f18225a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f18226b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractC0582K f18227c;

    /* renamed from: d, reason: collision with root package name */
    public w1 f18228d;

    /* renamed from: e, reason: collision with root package name */
    public u1.T f18229e;

    public r1(D1.M m2, c3.f0 f0Var, w1 w1Var, u1.T t4, Bundle bundle) {
        this.f18225a = m2;
        this.f18227c = f0Var;
        this.f18228d = w1Var;
        this.f18229e = t4;
        this.f18226b = bundle;
    }

    @Override // u1.X
    public final void A(u1.G g5) {
        H1();
        z1(g5);
    }

    @Override // u1.X
    public final void A0(u1.V v4) {
        H1();
        this.f18225a.A0(new u1.r(this, v4));
    }

    public final void A1(u1.G g5, long j5) {
        this.f18225a.t(g5, j5);
    }

    @Override // u1.X
    public final void B(C1518e c1518e, boolean z4) {
        this.f18225a.B(c1518e, z4);
    }

    @Override // u1.X
    public final void B0() {
        H1();
        o1();
    }

    public final void B1(float f5) {
        this.f18225a.l(f5);
    }

    @Override // u1.X
    public final long C() {
        H1();
        return this.f18225a.C();
    }

    @Override // u1.X
    public final void C0() {
        H1();
        n1();
    }

    public final void C1(u1.J j5) {
        this.f18225a.i0(j5);
    }

    @Override // u1.X
    public final boolean D() {
        H1();
        return this.f18225a.D();
    }

    @Override // u1.X
    public final void D0(long j5, int i5) {
        H1();
        p1(j5, i5);
    }

    public final void D1(u1.m0 m0Var) {
        this.f18225a.u0(m0Var);
    }

    @Override // u1.X
    public final void E() {
        H1();
        R0();
    }

    @Override // u1.X
    public final void E0(float f5) {
        H1();
        F1(f5);
    }

    public final void E1(Surface surface) {
        this.f18225a.q(surface);
    }

    @Override // u1.X
    public final void F(boolean z4) {
        H1();
        this.f18225a.F(z4);
    }

    @Override // u1.X
    public final u1.J F0() {
        H1();
        return this.f18225a.F0();
    }

    public final void F1(float f5) {
        this.f18225a.E0(f5);
    }

    @Override // u1.X
    public final void G() {
        H1();
        this.f18225a.G();
    }

    @Override // u1.X
    public final void G0(List list) {
        H1();
        this.f18225a.G0(list);
    }

    public final void G1() {
        this.f18225a.stop();
    }

    @Override // u1.X
    public final void H(int i5, u1.G g5) {
        H1();
        m1(i5, g5);
    }

    @Override // u1.X
    public final void H0() {
        H1();
        t1();
    }

    public final void H1() {
        x1.c.i(Looper.myLooper() == this.f18225a.O0());
    }

    @Override // u1.X
    public final void I(int i5) {
        H1();
        X0(i5);
    }

    @Override // u1.X
    public final long I0() {
        H1();
        return this.f18225a.I0();
    }

    @Override // u1.X
    public final u1.o0 J() {
        H1();
        return this.f18225a.J();
    }

    @Override // u1.X
    public final long J0() {
        H1();
        return this.f18225a.J0();
    }

    @Override // u1.X
    public final int K() {
        H1();
        return this.f18225a.K();
    }

    @Override // u1.X
    public final boolean K0() {
        H1();
        return this.f18225a.K0();
    }

    @Override // u1.X
    public final long L() {
        H1();
        return this.f18225a.L();
    }

    @Override // u1.X
    public final u1.G L0() {
        H1();
        return this.f18225a.L0();
    }

    @Override // u1.X
    public final boolean M() {
        H1();
        return this.f18225a.M();
    }

    @Override // u1.X
    public final boolean M0(int i5) {
        H1();
        return this.f18225a.M0(i5);
    }

    @Override // u1.X
    public final u1.J N() {
        H1();
        return this.f18225a.N();
    }

    @Override // u1.X
    public final boolean N0() {
        H1();
        return this.f18225a.N0();
    }

    @Override // u1.X
    public final boolean O() {
        H1();
        return this.f18225a.O();
    }

    @Override // u1.X
    public final Looper O0() {
        return this.f18225a.O0();
    }

    @Override // u1.X
    public final long P() {
        H1();
        return this.f18225a.P();
    }

    @Override // u1.X
    public final int P0() {
        H1();
        return this.f18225a.P0();
    }

    @Override // u1.X
    public final int Q() {
        H1();
        return this.f18225a.Q();
    }

    @Override // u1.X
    public final boolean Q0() {
        H1();
        return this.f18225a.Q0();
    }

    @Override // u1.X
    public final C1659c R() {
        H1();
        return Y0();
    }

    public final void R0() {
        this.f18225a.E();
    }

    @Override // u1.X
    public final u1.r0 S() {
        H1();
        return d1();
    }

    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.Object, x1.q] */
    public final A2.r0 S0() {
        int i5;
        u1.P n5 = n();
        int o5 = AbstractC1913t.o(this);
        u1.T h5 = k1.h(this.f18229e, z());
        long j5 = 128;
        int i6 = 0;
        while (true) {
            if (i6 >= h5.e()) {
                long p4 = M0(17) ? AbstractC1913t.p(Y()) : -1L;
                float f5 = j().f15092a;
                float f6 = O() ? f5 : 0.0f;
                Bundle bundle = new Bundle();
                Bundle bundle2 = this.f18226b;
                if (bundle2 != null && !bundle2.isEmpty()) {
                    bundle.putAll(bundle2);
                }
                bundle.putFloat("EXO_SPEED", f5);
                u1.G Z02 = Z0();
                if (Z02 != null) {
                    String str = Z02.f14963a;
                    if (!"".equals(str)) {
                        bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str);
                    }
                }
                boolean M02 = M0(16);
                long I02 = M02 ? I0() : -1L;
                r6 = M02 ? C() : 0L;
                A2.p0 p0Var = new A2.p0();
                p0Var.h(o5, I02, f6, SystemClock.elapsedRealtime());
                p0Var.c(j5);
                p0Var.d(p4);
                p0Var.e(r6);
                p0Var.g(bundle);
                for (int i7 = 0; i7 < this.f18227c.size(); i7++) {
                    C1875b c1875b = (C1875b) this.f18227c.get(i7);
                    v1 v1Var = c1875b.f17989a;
                    if (v1Var != null && c1875b.f17996h && v1Var.f18273a == 0 && C1875b.c(c1875b, this.f18228d, this.f18229e)) {
                        int i8 = c1875b.f17991c;
                        Bundle bundle3 = v1Var.f18275c;
                        if (i8 != 0) {
                            Bundle bundle4 = new Bundle(bundle3);
                            bundle4.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", i8);
                            bundle3 = bundle4;
                        }
                        int i9 = c1875b.f17992d;
                        String str2 = v1Var.f18274b;
                        CharSequence charSequence = c1875b.f17994f;
                        ?? obj = new Object();
                        if (TextUtils.isEmpty(str2)) {
                            throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                        }
                        if (TextUtils.isEmpty(charSequence)) {
                            throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                        }
                        if (i9 == 0) {
                            throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                        }
                        obj.f16700o = str2;
                        obj.f16701p = charSequence;
                        obj.f16699n = i9;
                        obj.m(bundle3);
                        p0Var.a(obj.b());
                    }
                }
                if (n5 != null) {
                    int i10 = n5.f15086n;
                    if (i10 == -110) {
                        i5 = 8;
                    } else if (i10 == -109) {
                        i5 = 11;
                    } else if (i10 != -6) {
                        i5 = 1;
                        if (i10 != -2) {
                            if (i10 != 1) {
                                switch (i10) {
                                    case -107:
                                        i5 = 9;
                                        break;
                                    case -106:
                                        i5 = 7;
                                        break;
                                    case -105:
                                        i5 = 6;
                                        break;
                                    case -104:
                                        i5 = 5;
                                        break;
                                    case -103:
                                        i5 = 4;
                                        break;
                                    case -102:
                                        i5 = 3;
                                        break;
                                    default:
                                        i5 = 0;
                                        break;
                                }
                            } else {
                                i5 = 10;
                            }
                        }
                    } else {
                        i5 = 2;
                    }
                    p0Var.f(i5, n5.getMessage());
                }
                return p0Var.b();
            }
            int d5 = h5.d(i6);
            if (d5 == 1) {
                r6 = 518;
            } else if (d5 == 2) {
                r6 = 16384;
            } else if (d5 == 3) {
                r6 = 1;
            } else if (d5 != 31) {
                switch (d5) {
                    case AbstractC1557c.f15657f /* 5 */:
                        r6 = 256;
                        break;
                    case AbstractC1557c.f15655d /* 6 */:
                    case 7:
                        r6 = 16;
                        break;
                    case 8:
                    case AbstractC1557c.f15654c /* 9 */:
                        r6 = 32;
                        break;
                    case AbstractC1557c.f15656e /* 10 */:
                        r6 = 4096;
                        break;
                    case 11:
                        r6 = 8;
                        break;
                    case 12:
                        r6 = 64;
                        break;
                    case 13:
                        r6 = 4194304;
                        break;
                    case 14:
                        r6 = 2621440;
                        break;
                    case 15:
                        r6 = 262144;
                        break;
                }
            } else {
                r6 = 240640;
            }
            j5 |= r6;
            i6++;
        }
    }

    @Override // u1.X
    public final void T() {
        H1();
        u1();
    }

    public final n1 T0() {
        return new n1(n(), 0, V0(), U0(), U0(), 0, j(), i(), t0(), S(), a1(), 0, M0(18) ? N() : u1.J.f15004J, M0(22) ? U() : 0.0f, M0(21) ? W() : C1518e.f15174g, M0(28) ? R() : C1659c.f16158c, a0(), M0(23) ? o() : 0, i1(), D(), 1, l0(), e(), O(), c(), b1(), J0(), u(), L(), M0(30) ? J() : u1.o0.f15383b, v0());
    }

    @Override // u1.X
    public final float U() {
        H1();
        return e1();
    }

    public final u1.W U0() {
        boolean M02 = M0(16);
        boolean M03 = M0(17);
        return new u1.W(null, M03 ? Y() : 0, M02 ? L0() : null, null, M03 ? Q() : 0, M02 ? I0() : 0L, M02 ? w() : 0L, M02 ? X() : -1, M02 ? h0() : -1);
    }

    @Override // u1.X
    public final void V() {
        H1();
        q1();
    }

    public final y1 V0() {
        boolean M02 = M0(16);
        return new y1(U0(), M02 && r(), SystemClock.elapsedRealtime(), M02 ? o0() : -9223372036854775807L, M02 ? C() : 0L, M02 ? K() : 0, M02 ? x() : 0L, M02 ? v() : -9223372036854775807L, M02 ? P() : -9223372036854775807L, M02 ? w0() : 0L);
    }

    @Override // u1.X
    public final C1518e W() {
        H1();
        return this.f18225a.W();
    }

    public final void W0() {
        this.f18225a.b0();
    }

    @Override // u1.X
    public final int X() {
        H1();
        return this.f18225a.X();
    }

    public final void X0(int i5) {
        this.f18225a.I(i5);
    }

    @Override // u1.X
    public final int Y() {
        H1();
        return this.f18225a.Y();
    }

    public final C1659c Y0() {
        return this.f18225a.R();
    }

    @Override // u1.X
    public final void Z(int i5, boolean z4) {
        H1();
        v1(i5, z4);
    }

    public final u1.G Z0() {
        if (M0(16)) {
            return L0();
        }
        return null;
    }

    public final void a(List list) {
        this.f18225a.n0(list);
    }

    @Override // u1.X
    public final C1524k a0() {
        H1();
        return this.f18225a.a0();
    }

    public final u1.g0 a1() {
        return M0(17) ? p0() : M0(16) ? new q1(this) : u1.g0.f15224a;
    }

    @Override // u1.X
    public final void b() {
        H1();
        this.f18225a.b();
    }

    @Override // u1.X
    public final void b0() {
        H1();
        W0();
    }

    public final u1.J b1() {
        return M0(18) ? F0() : u1.J.f15004J;
    }

    @Override // u1.X
    public final boolean c() {
        H1();
        return this.f18225a.c();
    }

    @Override // u1.X
    public final void c0(u1.V v4) {
        H1();
        k1(v4);
    }

    public final u1.m0 c1() {
        return this.f18225a.v0();
    }

    @Override // u1.X
    public final void d(u1.Q q5) {
        H1();
        this.f18225a.d(q5);
    }

    @Override // u1.X
    public final void d0(int i5, int i6) {
        H1();
        y1(i5, i6);
    }

    public final u1.r0 d1() {
        return this.f18225a.S();
    }

    @Override // u1.X
    public final int e() {
        H1();
        return this.f18225a.e();
    }

    @Override // u1.X
    public final void e0(boolean z4) {
        H1();
        w1(z4);
    }

    public final float e1() {
        return this.f18225a.U();
    }

    @Override // u1.X
    public final void f() {
        H1();
        this.f18225a.f();
    }

    @Override // u1.X
    public final boolean f0() {
        H1();
        return this.f18225a.f0();
    }

    public final void f1() {
        this.f18225a.s0();
    }

    @Override // u1.X
    public final void g(int i5) {
        H1();
        this.f18225a.g(i5);
    }

    @Override // u1.X
    public final void g0(int i5) {
        H1();
        g1(i5);
    }

    public final void g1(int i5) {
        this.f18225a.g0(i5);
    }

    @Override // u1.X
    public final void h() {
        H1();
        this.f18225a.h();
    }

    @Override // u1.X
    public final int h0() {
        H1();
        return this.f18225a.h0();
    }

    public final boolean h1() {
        return this.f18225a.q0();
    }

    @Override // u1.X
    public final int i() {
        H1();
        return this.f18225a.i();
    }

    @Override // u1.X
    public final void i0(u1.J j5) {
        H1();
        C1(j5);
    }

    public final boolean i1() {
        return M0(23) && q0();
    }

    @Override // u1.X
    public final u1.Q j() {
        H1();
        return this.f18225a.j();
    }

    @Override // u1.X
    public final void j0(int i5, int i6) {
        H1();
        j1(i5, i6);
    }

    public final void j1(int i5, int i6) {
        this.f18225a.j0(i5, i6);
    }

    @Override // u1.X
    public final void k(long j5) {
        H1();
        this.f18225a.k(j5);
    }

    @Override // u1.X
    public final void k0(int i5, int i6, int i7) {
        H1();
        this.f18225a.k0(i5, i6, i7);
    }

    public final void k1(u1.V v4) {
        this.f18225a.c0(new u1.r(this, v4));
    }

    @Override // u1.X
    public final void l(float f5) {
        H1();
        B1(f5);
    }

    @Override // u1.X
    public final int l0() {
        H1();
        return this.f18225a.l0();
    }

    public final void l1(int i5) {
        this.f18225a.r0(i5);
    }

    @Override // u1.X
    public final void m(List list, int i5, long j5) {
        H1();
        this.f18225a.m(list, i5, j5);
    }

    @Override // u1.X
    public final void m0(int i5, int i6, List list) {
        H1();
        this.f18225a.m0(i5, i6, list);
    }

    public final void m1(int i5, u1.G g5) {
        this.f18225a.H(i5, g5);
    }

    @Override // u1.X
    public final u1.P n() {
        H1();
        return this.f18225a.n();
    }

    @Override // u1.X
    public final void n0(List list) {
        H1();
        a(list);
    }

    public final void n1() {
        this.f18225a.C0();
    }

    @Override // u1.X
    public final int o() {
        H1();
        return this.f18225a.o();
    }

    @Override // u1.X
    public final long o0() {
        H1();
        return this.f18225a.o0();
    }

    public final void o1() {
        this.f18225a.B0();
    }

    @Override // u1.X
    public final void p(boolean z4) {
        H1();
        this.f18225a.p(z4);
    }

    @Override // u1.X
    public final u1.g0 p0() {
        H1();
        return this.f18225a.p0();
    }

    public final void p1(long j5, int i5) {
        this.f18225a.D0(j5, i5);
    }

    @Override // u1.X
    public final void q(Surface surface) {
        H1();
        E1(surface);
    }

    @Override // u1.X
    public final boolean q0() {
        H1();
        return h1();
    }

    public final void q1() {
        this.f18225a.V();
    }

    @Override // u1.X
    public final boolean r() {
        H1();
        return this.f18225a.r();
    }

    @Override // u1.X
    public final void r0(int i5) {
        H1();
        l1(i5);
    }

    public final void r1(int i5) {
        this.f18225a.s(i5);
    }

    @Override // u1.X
    public final void s(int i5) {
        H1();
        r1(i5);
    }

    @Override // u1.X
    public final void s0() {
        H1();
        f1();
    }

    public final void s1() {
        this.f18225a.z0();
    }

    @Override // u1.X
    public final void stop() {
        H1();
        G1();
    }

    @Override // u1.X
    public final void t(u1.G g5, long j5) {
        H1();
        A1(g5, j5);
    }

    @Override // u1.X
    public final boolean t0() {
        H1();
        return this.f18225a.t0();
    }

    public final void t1() {
        this.f18225a.H0();
    }

    @Override // u1.X
    public final long u() {
        H1();
        return this.f18225a.u();
    }

    @Override // u1.X
    public final void u0(u1.m0 m0Var) {
        H1();
        D1(m0Var);
    }

    public final void u1() {
        this.f18225a.T();
    }

    @Override // u1.X
    public final long v() {
        H1();
        return this.f18225a.v();
    }

    @Override // u1.X
    public final u1.m0 v0() {
        H1();
        return c1();
    }

    public final void v1(int i5, boolean z4) {
        this.f18225a.Z(i5, z4);
    }

    @Override // u1.X
    public final long w() {
        H1();
        return this.f18225a.w();
    }

    @Override // u1.X
    public final long w0() {
        H1();
        return this.f18225a.w0();
    }

    public final void w1(boolean z4) {
        this.f18225a.e0(z4);
    }

    @Override // u1.X
    public final long x() {
        H1();
        return this.f18225a.x();
    }

    @Override // u1.X
    public final void x0(int i5, int i6) {
        H1();
        this.f18225a.x0(i5, i6);
    }

    public final void x1(int i5) {
        this.f18225a.y0(i5);
    }

    @Override // u1.X
    public final void y(int i5, List list) {
        H1();
        this.f18225a.y(i5, list);
    }

    @Override // u1.X
    public final void y0(int i5) {
        H1();
        x1(i5);
    }

    public final void y1(int i5, int i6) {
        this.f18225a.d0(i5, i6);
    }

    @Override // u1.X
    public final u1.T z() {
        H1();
        return this.f18225a.z();
    }

    @Override // u1.X
    public final void z0() {
        H1();
        s1();
    }

    public final void z1(u1.G g5) {
        this.f18225a.A(g5);
    }
}
