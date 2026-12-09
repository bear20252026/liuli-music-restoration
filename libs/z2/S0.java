package z2;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class S0 implements f1, g1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17901n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i1 f17902o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f17903p;

    public /* synthetic */ S0(i1 i1Var, int i5, int i6) {
        this.f17901n = i6;
        this.f17902o = i1Var;
        this.f17903p = i5;
    }

    @Override // z2.f1
    public void a(r1 r1Var, C1912s0 c1912s0) {
        switch (this.f17901n) {
            case 0:
                r1Var.s(this.f17902o.s1(c1912s0, r1Var, this.f17903p));
                return;
            default:
                r1Var.r0(this.f17902o.s1(c1912s0, r1Var, this.f17903p));
                return;
        }
    }

    @Override // z2.g1
    public void c(r1 r1Var, C1912s0 c1912s0, List list) {
        switch (this.f17901n) {
            case 1:
                r1Var.y(this.f17902o.s1(c1912s0, r1Var, this.f17903p), list);
                return;
            case 2:
                i1 i1Var = this.f17902o;
                i1Var.getClass();
                int size = list.size();
                int i5 = this.f17903p;
                if (size == 1) {
                    r1Var.H(i1Var.s1(c1912s0, r1Var, i5), (u1.G) list.get(0));
                    return;
                } else {
                    r1Var.m0(i1Var.s1(c1912s0, r1Var, i5), i1Var.s1(c1912s0, r1Var, i5 + 1), list);
                    return;
                }
            default:
                r1Var.y(this.f17902o.s1(c1912s0, r1Var, this.f17903p), list);
                return;
        }
    }
}
