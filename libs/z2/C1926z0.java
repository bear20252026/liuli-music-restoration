package z2;

import android.os.RemoteException;
import java.lang.ref.WeakReference;
import u1.C1518e;
import u1.C1524k;
import u1.C1528o;
import w1.C1659c;

/* renamed from: z2.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1926z0 implements u1.V {

    /* renamed from: n, reason: collision with root package name */
    public final WeakReference f18322n;

    /* renamed from: o, reason: collision with root package name */
    public final WeakReference f18323o;

    public C1926z0(B0 b02, r1 r1Var) {
        this.f18322n = new WeakReference(b02);
        this.f18323o = new WeakReference(r1Var);
    }

    @Override // u1.V
    public final void A(int i5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        r1 r1Var = (r1) this.f18323o.get();
        if (r1Var == null) {
            return;
        }
        b5.f17758r = b5.f17758r.f(i5, r1Var.n());
        b5.f17743c.a(true, true);
        try {
            J0 j02 = b5.f17748h.f17854i;
            r1Var.n();
            j02.q();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void B(long j5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, j5, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
    }

    @Override // u1.V
    public final void C(int i5, u1.G g5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, i5, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.n(g5);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void E(C1524k c1524k) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, c1524k, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.k();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void G(u1.Q q5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.e(q5);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.p();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void H(u1.o0 o0Var) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.b(o0Var);
        b5.f17743c.a(true, false);
        b5.c(new C1528o(27));
    }

    @Override // u1.V
    public final void J(boolean z4) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.k(z4);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.x(z4);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void P(u1.J j5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        b5.f17758r = b5.f17758r.g(j5);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.u(j5);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void R(u1.T t4) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f(t4);
    }

    @Override // u1.V
    public final void U(C1518e c1518e) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.a(c1518e);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.j(c1518e);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void V(int i5, boolean z4) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.c(i5, z4);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.l(i5, z4);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void W(boolean z4) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, z4, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.m();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
        b5.t();
    }

    @Override // u1.V
    public final void a(int i5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.i(i5);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.w(i5);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    public final B0 b() {
        return (B0) this.f18322n.get();
    }

    @Override // u1.V
    public final void c(int i5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        b5.f17758r = n1Var.d(n1Var.f18193u, i5, n1Var.f18192t);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.r();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void d(long j5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, j5, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.getClass();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void h(long j5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, j5, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.getClass();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void j(int i5, u1.W w4, u1.W w5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.h(i5, w4, w5);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.v();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void l(C1659c c1659c) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.P p4 = n1Var.f18173a;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(p4, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, c1659c, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
    }

    @Override // u1.V
    public final void m(boolean z4) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, z4, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.getClass();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
        b5.t();
    }

    @Override // u1.V
    public final void n(u1.m0 m0Var) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        b5.f17758r = b5.f17758r.o(m0Var);
        b5.f17743c.a(true, true);
        b5.c(new C1528o(26));
    }

    @Override // u1.V
    public final void o() {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        b5.c(new C1528o(28));
    }

    @Override // u1.V
    public final void s(u1.J j5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, j5, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.z();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void t(int i5, boolean z4) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        b5.f17758r = n1Var.d(i5, n1Var.f18196x, z4);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.o();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void v(float f5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        b5.f17758r = b5.f17758r.p(f5);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.getClass();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void x(u1.P p4) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        if (((r1) this.f18323o.get()) == null) {
            return;
        }
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(p4, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, n1Var.f18184l, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.t();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void y(u1.r0 r0Var) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        n1 n1Var = b5.f17758r;
        u1.g0 g0Var = n1Var.f18182j;
        boolean q5 = g0Var.q();
        y1 y1Var = n1Var.f18175c;
        x1.c.i(q5 || y1Var.f18304a.f15109b < g0Var.p());
        b5.f17758r = new n1(n1Var.f18173a, n1Var.f18174b, y1Var, n1Var.f18176d, n1Var.f18177e, n1Var.f18178f, n1Var.f18179g, n1Var.f18180h, n1Var.f18181i, r0Var, g0Var, n1Var.f18183k, n1Var.f18185m, n1Var.f18186n, n1Var.f18187o, n1Var.f18188p, n1Var.f18189q, n1Var.f18190r, n1Var.f18191s, n1Var.f18192t, n1Var.f18193u, n1Var.f18196x, n1Var.f18197y, n1Var.f18194v, n1Var.f18195w, n1Var.f18198z, n1Var.f18168A, n1Var.f18169B, n1Var.f18170C, n1Var.f18171D, n1Var.f18172E);
        b5.f17743c.a(true, true);
        try {
            b5.f17748h.f17854i.getClass();
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }

    @Override // u1.V
    public final void z(u1.g0 g0Var, int i5) {
        B0 b5 = b();
        if (b5 == null) {
            return;
        }
        b5.u();
        r1 r1Var = (r1) this.f18323o.get();
        if (r1Var == null) {
            return;
        }
        b5.f17758r = b5.f17758r.n(g0Var, r1Var.V0(), i5);
        b5.f17743c.a(false, true);
        try {
            b5.f17748h.f17854i.y(g0Var);
        } catch (RemoteException e5) {
            x1.c.o("MediaSessionImpl", "Exception in using media1 API", e5);
        }
    }
}
