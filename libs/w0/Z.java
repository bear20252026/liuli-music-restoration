package w0;

import N.AbstractC0375s;

/* loaded from: classes.dex */
public final class Z extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16048o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ a0 f16049p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z(a0 a0Var, int i5) {
        super(2);
        this.f16048o = i5;
        this.f16049p = a0Var;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f16048o) {
            case 0:
                this.f16049p.a().f16012o = (AbstractC0375s) obj2;
                return o3.z.f13166a;
            case 1:
                C1612F a5 = this.f16049p.a();
                ((y0.D) obj).Y(new C1609C(a5, (B3.e) obj2, a5.f16010C));
                return o3.z.f13166a;
            default:
                y0.D d5 = (y0.D) obj;
                C1612F c1612f = d5.f16956K;
                a0 a0Var = this.f16049p;
                if (c1612f == null) {
                    c1612f = new C1612F(d5, a0Var.f16051a);
                    d5.f16956K = c1612f;
                }
                a0Var.f16052b = c1612f;
                a0Var.a().e();
                C1612F a6 = a0Var.a();
                d0 d0Var = a6.f16013p;
                d0 d0Var2 = a0Var.f16051a;
                if (d0Var != d0Var2) {
                    a6.f16013p = d0Var2;
                    a6.f(false);
                    y0.D.S(a6.f16011n, false, 7);
                }
                return o3.z.f13166a;
        }
    }
}
