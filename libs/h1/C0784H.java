package h1;

import android.view.WindowInsets;
import c1.C0563c;
import g0.AbstractC0724a;

/* renamed from: h1.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0784H extends J {

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f9892c;

    public C0784H() {
        this.f9892c = AbstractC0724a.h();
    }

    @Override // h1.J
    public U b() {
        WindowInsets build;
        a();
        build = this.f9892c.build();
        U b5 = U.b(null, build);
        b5.f9913a.p(this.f9894b);
        return b5;
    }

    @Override // h1.J
    public void d(C0563c c0563c) {
        this.f9892c.setMandatorySystemGestureInsets(c0563c.d());
    }

    @Override // h1.J
    public void e(C0563c c0563c) {
        this.f9892c.setStableInsets(c0563c.d());
    }

    @Override // h1.J
    public void f(C0563c c0563c) {
        this.f9892c.setSystemGestureInsets(c0563c.d());
    }

    @Override // h1.J
    public void g(C0563c c0563c) {
        this.f9892c.setSystemWindowInsets(c0563c.d());
    }

    @Override // h1.J
    public void h(C0563c c0563c) {
        this.f9892c.setTappableElementInsets(c0563c.d());
    }

    public C0784H(U u4) {
        super(u4);
        WindowInsets.Builder h5;
        WindowInsets a5 = u4.a();
        if (a5 != null) {
            h5 = AbstractC0724a.i(a5);
        } else {
            h5 = AbstractC0724a.h();
        }
        this.f9892c = h5;
    }
}
