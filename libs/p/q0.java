package p;

import N.C0346d;
import N.C0357i0;

/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final B0 f13481a;

    /* renamed from: b, reason: collision with root package name */
    public final C0357i0 f13482b = C0346d.Q(null, N.V.f5595s);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f13483c;

    public q0(v0 v0Var, B0 b02, String str) {
        this.f13483c = v0Var;
        this.f13481a = b02;
    }

    public final p0 a(B3.c cVar, B3.c cVar2) {
        C0357i0 c0357i0 = this.f13482b;
        p0 p0Var = (p0) c0357i0.getValue();
        v0 v0Var = this.f13483c;
        if (p0Var == null) {
            Object invoke = cVar2.invoke(v0Var.f13531a.a());
            Object invoke2 = cVar2.invoke(v0Var.f13531a.a());
            B0 b02 = this.f13481a;
            r rVar = (r) b02.f13180a.invoke(invoke2);
            rVar.d();
            t0 t0Var = new t0(v0Var, invoke, rVar, b02);
            p0Var = new p0(this, t0Var, cVar, cVar2);
            c0357i0.setValue(p0Var);
            v0Var.f13539i.add(t0Var);
        }
        p0Var.f13475p = cVar2;
        p0Var.f13474o = cVar;
        p0Var.a(v0Var.f());
        return p0Var;
    }
}
