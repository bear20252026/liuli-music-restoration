package X;

import N.C0346d;

/* loaded from: classes.dex */
public final class H extends AbstractC0472g {

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC0472g f7700e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7701f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7702g;

    /* renamed from: h, reason: collision with root package name */
    public B3.c f7703h;

    /* renamed from: i, reason: collision with root package name */
    public final long f7704i;

    public H(AbstractC0472g abstractC0472g, B3.c cVar, boolean z4) {
        super(0, l.f7740r);
        B3.c f5;
        this.f7700e = abstractC0472g;
        this.f7701f = false;
        this.f7702g = z4;
        this.f7703h = n.l(cVar, (abstractC0472g == null || (f5 = abstractC0472g.f()) == null) ? ((C0467b) n.f7756i.get()).f7709e : f5, false);
        this.f7704i = C0346d.C();
    }

    @Override // X.AbstractC0472g
    public final void c() {
        AbstractC0472g abstractC0472g;
        this.f7726c = true;
        if (!this.f7702g || (abstractC0472g = this.f7700e) == null) {
            return;
        }
        abstractC0472g.c();
    }

    @Override // X.AbstractC0472g
    public final int d() {
        return u().d();
    }

    @Override // X.AbstractC0472g
    public final l e() {
        return u().e();
    }

    @Override // X.AbstractC0472g
    public final B3.c f() {
        return this.f7703h;
    }

    @Override // X.AbstractC0472g
    public final boolean g() {
        return u().g();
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
        u().m();
    }

    @Override // X.AbstractC0472g
    public final void n(B b5) {
        u().n(b5);
    }

    @Override // X.AbstractC0472g
    public final AbstractC0472g t(B3.c cVar) {
        B3.c l5 = n.l(cVar, this.f7703h, true);
        return !this.f7701f ? n.h(u().t(null), l5, true) : u().t(l5);
    }

    public final AbstractC0472g u() {
        AbstractC0472g abstractC0472g = this.f7700e;
        return abstractC0472g == null ? (AbstractC0472g) n.f7756i.get() : abstractC0472g;
    }
}
