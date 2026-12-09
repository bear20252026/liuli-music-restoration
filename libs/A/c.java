package A;

import F0.f;
import F0.i;
import F0.p;
import F0.s;
import F0.t;
import I3.d;
import q.C1354x;
import u.l;

/* loaded from: classes.dex */
public final class c extends C1354x {

    /* renamed from: U, reason: collision with root package name */
    public boolean f6U;

    /* renamed from: V, reason: collision with root package name */
    public B3.c f7V;

    /* renamed from: W, reason: collision with root package name */
    public final b f8W;

    public c(boolean z4, l lVar, boolean z5, f fVar, B3.c cVar) {
        super(lVar, null, z5, null, fVar, new a(0, cVar, z4));
        this.f6U = z4;
        this.f7V = cVar;
        this.f8W = new b(0, this);
    }

    @Override // q.C1354x
    public final void S0(i iVar) {
        G0.a aVar = this.f6U ? G0.a.f2687n : G0.a.f2688o;
        d[] dVarArr = s.f2218a;
        t tVar = p.f2183B;
        d dVar = s.f2218a[22];
        tVar.a(iVar, aVar);
    }
}
