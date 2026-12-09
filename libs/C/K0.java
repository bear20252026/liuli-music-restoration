package C;

import N.C0346d;
import s.InterfaceC1461y0;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public final class K0 implements InterfaceC1461y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1461y0 f757a;

    /* renamed from: b, reason: collision with root package name */
    public final N.F f758b;

    /* renamed from: c, reason: collision with root package name */
    public final N.F f759c;

    public K0(InterfaceC1461y0 interfaceC1461y0, N0 n02) {
        this.f757a = interfaceC1461y0;
        this.f758b = C0346d.F(new J0(n02, 1));
        this.f759c = C0346d.F(new J0(n02, 0));
    }

    @Override // s.InterfaceC1461y0
    public final boolean a() {
        return ((Boolean) this.f759c.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final boolean b() {
        return this.f757a.b();
    }

    @Override // s.InterfaceC1461y0
    public final boolean c() {
        return ((Boolean) this.f758b.getValue()).booleanValue();
    }

    @Override // s.InterfaceC1461y0
    public final Object d(q.n0 n0Var, B3.e eVar, InterfaceC1488d interfaceC1488d) {
        return this.f757a.d(n0Var, eVar, interfaceC1488d);
    }

    @Override // s.InterfaceC1461y0
    public final float e(float f5) {
        return this.f757a.e(f5);
    }
}
