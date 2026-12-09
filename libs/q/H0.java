package q;

import N.C0346d;
import N.C0351f0;
import s.InterfaceC1461y0;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class H0 implements InterfaceC1461y0 {

    /* renamed from: i, reason: collision with root package name */
    public static final E.v f13692i;

    /* renamed from: a, reason: collision with root package name */
    public final C0351f0 f13693a;

    /* renamed from: e, reason: collision with root package name */
    public float f13697e;

    /* renamed from: b, reason: collision with root package name */
    public final C0351f0 f13694b = C0346d.O(0);

    /* renamed from: c, reason: collision with root package name */
    public final u.l f13695c = new u.l();

    /* renamed from: d, reason: collision with root package name */
    public final C0351f0 f13696d = C0346d.O(Integer.MAX_VALUE);

    /* renamed from: f, reason: collision with root package name */
    public final s.r f13698f = new s.r(new B2.b0(29, this));

    /* renamed from: g, reason: collision with root package name */
    public final N.F f13699g = C0346d.F(new G0(this, 1));

    /* renamed from: h, reason: collision with root package name */
    public final N.F f13700h = C0346d.F(new G0(this, 0));

    static {
        F0 f02 = F0.f13685o;
        C1348q c1348q = C1348q.f13873t;
        E.v vVar = W.m.f7549a;
        f13692i = new E.v(f02, 25, c1348q);
    }

    public H0(int i5) {
        this.f13693a = C0346d.O(i5);
    }

    @Override // s.InterfaceC1461y0
    public final boolean a() {
        return ((Boolean) this.f13700h.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final boolean b() {
        return this.f13698f.b();
    }

    @Override // s.InterfaceC1461y0
    public final boolean c() {
        return ((Boolean) this.f13699g.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final Object d(n0 n0Var, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        Object d5 = this.f13698f.d(n0Var, eVar, interfaceC1488d);
        return d5 == t3.a.f14864n ? d5 : o3.z.f13166a;
    }

    @Override // s.InterfaceC1461y0
    public final float e(float f5) {
        return this.f13698f.e(f5);
    }

    public final int f() {
        return this.f13693a.j();
    }
}
