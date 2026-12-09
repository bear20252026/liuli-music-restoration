package W1;

import D1.M;
import N.C0346d;
import N.V;
import Q1.I;
import android.os.SystemClock;
import c3.AbstractC0582K;
import java.util.List;
import p.v0;
import u1.G;
import u1.Q;
import u1.X;
import u1.f0;
import u1.g0;
import x1.y;

/* loaded from: classes.dex */
public abstract class d implements X {

    /* renamed from: a, reason: collision with root package name */
    public Object f7654a;

    public d(I i5) {
        this.f7654a = i5;
    }

    @Override // u1.X
    public void A(G g5) {
        ((M) this).G0(AbstractC0582K.p(g5));
    }

    @Override // u1.X
    public void B0() {
        M m2 = (M) this;
        m2.y1();
        W0(m2.f1395t, 12);
    }

    @Override // u1.X
    public void C0() {
        M m2 = (M) this;
        m2.y1();
        W0(-m2.f1394s, 11);
    }

    @Override // u1.X
    public void D0(long j5, int i5) {
        U0(i5, j5, false);
    }

    @Override // u1.X
    public void E() {
        ((M) this).x0(0, Integer.MAX_VALUE);
    }

    @Override // u1.X
    public void G() {
        int R02 = R0();
        if (R02 == -1) {
            T0();
            return;
        }
        M m2 = (M) this;
        if (R02 == m2.Y()) {
            U0(m2.Y(), -9223372036854775807L, true);
        } else {
            U0(R02, -9223372036854775807L, false);
        }
    }

    @Override // u1.X
    public void H(int i5, G g5) {
        ((M) this).m0(i5, i5 + 1, AbstractC0582K.p(g5));
    }

    @Override // u1.X
    public void H0() {
        M m2 = (M) this;
        if (m2.p0().q() || m2.r()) {
            T0();
            return;
        }
        boolean f02 = f0();
        if (Q0() && !K0()) {
            if (f02) {
                X0(7);
                return;
            } else {
                T0();
                return;
            }
        }
        if (f02) {
            long I02 = m2.I0();
            m2.y1();
            if (I02 <= m2.f1396u) {
                X0(7);
                return;
            }
        }
        V0(0L, 7);
    }

    @Override // u1.X
    public int K() {
        M m2 = (M) this;
        long C4 = m2.C();
        long o02 = m2.o0();
        if (C4 == -9223372036854775807L || o02 == -9223372036854775807L) {
            return 0;
        }
        if (o02 == 0) {
            return 100;
        }
        return y.i((int) ((C4 * 100) / o02), 0, 100);
    }

    @Override // u1.X
    public boolean K0() {
        M m2 = (M) this;
        g0 p02 = m2.p0();
        return !p02.q() && p02.n(m2.Y(), (f0) this.f7654a, 0L).f15213h;
    }

    @Override // u1.X
    public G L0() {
        M m2 = (M) this;
        g0 p02 = m2.p0();
        if (p02.q()) {
            return null;
        }
        return p02.n(m2.Y(), (f0) this.f7654a, 0L).f15208c;
    }

    @Override // u1.X
    public boolean M() {
        return R0() != -1;
    }

    @Override // u1.X
    public boolean M0(int i5) {
        M m2 = (M) this;
        m2.y1();
        return m2.f1355J.a(i5);
    }

    @Override // u1.X
    public boolean N0() {
        M m2 = (M) this;
        g0 p02 = m2.p0();
        return !p02.q() && p02.n(m2.Y(), (f0) this.f7654a, 0L).f15214i;
    }

    @Override // u1.X
    public boolean O() {
        M m2 = (M) this;
        return m2.e() == 3 && m2.D() && m2.l0() == 0;
    }

    @Override // u1.X
    public long P() {
        M m2 = (M) this;
        g0 p02 = m2.p0();
        if (p02.q()) {
            return -9223372036854775807L;
        }
        return y.Q(p02.n(m2.Y(), (f0) this.f7654a, 0L).f15218m);
    }

    @Override // u1.X
    public int P0() {
        return ((M) this).p0().p();
    }

    @Override // u1.X
    public boolean Q0() {
        M m2 = (M) this;
        g0 p02 = m2.p0();
        return !p02.q() && p02.n(m2.Y(), (f0) this.f7654a, 0L).a();
    }

    public int R0() {
        M m2 = (M) this;
        g0 p02 = m2.p0();
        if (p02.q()) {
            return -1;
        }
        int Y4 = m2.Y();
        m2.y1();
        int i5 = m2.f1350C;
        if (i5 == 1) {
            i5 = 0;
        }
        m2.y1();
        return p02.e(Y4, i5, m2.f1351D);
    }

