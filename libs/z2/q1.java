package z2;

import u1.C1513A;
import u1.C1515b;

/* loaded from: classes.dex */
public final class q1 extends u1.g0 {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f18219j = new Object();

    /* renamed from: e, reason: collision with root package name */
    public final u1.G f18220e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f18221f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f18222g;

    /* renamed from: h, reason: collision with root package name */
    public final C1513A f18223h;

    /* renamed from: i, reason: collision with root package name */
    public final long f18224i;

    public q1(r1 r1Var) {
        this.f18220e = r1Var.L0();
        this.f18221f = r1Var.K0();
        this.f18222g = r1Var.N0();
        this.f18223h = r1Var.Q0() ? C1513A.f14900f : null;
        this.f18224i = x1.y.F(r1Var.P());
    }

    @Override // u1.g0
    public final int b(Object obj) {
        return f18219j.equals(obj) ? 0 : -1;
    }

    @Override // u1.g0
    public final u1.d0 g(int i5, u1.d0 d0Var, boolean z4) {
        Object obj = f18219j;
        d0Var.getClass();
        d0Var.j(obj, obj, 0, this.f18224i, 0L, C1515b.f15146g, false);
        return d0Var;
    }

    @Override // u1.g0
    public final int i() {
        return 1;
    }

    @Override // u1.g0
    public final Object m(int i5) {
        return f18219j;
    }

    @Override // u1.g0
    public final u1.f0 n(int i5, u1.f0 f0Var, long j5) {
        f0Var.b(f18219j, this.f18220e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f18221f, this.f18222g, this.f18223h, 0L, this.f18224i, 0, 0, 0L);
        return f0Var;
    }

    @Override // u1.g0
    public final int p() {
        return 1;
    }
}
