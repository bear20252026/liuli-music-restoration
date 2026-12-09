package y;

import p3.AbstractC1306n;
import x.InterfaceC1716q;

/* loaded from: classes.dex */
public final class n implements InterfaceC1716q {

    /* renamed from: a, reason: collision with root package name */
    public final D f16890a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16891b;

    public n(C1739d c1739d, int i5) {
        this.f16890a = c1739d;
        this.f16891b = i5;
    }

    @Override // x.InterfaceC1716q
    public final int a() {
        return this.f16890a.l();
    }

    @Override // x.InterfaceC1716q
    public final int b() {
        return Math.min(r0.l() - 1, ((C1745j) AbstractC1306n.t0(this.f16890a.k().f16922a)).f16874a + this.f16891b);
    }

    @Override // x.InterfaceC1716q
    public final boolean c() {
        return !this.f16890a.k().f16922a.isEmpty();
    }

    @Override // x.InterfaceC1716q
    public final void d() {
        y0.D d5 = (y0.D) this.f16890a.f16815w.getValue();
        if (d5 != null) {
            d5.k();
        }
    }

    @Override // x.InterfaceC1716q
    public final int e() {
        return Math.max(0, this.f16890a.f16796d - this.f16891b);
    }
}
