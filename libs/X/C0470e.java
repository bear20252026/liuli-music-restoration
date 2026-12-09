package X;

/* renamed from: X.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0470e extends AbstractC0472g {

    /* renamed from: e, reason: collision with root package name */
    public final B3.c f7720e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC0472g f7721f;

    public C0470e(int i5, l lVar, B3.c cVar, AbstractC0472g abstractC0472g) {
        super(i5, lVar);
        this.f7720e = cVar;
        this.f7721f = abstractC0472g;
        abstractC0472g.k();
    }

    @Override // X.AbstractC0472g
    public final void c() {
        if (this.f7726c) {
            return;
        }
        int i5 = this.f7725b;
        AbstractC0472g abstractC0472g = this.f7721f;
        if (i5 != abstractC0472g.d()) {
            a();
        }
        abstractC0472g.l();
        this.f7726c = true;
        synchronized (n.f7749b) {
            int i6 = this.f7727d;
            if (i6 >= 0) {
                n.u(i6);
                this.f7727d = -1;
            }
        }
    }

    @Override // X.AbstractC0472g
    public final B3.c f() {
        return this.f7720e;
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
        t.g();
        throw null;
    }

    @Override // X.AbstractC0472g
    public final void l() {
        t.g();
        throw null;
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
        return new C0470e(this.f7725b, this.f7724a, n.l(cVar, this.f7720e, true), this.f7721f);
    }
}
