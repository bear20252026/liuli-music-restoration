package D1;

import u1.C1529p;
import u1.C1530q;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements x1.k {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f1340n = 1;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ u1.r0 f1341o;

    public /* synthetic */ I(E1.a aVar, u1.r0 r0Var) {
        this.f1341o = r0Var;
    }

    @Override // x1.k
    public final void invoke(Object obj) {
        switch (this.f1340n) {
            case 0:
                ((u1.V) obj).y(this.f1341o);
                return;
            default:
                E1.j jVar = (E1.j) obj;
                E.v vVar = jVar.f1961o;
                u1.r0 r0Var = this.f1341o;
                if (vVar != null) {
                    C1530q c1530q = (C1530q) vVar.f1834o;
                    if (c1530q.f15485u == -1) {
                        C1529p a5 = c1530q.a();
                        a5.f15412s = r0Var.f15498a;
                        a5.f15413t = r0Var.f15499b;
                        jVar.f1961o = new E.v(new C1530q(a5), 11, (String) vVar.f1835p);
                    }
                }
                int i5 = r0Var.f15498a;
                return;
        }
    }

    public /* synthetic */ I(u1.r0 r0Var) {
        this.f1341o = r0Var;
    }
}
