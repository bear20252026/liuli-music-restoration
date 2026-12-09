package z2;

import e4.AbstractC0691c;
import f1.AbstractC0703a;
import java.util.List;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final /* synthetic */ class R0 implements h1, x1.e, g1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17896n;

    public /* synthetic */ R0(int i5) {
        this.f17896n = i5;
    }

    public void a(r1 r1Var, C1914t0 c1914t0) {
        k1.j(r1Var, c1914t0);
    }

    @Override // x1.e
    public void b(Object obj) {
        r1 r1Var = (r1) obj;
        switch (this.f17896n) {
            case 1:
                r1Var.h();
                return;
            case 2:
                r1Var.G();
                return;
            case 3:
                r1Var.s0();
                return;
            case 4:
                r1Var.C0();
                return;
            case AbstractC1557c.f15657f /* 5 */:
            case 8:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
            default:
                r1Var.E();
                return;
            case AbstractC1557c.f15655d /* 6 */:
                r1Var.H0();
                return;
            case 7:
                r1Var.T();
                return;
            case AbstractC1557c.f15654c /* 9 */:
                r1Var.B0();
                return;
            case AbstractC1557c.f15656e /* 10 */:
                r1Var.z0();
                return;
            case 13:
                r1Var.b0();
                return;
            case 16:
                r1Var.stop();
                return;
            case 18:
                r1Var.b();
                return;
            case 19:
                r1Var.V();
                return;
        }
    }

    @Override // z2.g1
    public void c(r1 r1Var, C1912s0 c1912s0, List list) {
        switch (this.f17896n) {
            case 12:
                r1Var.n0(list);
                return;
            default:
                r1Var.n0(list);
                return;
        }
    }

    @Override // z2.h1
    public Object f(B0 b02, C1912s0 c1912s0, int i5) {
        switch (this.f17896n) {
            case 0:
                AbstractC0703a.p(b02);
                throw null;
            case AbstractC1557c.f15657f /* 5 */:
                return b02.m(c1912s0);
            case 8:
                AbstractC0703a.p(b02);
                throw null;
            case 11:
                b02.s(c1912s0);
                b02.f17745e.getClass();
                return AbstractC0691c.v(new z1(-6));
            case 15:
                AbstractC0703a.p(b02);
                throw null;
            case 17:
                AbstractC0703a.p(b02);
                throw null;
            case 20:
                AbstractC0703a.p(b02);
                throw null;
            case 22:
                AbstractC0703a.p(b02);
                throw null;
            default:
                b02.s(c1912s0);
                b02.f17745e.getClass();
                return AbstractC0691c.v(new z1(-6));
        }
    }

    public /* synthetic */ R0(int i5, Object obj) {
        this.f17896n = i5;
    }

    public /* synthetic */ R0(Object obj, int i5, Object obj2) {
        this.f17896n = i5;
    }

    public /* synthetic */ R0(String str, int i5, int i6, C1889g0 c1889g0, int i7) {
        this.f17896n = i7;
    }
}
