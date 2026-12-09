package z2;

import v.AbstractC1557c;

/* renamed from: z2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1878c implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f18008n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ B0 f18009o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1912s0 f18010p;

    public /* synthetic */ RunnableC1878c(B0 b02, C1912s0 c1912s0, int i5) {
        this.f18008n = i5;
        this.f18009o = b02;
        this.f18010p = c1912s0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18008n) {
            case 0:
                B0 b02 = this.f18009o;
                if (b02.i()) {
                    return;
                }
                if (b02.f17766z) {
                    C1912s0 c1912s0 = this.f18010p;
                    if (B0.j(c1912s0)) {
                        return;
                    }
                    if (b02.h(c1912s0)) {
                        b02.f17766z = false;
                    }
                }
                b02.f17745e.getClass();
                return;
            case 1:
                this.f18009o.f17747g.u1(this.f18010p, Integer.MIN_VALUE, 12, i1.w1(new R0(9)));
                return;
            case 2:
                this.f18009o.f17747g.u1(this.f18010p, Integer.MIN_VALUE, 11, i1.w1(new R0(4)));
                return;
            case 3:
                this.f18009o.f17747g.u1(this.f18010p, Integer.MIN_VALUE, 3, i1.w1(new R0(16)));
                return;
            case 4:
                this.f18009o.f17747g.u1(this.f18010p, Integer.MIN_VALUE, 1, i1.w1(new R0(1)));
                return;
            case AbstractC1557c.f15657f /* 5 */:
                i1 i1Var = this.f18009o.f17747g;
                i1Var.getClass();
                C1912s0 c1912s02 = this.f18010p;
                i1Var.u1(c1912s02, Integer.MIN_VALUE, 1, i1.w1(new E1.b(i1Var, 17, c1912s02)));
                return;
            case AbstractC1557c.f15655d /* 6 */:
                i1 i1Var2 = this.f18009o.f17747g;
                i1Var2.getClass();
                C1912s0 c1912s03 = this.f18010p;
                i1Var2.u1(c1912s03, Integer.MIN_VALUE, 1, i1.w1(new E1.b(i1Var2, 17, c1912s03)));
                return;
            case 7:
                this.f18009o.f17747g.u1(this.f18010p, Integer.MIN_VALUE, 1, i1.w1(new R0(1)));
                return;
            case 8:
                this.f18009o.f17747g.u1(this.f18010p, Integer.MIN_VALUE, 9, i1.w1(new R0(10)));
                return;
            default:
                this.f18009o.f17747g.u1(this.f18010p, Integer.MIN_VALUE, 7, i1.w1(new R0(6)));
                return;
        }
    }
}
