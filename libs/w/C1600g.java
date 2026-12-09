package w;

import p3.AbstractC1306n;
import x.InterfaceC1716q;
import y0.D;

/* renamed from: w.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1600g implements InterfaceC1716q {

    /* renamed from: a, reason: collision with root package name */
    public final x f15859a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15860b;

    public C1600g(x xVar, int i5) {
        this.f15859a = xVar;
        this.f15860b = i5;
    }

    @Override // x.InterfaceC1716q
    public final int a() {
        return this.f15859a.g().f15930m;
    }

    @Override // x.InterfaceC1716q
    public final int b() {
        return Math.min(a() - 1, ((q) AbstractC1306n.t0(this.f15859a.g().f15927j)).f15935a + this.f15860b);
    }

    @Override // x.InterfaceC1716q
    public final boolean c() {
        return !this.f15859a.g().f15927j.isEmpty();
    }

    @Override // x.InterfaceC1716q
    public final void d() {
        D d5 = this.f15859a.f15980k;
        if (d5 != null) {
            d5.k();
        }
    }

    @Override // x.InterfaceC1716q
    public final int e() {
        return Math.max(0, this.f15859a.f15973d.b() - this.f15860b);
    }
}
