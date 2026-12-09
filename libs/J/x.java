package J;

import N3.AbstractC0419y;
import g0.InterfaceC0744v;
import i0.InterfaceC0811d;
import p3.AbstractC1304l;
import y0.AbstractC1753f;
import y0.InterfaceC1758k;
import y0.InterfaceC1762o;
import y0.InterfaceC1768v;

/* loaded from: classes.dex */
public abstract class x extends Z.n implements InterfaceC1758k, InterfaceC1762o, InterfaceC1768v {

    /* renamed from: A, reason: collision with root package name */
    public final u.l f3338A;

    /* renamed from: B, reason: collision with root package name */
    public final boolean f3339B;

    /* renamed from: C, reason: collision with root package name */
    public final float f3340C;

    /* renamed from: D, reason: collision with root package name */
    public final InterfaceC0744v f3341D;

    /* renamed from: E, reason: collision with root package name */
    public final B3.a f3342E;

    /* renamed from: F, reason: collision with root package name */
    public E f3343F;

    /* renamed from: G, reason: collision with root package name */
    public float f3344G;
    public boolean I;
    public long H = 0;

    /* renamed from: J, reason: collision with root package name */
    public final m.v f3345J = new m.v();

    public x(u.l lVar, boolean z4, float f5, K.E e5, K.F f6) {
        this.f3338A = lVar;
        this.f3339B = z4;
        this.f3340C = f5;
        this.f3341D = e5;
        this.f3342E = f6;
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // Z.n
    public final void H0() {
        AbstractC0419y.s(D0(), null, null, new w(this, null), 3);
    }

    public abstract void P0(u.n nVar, long j5, float f5);

    public abstract void Q0(InterfaceC0811d interfaceC0811d);

    public final void R0(u.p pVar) {
        if (pVar instanceof u.n) {
            P0((u.n) pVar, this.H, this.f3344G);
        } else if (pVar instanceof u.o) {
            S0(((u.o) pVar).f14890a);
        } else if (pVar instanceof u.m) {
            S0(((u.m) pVar).f14888a);
        }
    }

    public abstract void S0(u.n nVar);

    @Override // y0.InterfaceC1762o
    public final void g(y0.F f5) {
        f5.b();
        E e5 = this.f3343F;
        if (e5 != null) {
            e5.a(f5, this.f3344G, this.f3341D.a());
        }
        Q0(f5);
    }

    @Override // y0.InterfaceC1768v
    public final void w(long j5) {
        this.I = true;
        T0.b bVar = AbstractC1753f.t(this).f16951D;
        this.H = q0.c.U(j5);
        float f5 = this.f3340C;
        this.f3344G = Float.isNaN(f5) ? q.a(bVar, this.f3339B, this.H) : bVar.B(f5);
        m.v vVar = this.f3345J;
        Object[] objArr = vVar.f11622a;
        int i5 = vVar.f11623b;
        for (int i6 = 0; i6 < i5; i6++) {
            R0((u.p) objArr[i6]);
        }
        AbstractC1304l.O(0, vVar.f11623b, null, vVar.f11622a);
        vVar.f11623b = 0;
    }
}
