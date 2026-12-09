package K1;

import A1.InterfaceC0006g;
import A1.InterfaceC0007h;
import A2.RunnableC0025n;
import B2.C0045i;
import G.C0182k;
import android.os.Looper;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class Q extends AbstractC0295a {

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC0006g f4428h;

    /* renamed from: i, reason: collision with root package name */
    public final D1.G f4429i;

    /* renamed from: j, reason: collision with root package name */
    public final G1.p f4430j;

    /* renamed from: k, reason: collision with root package name */
    public final C0045i f4431k;

    /* renamed from: l, reason: collision with root package name */
    public final int f4432l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4433m = true;

    /* renamed from: n, reason: collision with root package name */
    public long f4434n = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public boolean f4435o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4436p;

    /* renamed from: q, reason: collision with root package name */
    public A1.J f4437q;

    /* renamed from: r, reason: collision with root package name */
    public u1.G f4438r;

    public Q(u1.G g5, InterfaceC0006g interfaceC0006g, D1.G g6, G1.p pVar, C0045i c0045i, int i5) {
        this.f4438r = g5;
        this.f4428h = interfaceC0006g;
        this.f4429i = g6;
        this.f4430j = pVar;
        this.f4431k = c0045i;
        this.f4432l = i5;
    }

    @Override // K1.AbstractC0295a
    public final boolean a(u1.G g5) {
        u1.B b5 = h().f14964b;
        b5.getClass();
        u1.B b6 = g5.f14964b;
        return b6 != null && b6.f14919a.equals(b5.f14919a) && b6.f14927i == b5.f14927i && x1.y.a(b6.f14924f, b5.f14924f);
    }

    @Override // K1.AbstractC0295a
    public final InterfaceC0318y b(A a5, N1.e eVar, long j5) {
        InterfaceC0007h l5 = this.f4428h.l();
        A1.J j6 = this.f4437q;
        if (j6 != null) {
            l5.c(j6);
        }
        u1.B b5 = h().f14964b;
        b5.getClass();
        x1.c.j(this.f4489g);
        B2.C c5 = new B2.C((Q1.r) this.f4429i.f1337o);
        G1.l lVar = new G1.l(this.f4486d.f2760c, 0, a5);
        C0182k c0182k = new C0182k((CopyOnWriteArrayList) this.f4485c.f2632q, 0, a5);
        long F4 = x1.y.F(b5.f14927i);
        return new N(b5.f14919a, l5, c5, this.f4430j, lVar, this.f4431k, c0182k, this, eVar, b5.f14924f, this.f4432l, F4);
    }

    @Override // K1.AbstractC0295a
    public final synchronized u1.G h() {
        return this.f4438r;
    }

    @Override // K1.AbstractC0295a
    public final void j() {
    }

    @Override // K1.AbstractC0295a
    public final void l(A1.J j5) {
        this.f4437q = j5;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        E1.l lVar = this.f4489g;
        x1.c.j(lVar);
        G1.p pVar = this.f4430j;
        pVar.d(myLooper, lVar);
        pVar.b();
        t();
    }

    @Override // K1.AbstractC0295a
    public final void n(InterfaceC0318y interfaceC0318y) {
        N n5 = (N) interfaceC0318y;
        if (n5.f4392J) {
            for (W w4 : n5.f4391G) {
                w4.f();
                G1.i iVar = w4.f4461h;
                if (iVar != null) {
                    iVar.c(w4.f4458e);
                    w4.f4461h = null;
                    w4.f4460g = null;
                }
            }
        }
        N1.n nVar = n5.f4421y;
        N1.j jVar = nVar.f5958b;
        if (jVar != null) {
            jVar.a(true);
        }
        RunnableC0025n runnableC0025n = new RunnableC0025n(1, n5);
        ExecutorService executorService = nVar.f5957a;
        executorService.execute(runnableC0025n);
        executorService.shutdown();
        n5.f4388D.removeCallbacksAndMessages(null);
        n5.f4389E = null;
        n5.f4409a0 = true;
    }

    @Override // K1.AbstractC0295a
    public final void p() {
        this.f4430j.a();
    }

    @Override // K1.AbstractC0295a
    public final synchronized void s(u1.G g5) {
        this.f4438r = g5;
    }

    public final void t() {
        u1.g0 a0Var = new a0(this.f4434n, this.f4435o, this.f4436p, h());
        if (this.f4433m) {
            a0Var = new AbstractC0310p(a0Var);
        }
        m(a0Var);
    }

    public final void u(long j5, boolean z4, boolean z5) {
        if (j5 == -9223372036854775807L) {
            j5 = this.f4434n;
        }
        if (!this.f4433m && this.f4434n == j5 && this.f4435o == z4 && this.f4436p == z5) {
            return;
        }
        this.f4434n = j5;
        this.f4435o = z4;
        this.f4436p = z5;
        this.f4433m = false;
        t();
    }
}
