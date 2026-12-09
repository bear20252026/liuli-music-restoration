package X;

/* renamed from: X.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0471f extends AbstractC0472g {

    /* renamed from: e, reason: collision with root package name */
    public final B3.c f7722e;

    /* renamed from: f, reason: collision with root package name */
    public int f7723f;

    public C0471f(int i5, l lVar, B3.c cVar) {
        super(i5, lVar);
        this.f7722e = cVar;
        this.f7723f = 1;
    }

    @Override // X.AbstractC0472g
    public final void c() {
        if (this.f7726c) {
            return;
        }
        l();
        this.f7726c = true;
        synchronized (n.f7749b) {
            int i5 = this.f7727d;
            if (i5 >= 0) {
                n.u(i5);
                this.f7727d = -1;
            }
        }
    }

    @Override // X.AbstractC0472g
    public final B3.c f() {
        return this.f7722e;
    }

    @Override // X.AbstractC0472g
    public final boolean g() {
        return true;
    }

    @Override // X.AbstractC0472g
    public final B3.c i() {
        return null;
    }

    @Override // X.AbstractC0472g
    public final void k() {
        this.f7723f++;
    }

    @Override // X.AbstractC0472g
    public final void l() {
        int i5 = this.f7723f - 1;
        this.f7723f = i5;
        if (i5 == 0) {
            a();
        }
    }

    @Override // X.AbstractC0472g
    public final void m() {
    }

    @Override // X.AbstractC0472g
    public final void n(B b5) {
        B2.C c5 = n.f7748a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // X.AbstractC0472g
    public final AbstractC0472g t(B3.c cVar) {
        n.d(this);
        return new C0470e(this.f7725b, this.f7724a, n.l(cVar, this.f7722e, true), this);
    }
}
