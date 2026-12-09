package z2;

/* renamed from: z2.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1901m0 implements InterfaceC1921x, u1.V {

    /* renamed from: n, reason: collision with root package name */
    public final O0 f18124n;

    /* renamed from: o, reason: collision with root package name */
    public final C1916u0 f18125o;

    public C1901m0(O0 o02, C1916u0 c1916u0) {
        this.f18124n = o02;
        this.f18125o = c1916u0;
    }

    @Override // u1.V
    public final void Q(u1.U u4) {
        if (u4.f15100a.a(4, 5, 14, 0)) {
            this.f18124n.f(this.f18125o, false);
        }
    }

    @Override // z2.InterfaceC1921x
    public final void b() {
        O0 o02 = this.f18124n;
        C1916u0 c1916u0 = this.f18125o;
        if (o02.d(c1916u0)) {
            o02.g(c1916u0);
        }
        o02.f(c1916u0, false);
    }

    @Override // z2.InterfaceC1921x
    public final void i() {
        this.f18124n.f(this.f18125o, false);
    }

    @Override // z2.InterfaceC1921x
    public final void u() {
        this.f18124n.f(this.f18125o, false);
    }

    public final void w(boolean z4) {
        if (z4) {
            this.f18124n.f(this.f18125o, false);
        }
    }
}
