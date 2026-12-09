package E1;

import D1.C0128m;
import D1.C0131p;
import D1.C0136v;
import D1.I;
import G1.m;
import K1.A;
import K1.C0316w;
import K1.E;
import K1.r;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import c3.AbstractC0582K;
import c3.AbstractC0584M;
import java.io.IOException;
import java.util.List;
import u1.C1518e;
import u1.C1524k;
import u1.G;
import u1.J;
import u1.L;
import u1.P;
import u1.Q;
import u1.T;
import u1.U;
import u1.V;
import u1.W;
import u1.X;
import u1.d0;
import u1.f0;
import u1.g0;
import u1.m0;
import u1.o0;
import u1.r0;
import w1.C1659c;
import x1.n;
import x1.t;
import x1.y;

/* loaded from: classes.dex */
public final class f implements V, E, m {

    /* renamed from: n, reason: collision with root package name */
    public final t f1922n;

    /* renamed from: o, reason: collision with root package name */
    public final d0 f1923o;

    /* renamed from: p, reason: collision with root package name */
    public final f0 f1924p;

    /* renamed from: q, reason: collision with root package name */
    public final B0.b f1925q;

    /* renamed from: r, reason: collision with root package name */
    public final SparseArray f1926r;

    /* renamed from: s, reason: collision with root package name */
    public n f1927s;

    /* renamed from: t, reason: collision with root package name */
    public X f1928t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f1929u;

    public f(t tVar) {
        tVar.getClass();
        this.f1922n = tVar;
        this.f1927s = new n(y.q(), tVar, new C0131p(21));
        d0 d0Var = new d0();
        this.f1923o = d0Var;
        this.f1924p = new f0();
        this.f1925q = new B0.b(d0Var);
        this.f1926r = new SparseArray();
    }

    @Override // u1.V
    public final void A(int i5) {
        a0(b(), 4, new C0131p(24));
    }

    @Override // u1.V
    public final void B(long j5) {
        a0(b(), 18, new d(9));
    }

    @Override // u1.V
    public final void C(int i5, G g5) {
        a0(b(), 1, new C0131p(4));
    }

    @Override // G1.m
    public final void D(int i5, A a5) {
        a0(Y(i5, a5), 1027, new d(18));
    }

    @Override // u1.V
    public final void E(C1524k c1524k) {
        a0(b(), 29, new C0131p(25));
    }

    @Override // K1.E
    public final void F(int i5, A a5, r rVar, C0316w c0316w) {
        a0(Y(i5, a5), 1000, new d(12));
    }

    @Override // u1.V
    public final void G(Q q5) {
        a0(b(), 12, new C0131p(2));
    }

    @Override // u1.V
    public final void H(o0 o0Var) {
        a0(b(), 2, new C0131p(12));
    }

    @Override // K1.E
    public final void I(int i5, A a5, r rVar, C0316w c0316w) {
        a0(Y(i5, a5), 1001, new d(17));
    }

    @Override // u1.V
    public final void J(boolean z4) {
        a0(b(), 9, new d(6));
    }

    @Override // u1.V
    public final void K(int i5, int i6) {
        a0(Z(), 24, new d(7));
    }

    @Override // G1.m
    public final void L(int i5, A a5, int i6) {
        a Y4 = Y(i5, a5);
        a0(Y4, 1022, new d(Y4, i6));
    }

    @Override // u1.V
    public final void M(L l5) {
        a0(b(), 28, new C0131p(9));
    }

    @Override // K1.E
    public final void N(int i5, A a5, C0316w c0316w) {
        a Y4 = Y(i5, a5);
        a0(Y4, 1004, new b(Y4, 1, c0316w));
    }

    @Override // G1.m
    public final void O(int i5, A a5) {
        a0(Y(i5, a5), 1026, new d(21));
    }

    @Override // u1.V
    public final void P(J j5) {
        a0(b(), 15, new C0131p(27));
    }

    @Override // u1.V
    public final void Q(U u4) {
    }

    @Override // u1.V
    public final void R(T t4) {
        a0(b(), 13, new d(29));
    }

    @Override // G1.m
    public final void S(int i5, A a5) {
        a0(Y(i5, a5), 1023, new d(24));
    }

    @Override // K1.E
    public final void T(int i5, A a5, r rVar, C0316w c0316w, IOException iOException, boolean z4) {
        a Y4 = Y(i5, a5);
        a0(Y4, 1003, new D1.G(Y4, rVar, c0316w, iOException, z4));
    }

    @Override // u1.V
    public final void U(C1518e c1518e) {
        a0(Z(), 20, new C0131p(8));
    }

    @Override // u1.V
    public final void V(int i5, boolean z4) {
        a0(b(), 30, new C0131p(18));
    }

    @Override // u1.V
    public final void W(boolean z4) {
        a0(b(), 7, new C0131p(11));
    }

    public final a X(g0 g0Var, int i5, A a5) {
        A a6 = g0Var.q() ? null : a5;
        this.f1922n.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z4 = g0Var.equals(this.f1928t.p0()) && i5 == this.f1928t.Y();
        long j5 = 0;
        if (a6 == null || !a6.b()) {
            if (z4) {
                j5 = this.f1928t.w();
            } else if (!g0Var.q()) {
                j5 = y.Q(g0Var.n(i5, this.f1924p, 0L).f15217l);
            }
        } else if (z4 && this.f1928t.X() == a6.f4333b && this.f1928t.h0() == a6.f4334c) {
            j5 = this.f1928t.I0();
        }
        return new a(elapsedRealtime, g0Var, i5, a6, j5, this.f1928t.p0(), this.f1928t.Y(), (A) this.f1925q.f343d, this.f1928t.I0(), this.f1928t.x());
    }

