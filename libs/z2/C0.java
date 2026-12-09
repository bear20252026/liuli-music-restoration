package z2;

import e4.AbstractC0691c;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class C0 implements K0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17772n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ L0 f17773o;

    public /* synthetic */ C0(L0 l02, int i5) {
        this.f17772n = i5;
        this.f17773o = l02;
    }

    @Override // z2.K0
    public final void a(C1912s0 c1912s0) {
        switch (this.f17772n) {
            case 0:
                this.f17773o.f17852g.f17759s.B0();
                return;
            case 1:
                B0 b02 = this.f17773o.f17852g;
                if (b02.f17759s.Z0() == null) {
                    return;
                }
                b02.s(c1912s0);
                b02.f17745e.getClass();
                AbstractC0691c.v(new z1(-6));
                return;
            case 2:
                this.f17773o.f17852g.f17759s.H0();
                return;
            case 3:
                this.f17773o.f17852g.f17759s.T();
                return;
            case 4:
                this.f17773o.f17852g.f17759s.C0();
                return;
            case AbstractC1557c.f15657f /* 5 */:
                this.f17773o.f17852g.f17759s.b();
                return;
            case AbstractC1557c.f15655d /* 6 */:
                this.f17773o.f17852g.f17759s.stop();
                return;
            case 7:
                B0 b03 = this.f17773o.f17852g;
                r1 r1Var = b03.f17759s;
                if (x1.y.N(r1Var, b03.f17756p)) {
                    x1.y.z(r1Var);
                    return;
                } else {
                    if (r1Var == null || !r1Var.M0(1)) {
                        return;
                    }
                    r1Var.h();
                    return;
                }
            case 8:
                this.f17773o.f17852g.f17759s.z0();
                return;
            case AbstractC1557c.f15654c /* 9 */:
                this.f17773o.f17852g.f17759s.G();
                return;
            case AbstractC1557c.f15656e /* 10 */:
                this.f17773o.f17852g.g(c1912s0, true);
                return;
            default:
                r1 r1Var2 = this.f17773o.f17852g.f17759s;
                if (r1Var2 == null || !r1Var2.M0(1)) {
                    return;
                }
                r1Var2.h();
                return;
        }
    }

    public /* synthetic */ C0(L0 l02, u1.Y y2) {
        this.f17772n = 1;
        this.f17773o = l02;
    }
}