    public abstract Object S0();

    @Override // u1.X
    public void T() {
        X0(6);
    }

    public void T0() {
        ((M) this).y1();
    }

    public abstract void U0(int i5, long j5, boolean z4);

    @Override // u1.X
    public void V() {
        U0(((M) this).Y(), -9223372036854775807L, false);
    }

    public void V0(long j5, int i5) {
        U0(((M) this).Y(), j5, false);
    }

    public void W0(long j5, int i5) {
        M m2 = (M) this;
        long I02 = m2.I0() + j5;
        long o02 = m2.o0();
        if (o02 != -9223372036854775807L) {
            I02 = Math.min(I02, o02);
        }
        V0(Math.max(I02, 0L), i5);
    }

    public void X0(int i5) {
        int l5;
        M m2 = (M) this;
        g0 p02 = m2.p0();
        if (p02.q()) {
            l5 = -1;
        } else {
            int Y4 = m2.Y();
            m2.y1();
            int i6 = m2.f1350C;
            if (i6 == 1) {
                i6 = 0;
            }
            m2.y1();
            l5 = p02.l(Y4, i6, m2.f1351D);
        }
        if (l5 == -1) {
            T0();
        } else if (l5 == m2.Y()) {
            U0(m2.Y(), -9223372036854775807L, true);
        } else {
            U0(l5, -9223372036854775807L, false);
        }
    }

    public abstract void Y0(Object obj);

    public abstract void Z0(v0 v0Var);

    public abstract Object a();

    public abstract void a1();

    @Override // u1.X
    public void f() {
        ((M) this).p(true);
    }

    @Override // u1.X
    public boolean f0() {
        int l5;
        M m2 = (M) this;
        g0 p02 = m2.p0();
        if (p02.q()) {
            l5 = -1;
        } else {
            int Y4 = m2.Y();
            m2.y1();
            int i5 = m2.f1350C;
            if (i5 == 1) {
                i5 = 0;
            }
            m2.y1();
            l5 = p02.l(Y4, i5, m2.f1351D);
        }
        return l5 != -1;
    }

    @Override // u1.X
    public void h() {
        ((M) this).p(false);
    }

    @Override // u1.X
    public void j0(int i5, int i6) {
        if (i5 != i6) {
            ((M) this).k0(i5, i5 + 1, i6);
        }
    }

    @Override // u1.X
    public void k(long j5) {
        V0(j5, 5);
    }

    @Override // u1.X
    public void l(float f5) {
        M m2 = (M) this;
        m2.d(new Q(f5, m2.j().f15093b));
    }

    @Override // u1.X
    public void n0(List list) {
        ((M) this).y(Integer.MAX_VALUE, list);
    }

    @Override // u1.X
    public void r0(int i5) {
        ((M) this).x0(i5, i5 + 1);
    }

    @Override // u1.X
    public void s(int i5) {
        U0(i5, -9223372036854775807L, false);
    }

    @Override // u1.X
    public void t(G g5, long j5) {
        ((M) this).m(AbstractC0582K.p(g5), 0, j5);
    }

    @Override // u1.X
    public long v() {
        M m2 = (M) this;
        g0 p02 = m2.p0();
        if (p02.q()) {
            return -9223372036854775807L;
        }
        int Y4 = m2.Y();
        f0 f0Var = (f0) this.f7654a;
        if (p02.n(Y4, f0Var, 0L).f15211f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j5 = f0Var.f15212g;
        return ((j5 == -9223372036854775807L ? System.currentTimeMillis() : j5 + SystemClock.elapsedRealtime()) - f0Var.f15211f) - m2.w();
    }

    @Override // u1.X
    public void z0() {
        M m2 = (M) this;
        if (m2.p0().q() || m2.r()) {
            T0();
            return;
        }
        if (!M()) {
            if (Q0() && N0()) {
                U0(m2.Y(), -9223372036854775807L, false);
                return;
            } else {
                T0();
                return;
            }
        }
        int R02 = R0();
        if (R02 == -1) {
            T0();
        } else if (R02 == m2.Y()) {
            U0(m2.Y(), -9223372036854775807L, true);
        } else {
            U0(R02, -9223372036854775807L, false);
        }
    }

    public d(int i5) {
        switch (i5) {
            case 3:
                this.f7654a = new f0();
                return;
            default:
                this.f7654a = C0346d.Q(Boolean.FALSE, V.f5595s);
                return;
        }
    }
}
