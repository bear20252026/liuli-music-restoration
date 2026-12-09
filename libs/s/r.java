package s;

import N.C0346d;
import N.C0357i0;
import N3.AbstractC0419y;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class r implements InterfaceC1461y0 {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f14533a;

    /* renamed from: b, reason: collision with root package name */
    public final C1445q f14534b = new C1445q(this);

    /* renamed from: c, reason: collision with root package name */
    public final q.q0 f14535c = new q.q0();

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f14536d;

    /* renamed from: e, reason: collision with root package name */
    public final C0357i0 f14537e;

    /* renamed from: f, reason: collision with root package name */
    public final C0357i0 f14538f;

    public r(B3.c cVar) {
        this.f14533a = cVar;
        Boolean bool = Boolean.FALSE;
        N.V v4 = N.V.f5595s;
        this.f14536d = C0346d.Q(bool, v4);
        this.f14537e = C0346d.Q(bool, v4);
        this.f14538f = C0346d.Q(bool, v4);
    }

    @Override // s.InterfaceC1461y0
    public final boolean b() {
        return ((Boolean) this.f14536d.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final Object d(q.n0 n0Var, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        Object f5 = AbstractC0419y.f(new C1443p(this, n0Var, eVar, null), interfaceC1488d);
        return f5 == t3.a.f14864n ? f5 : o3.z.f13166a;
    }

    @Override // s.InterfaceC1461y0
    public final float e(float f5) {
        return ((Number) this.f14533a.invoke(Float.valueOf(f5))).floatValue();
    }
}
