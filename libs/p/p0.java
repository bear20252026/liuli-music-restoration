package p;

import N.U0;

/* loaded from: classes.dex */
public final class p0 implements U0 {

    /* renamed from: n, reason: collision with root package name */
    public final t0 f13473n;

    /* renamed from: o, reason: collision with root package name */
    public B3.c f13474o;

    /* renamed from: p, reason: collision with root package name */
    public B3.c f13475p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ q0 f13476q;

    public p0(q0 q0Var, t0 t0Var, B3.c cVar, B3.c cVar2) {
        this.f13476q = q0Var;
        this.f13473n = t0Var;
        this.f13474o = cVar;
        this.f13475p = cVar2;
    }

    public final void a(r0 r0Var) {
        Object invoke = this.f13475p.invoke(r0Var.c());
        boolean g5 = this.f13476q.f13483c.g();
        t0 t0Var = this.f13473n;
        if (g5) {
            t0Var.f(this.f13475p.invoke(r0Var.a()), invoke, (InterfaceC1233B) this.f13474o.invoke(r0Var));
        } else {
            t0Var.h(invoke, (InterfaceC1233B) this.f13474o.invoke(r0Var));
        }
    }

    @Override // N.U0
    public final Object getValue() {
        a(this.f13476q.f13483c.f());
        return this.f13473n.f13516w.getValue();
    }
}
