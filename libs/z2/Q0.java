package z2;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class Q0 implements f1, g1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i1 f17893n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17894o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f17895p;

    public /* synthetic */ Q0(i1 i1Var, int i5, int i6) {
        this.f17893n = i1Var;
        this.f17894o = i5;
        this.f17895p = i6;
    }

    @Override // z2.f1
    public void a(r1 r1Var, C1912s0 c1912s0) {
        int i5 = this.f17894o;
        i1 i1Var = this.f17893n;
        r1Var.x0(i1Var.s1(c1912s0, r1Var, i5), i1Var.s1(c1912s0, r1Var, this.f17895p));
    }

    @Override // z2.g1
    public void c(r1 r1Var, C1912s0 c1912s0, List list) {
        int i5 = this.f17894o;
        i1 i1Var = this.f17893n;
        r1Var.m0(i1Var.s1(c1912s0, r1Var, i5), i1Var.s1(c1912s0, r1Var, this.f17895p), list);
    }
}
