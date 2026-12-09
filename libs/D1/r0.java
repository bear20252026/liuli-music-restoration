package D1;

import K1.AbstractC0310p;
import u1.C1515b;

/* loaded from: classes.dex */
public final class r0 extends AbstractC0310p {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1714f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final Object f1715g;

    public r0(u1.g0 g0Var, u1.G g5) {
        super(g0Var);
        this.f1715g = g5;
    }

    @Override // K1.AbstractC0310p, u1.g0
    public u1.d0 g(int i5, u1.d0 d0Var, boolean z4) {
        switch (this.f1714f) {
            case 0:
                u1.g0 g0Var = this.f4593e;
                u1.d0 g5 = g0Var.g(i5, d0Var, z4);
                if (g0Var.n(g5.f15169c, (u1.f0) this.f1715g, 0L).a()) {
                    g5.j(d0Var.f15167a, d0Var.f15168b, d0Var.f15169c, d0Var.f15170d, d0Var.f15171e, C1515b.f15146g, true);
                } else {
                    g5.f15172f = true;
                }
                return g5;
            default:
                return super.g(i5, d0Var, z4);
        }
    }

    @Override // K1.AbstractC0310p, u1.g0
    public u1.f0 n(int i5, u1.f0 f0Var, long j5) {
        switch (this.f1714f) {
            case 1:
                super.n(i5, f0Var, j5);
                u1.G g5 = (u1.G) this.f1715g;
                f0Var.f15208c = g5;
                u1.B b5 = g5.f14964b;
                f0Var.f15207b = b5 != null ? b5.f14926h : null;
                return f0Var;
            default:
                return super.n(i5, f0Var, j5);
        }
    }

    public r0(u1.g0 g0Var) {
        super(g0Var);
        this.f1715g = new u1.f0();
    }
}
