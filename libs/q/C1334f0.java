package q;

import N.C0346d;
import N.C0357i0;
import N3.AbstractC0419y;
import android.view.View;
import f0.C0699c;
import y0.AbstractC1753f;
import y0.InterfaceC1762o;
import y0.InterfaceC1763p;

/* renamed from: q.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1334f0 extends Z.n implements InterfaceC1763p, InterfaceC1762o, y0.l0, y0.a0 {

    /* renamed from: A, reason: collision with root package name */
    public B3.c f13779A;

    /* renamed from: B, reason: collision with root package name */
    public B3.c f13780B;

    /* renamed from: C, reason: collision with root package name */
    public B3.c f13781C;

    /* renamed from: D, reason: collision with root package name */
    public float f13782D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f13783E;

    /* renamed from: F, reason: collision with root package name */
    public long f13784F;

    /* renamed from: G, reason: collision with root package name */
    public float f13785G;
    public float H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public w0 f13786J;

    /* renamed from: K, reason: collision with root package name */
    public View f13787K;

    /* renamed from: L, reason: collision with root package name */
    public T0.b f13788L;

    /* renamed from: M, reason: collision with root package name */
    public v0 f13789M;

    /* renamed from: O, reason: collision with root package name */
    public N.F f13791O;

    /* renamed from: Q, reason: collision with root package name */
    public T0.j f13793Q;

    /* renamed from: R, reason: collision with root package name */
    public P3.g f13794R;

    /* renamed from: N, reason: collision with root package name */
    public final C0357i0 f13790N = C0346d.Q(null, N.V.f5592p);

    /* renamed from: P, reason: collision with root package name */
    public long f13792P = 9205357640488583168L;

    public C1334f0(F0.r rVar, B3.c cVar, B3.c cVar2, float f5, boolean z4, long j5, float f6, float f7, boolean z5, w0 w0Var) {
        this.f13779A = rVar;
        this.f13780B = cVar;
        this.f13781C = cVar2;
        this.f13782D = f5;
        this.f13783E = z4;
        this.f13784F = j5;
        this.f13785G = f6;
        this.H = f7;
        this.I = z5;
        this.f13786J = w0Var;
    }

    @Override // y0.l0
    public final void C(F0.i iVar) {
        iVar.e(AbstractC1336g0.f13796a, new C1330d0(this, 1));
    }

    @Override // Z.n
    public final void H0() {
        M();
        this.f13794R = q0.c.a(0, 7, null);
        AbstractC0419y.s(D0(), null, null, new C1332e0(this, null), 3);
    }

    @Override // Z.n
    public final void I0() {
        v0 v0Var = this.f13789M;
        if (v0Var != null) {
            ((x0) v0Var).b();
        }
        this.f13789M = null;
    }

    @Override // y0.InterfaceC1763p
    public final void J(y0.Y y2) {
        this.f13790N.setValue(y2);
    }

    @Override // y0.a0
    public final void M() {
        AbstractC1753f.q(this, new C1330d0(this, 2));
    }

    public final long P0() {
        if (this.f13791O == null) {
            this.f13791O = C0346d.F(new C1330d0(this, 0));
        }
        N.F f5 = this.f13791O;
        if (f5 != null) {
            return ((C0699c) f5.getValue()).f9515a;
        }
        return 9205357640488583168L;
    }

    public final void Q0() {
        v0 v0Var = this.f13789M;
        if (v0Var != null) {
            ((x0) v0Var).b();
        }
        View view = this.f13787K;
        if (view == null) {
            view = AbstractC1753f.v(this);
        }
        View view2 = view;
        this.f13787K = view2;
        T0.b bVar = this.f13788L;
        if (bVar == null) {
            bVar = AbstractC1753f.t(this).f16951D;
        }
        T0.b bVar2 = bVar;
        this.f13788L = bVar2;
        this.f13789M = this.f13786J.b(view2, this.f13783E, this.f13784F, this.f13785G, this.H, this.I, bVar2, this.f13782D);
        S0();
    }

    public final void R0() {
        T0.b bVar = this.f13788L;
        if (bVar == null) {
            bVar = AbstractC1753f.t(this).f16951D;
            this.f13788L = bVar;
        }
        long j5 = ((C0699c) this.f13779A.invoke(bVar)).f9515a;
        long j6 = 9205357640488583168L;
        if (!e3.d.P(j5) || !e3.d.P(P0())) {
            this.f13792P = 9205357640488583168L;
            v0 v0Var = this.f13789M;
            if (v0Var != null) {
                ((x0) v0Var).b();
                return;
            }
            return;
        }
        this.f13792P = C0699c.h(P0(), j5);
        B3.c cVar = this.f13780B;
        if (cVar != null) {
            long j7 = ((C0699c) cVar.invoke(bVar)).f9515a;
            C0699c c0699c = new C0699c(j7);
            if (!e3.d.P(j7)) {
                c0699c = null;
            }
            if (c0699c != null) {
                j6 = C0699c.h(P0(), c0699c.f9515a);
            }
        }
        long j8 = j6;
        if (this.f13789M == null) {
            Q0();
        }
        v0 v0Var2 = this.f13789M;
        if (v0Var2 != null) {
            v0Var2.a(this.f13792P, j8, this.f13782D);
        }
        S0();
    }

    public final void S0() {
        T0.b bVar;
        v0 v0Var = this.f13789M;
        if (v0Var == null || (bVar = this.f13788L) == null) {
            return;
        }
        x0 x0Var = (x0) v0Var;
        long c5 = x0Var.c();
        T0.j jVar = this.f13793Q;
        if ((jVar instanceof T0.j) && c5 == jVar.f7204a) {
            return;
        }
        B3.c cVar = this.f13781C;
        if (cVar != null) {
            cVar.invoke(new T0.g(bVar.A(q0.c.U(x0Var.c()))));
        }
        this.f13793Q = new T0.j(x0Var.c());
    }

    @Override // y0.InterfaceC1762o
    public final void g(y0.F f5) {
        f5.b();
        P3.g gVar = this.f13794R;
        if (gVar != null) {
            gVar.p(o3.z.f13166a);
        }
    }
}