    public final a Y(int i5, A a5) {
        this.f1928t.getClass();
        if (a5 != null) {
            return ((g0) ((AbstractC0584M) this.f1925q.f342c).get(a5)) != null ? e(a5) : X(g0.f15224a, i5, a5);
        }
        g0 p02 = this.f1928t.p0();
        if (i5 >= p02.p()) {
            p02 = g0.f15224a;
        }
        return X(p02, i5, null);
    }

    public final a Z() {
        return e((A) this.f1925q.f345f);
    }

    @Override // u1.V
    public final void a(int i5) {
        a0(b(), 8, new d(2));
    }

    public final void a0(a aVar, int i5, x1.k kVar) {
        this.f1926r.put(i5, aVar);
        this.f1927s.f(i5, kVar);
    }

    public final a b() {
        return e((A) this.f1925q.f343d);
    }

    public final void b0(X x4, Looper looper) {
        x1.c.i(this.f1928t == null || ((AbstractC0582K) this.f1925q.f341b).isEmpty());
        this.f1928t = x4;
        this.f1922n.a(looper, null);
        n nVar = this.f1927s;
        this.f1927s = new n(nVar.f16691d, looper, nVar.f16688a, new b(this, 0, x4), nVar.f16696i);
    }

    @Override // u1.V
    public final void c(int i5) {
        a0(b(), 6, new C0131p(14));
    }

    @Override // u1.V
    public final void d(long j5) {
        a0(b(), 16, new d(8));
    }

    public final a e(A a5) {
        this.f1928t.getClass();
        g0 g0Var = a5 == null ? null : (g0) ((AbstractC0584M) this.f1925q.f342c).get(a5);
        if (a5 != null && g0Var != null) {
            return X(g0Var, g0Var.h(a5.f4332a, this.f1923o).f15169c, a5);
        }
        int Y4 = this.f1928t.Y();
        g0 p02 = this.f1928t.p0();
        if (Y4 >= p02.p()) {
            p02 = g0.f15224a;
        }
        return X(p02, Y4, null);
    }

    @Override // u1.V
    public final void f(boolean z4) {
    }

    @Override // u1.V
    public final void g(int i5) {
    }

    @Override // u1.V
    public final void h(long j5) {
        a0(b(), 17, new d(10));
    }

    @Override // K1.E
    public final void i(int i5, A a5, r rVar, C0316w c0316w) {
        a0(Y(i5, a5), 1002, new d(14));
    }

    @Override // u1.V
    public final void j(int i5, W w4, W w5) {
        if (i5 == 1) {
            this.f1929u = false;
        }
        X x4 = this.f1928t;
        x4.getClass();
        B0.b bVar = this.f1925q;
        bVar.f343d = B0.b.g(x4, (AbstractC0582K) bVar.f341b, (A) bVar.f344e, (d0) bVar.f340a);
        a b5 = b();
        a0(b5, 11, new C0136v(b5, i5, w4, w5));
    }

    @Override // u1.V
    public final void k(P p4) {
        A a5;
        a0((!(p4 instanceof C0128m) || (a5 = ((C0128m) p4).f1635B) == null) ? b() : e(a5), 10, new C0131p(17));
    }

    @Override // u1.V
    public final void l(C1659c c1659c) {
        a0(b(), 27, new d(1));
    }

    @Override // u1.V
    public final void m(boolean z4) {
        a b5 = b();
        a0(b5, 3, new d(b5, z4));
    }

    @Override // u1.V
    public final void n(m0 m0Var) {
        a0(b(), 19, new d(19));
    }

    @Override // u1.V
    public final void o() {
    }

    @Override // u1.V
    public final void p(boolean z4) {
        a0(Z(), 23, new d(20));
    }

    @Override // u1.V
    public final void q(List list) {
        a0(b(), 27, new C0131p(20));
    }

    @Override // u1.V
    public final void r(int i5, boolean z4) {
        a0(b(), -1, new C0131p(7));
    }

    @Override // u1.V
    public final void s(J j5) {
        a0(b(), 14, new d(11));
    }

    @Override // u1.V
    public final void t(int i5, boolean z4) {
        a0(b(), 5, new C0131p(19));
    }

    @Override // G1.m
    public final void u(int i5, A a5, Exception exc) {
        a0(Y(i5, a5), 1024, new d(16));
    }

    @Override // u1.V
    public final void v(float f5) {
        a0(Z(), 22, new C0131p(5));
    }

    @Override // G1.m
    public final void w(int i5, A a5) {
        a0(Y(i5, a5), 1025, new d(23));
    }

    @Override // u1.V
    public final void x(P p4) {
        A a5;
        a b5 = (!(p4 instanceof C0128m) || (a5 = ((C0128m) p4).f1635B) == null) ? b() : e(a5);
        a0(b5, 10, new c(b5, p4));
    }

    @Override // u1.V
    public final void y(r0 r0Var) {
        a Z4 = Z();
        a0(Z4, 25, new I(Z4, r0Var));
    }

    @Override // u1.V
    public final void z(g0 g0Var, int i5) {
        X x4 = this.f1928t;
        x4.getClass();
        B0.b bVar = this.f1925q;
        bVar.f343d = B0.b.g(x4, (AbstractC0582K) bVar.f341b, (A) bVar.f344e, (d0) bVar.f340a);
        bVar.p(x4.p0());
        a0(b(), 0, new C0131p(3));
    }
}
