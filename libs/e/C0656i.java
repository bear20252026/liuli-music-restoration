package e;

import B2.C0042f;
import N3.InterfaceC0417w;
import d.C0629b;
import d.t;

/* renamed from: e.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0656i extends t {

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0417w f9191d;

    /* renamed from: e, reason: collision with root package name */
    public B3.e f9192e;

    /* renamed from: f, reason: collision with root package name */
    public C0042f f9193f;

    @Override // d.t
    public final void a() {
        C0042f c0042f = this.f9193f;
        if (c0042f != null) {
            c0042f.d();
        }
        C0042f c0042f2 = this.f9193f;
        if (c0042f2 == null) {
            return;
        }
        c0042f2.f581o = false;
    }

    @Override // d.t
    public final void b() {
        C0042f c0042f = this.f9193f;
        if (c0042f != null && !c0042f.f581o) {
            c0042f.d();
            this.f9193f = null;
        }
        if (this.f9193f == null) {
            this.f9193f = new C0042f(this.f9191d, false, this.f9192e, (t) this);
        }
        C0042f c0042f2 = this.f9193f;
        if (c0042f2 != null) {
            ((P3.g) c0042f2.f582p).d(null);
        }
        C0042f c0042f3 = this.f9193f;
        if (c0042f3 == null) {
            return;
        }
        c0042f3.f581o = false;
    }

    @Override // d.t
    public final void c(C0629b c0629b) {
        super.c(c0629b);
        C0042f c0042f = this.f9193f;
        if (c0042f != null) {
            ((P3.g) c0042f.f582p).p(c0629b);
        }
    }

    @Override // d.t
    public final void d(C0629b c0629b) {
        super.d(c0629b);
        C0042f c0042f = this.f9193f;
        if (c0042f != null) {
            c0042f.d();
        }
        if (this.f9126a) {
            this.f9193f = new C0042f(this.f9191d, true, this.f9192e, (t) this);
        }
    }
}
