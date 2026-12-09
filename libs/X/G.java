package X;

import N.C0346d;
import m.C0987A;

/* loaded from: classes.dex */
public final class G extends C0468c {

    /* renamed from: o, reason: collision with root package name */
    public final C0468c f7694o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f7695p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f7696q;

    /* renamed from: r, reason: collision with root package name */
    public B3.c f7697r;

    /* renamed from: s, reason: collision with root package name */
    public B3.c f7698s;

    /* renamed from: t, reason: collision with root package name */
    public final long f7699t;

    public G(C0468c c0468c, B3.c cVar, B3.c cVar2, boolean z4, boolean z5) {
        super(0, l.f7740r, n.l(cVar, (c0468c == null || (r1 = c0468c.f()) == null) ? ((C0467b) n.f7756i.get()).f7709e : r1, z4), n.b(cVar2, (c0468c == null || (r1 = c0468c.i()) == null) ? ((C0467b) n.f7756i.get()).f7710f : r1));
        B3.c i5;
        B3.c f5;
        this.f7694o = c0468c;
        this.f7695p = z4;
        this.f7696q = z5;
        this.f7697r = this.f7709e;
        this.f7698s = this.f7710f;
        this.f7699t = C0346d.C();
    }

    @Override // X.C0468c
    public final void A(C0987A c0987a) {
        t.g();
        throw null;
    }

    @Override // X.C0468c
    public final C0468c B(B3.c cVar, B3.c cVar2) {
        B3.c l5 = n.l(cVar, this.f7697r, true);
        B3.c b5 = n.b(cVar2, this.f7698s);
        return !this.f7695p ? new G(C().B(null, b5), l5, b5, false, true) : C().B(l5, b5);
    }

    public final C0468c C() {
        C0468c c0468c = this.f7694o;
        return c0468c == null ? (C0468c) n.f7756i.get() : c0468c;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void c() {
        C0468c c0468c;
        this.f7726c = true;
        if (!this.f7696q || (c0468c = this.f7694o) == null) {
            return;
        }
        c0468c.c();
    }

    @Override // X.AbstractC0472g
    public final int d() {
        return C().d();
    }

    @Override // X.AbstractC0472g
    public final l e() {
        return C().e();
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final B3.c f() {
        return this.f7697r;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final boolean g() {
        return C().g();
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final int h() {
        return C().h();
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final B3.c i() {
        return this.f7698s;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void k() {
        t.g();
        throw null;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void l() {
        t.g();
        throw null;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void m() {
        C().m();
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void n(B b5) {
        C().n(b5);
    }

    @Override // X.AbstractC0472g
    public final void q(int i5) {
        t.g();
        throw null;
    }

    @Override // X.AbstractC0472g
    public final void r(l lVar) {
        t.g();
        throw null;
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final void s(int i5) {
        C().s(i5);
    }

    @Override // X.C0468c, X.AbstractC0472g
    public final AbstractC0472g t(B3.c cVar) {
        B3.c l5 = n.l(cVar, this.f7697r, true);
        return !this.f7695p ? n.h(C().t(null), l5, true) : C().t(l5);
    }

    @Override // X.C0468c
    public final t v() {
        return C().v();
    }

    @Override // X.C0468c
    public final C0987A w() {
        return C().w();
    }

    @Override // X.C0468c
    /* renamed from: x */
    public final B3.c f() {
        return this.f7697r;
    }
}
