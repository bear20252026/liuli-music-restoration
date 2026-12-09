package s;

/* loaded from: classes.dex */
public final class A0 implements InterfaceC1426g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F0 f14204a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0 f14205b;

    public A0(F0 f02, C0 c02) {
        this.f14204a = f02;
        this.f14205b = c02;
    }

    @Override // s.InterfaceC1426g0
    public final float a(float f5) {
        F0 f02 = this.f14204a;
        long d5 = f02.d(f02.g(f5));
        F0 f03 = this.f14205b.f14232a;
        f03.f14260g = 2;
        q.u0 u0Var = f03.f14255b;
        return f02.c(f02.f((u0Var == null || !(f03.f14254a.c() || f03.f14254a.a())) ? F0.a(f03, f03.f14261h, d5, 2) : u0Var.a(d5, f03.f14260g, f03.f14263j)));
    }
}
