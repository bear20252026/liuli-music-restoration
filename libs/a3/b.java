package a3;

import C3.l;
import N.C0346d;
import N.C0357i0;
import N.V;
import N.z0;
import T0.k;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import e4.AbstractC0691c;
import f0.C0702f;
import g0.AbstractC0727d;
import g0.C0735l;
import g0.r;
import i0.InterfaceC0811d;
import l0.AbstractC0944b;
import o3.g;
import o3.o;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public final class b extends AbstractC0944b implements z0 {

    /* renamed from: r, reason: collision with root package name */
    public final Drawable f8055r;

    /* renamed from: s, reason: collision with root package name */
    public final C0357i0 f8056s;

    /* renamed from: t, reason: collision with root package name */
    public final C0357i0 f8057t;

    /* renamed from: u, reason: collision with root package name */
    public final o f8058u;

    public b(Drawable drawable) {
        l.f(drawable, "drawable");
        this.f8055r = drawable;
        V v4 = V.f5595s;
        this.f8056s = C0346d.Q(0, v4);
        g gVar = d.f8060a;
        this.f8057t = C0346d.Q(new C0702f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : AbstractC0691c.i(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())), v4);
        this.f8058u = AbstractC1291E.u(new A.b(25, this));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // N.z0
    public final void a() {
        Drawable.Callback callback = (Drawable.Callback) this.f8058u.getValue();
        Drawable drawable = this.f8055r;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // N.z0
    public final void b() {
        d();
    }

    @Override // l0.AbstractC0944b
    public final void c(float f5) {
        this.f8055r.setAlpha(m4.d.q(E3.a.g0(f5 * 255), 0, 255));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // N.z0
    public final void d() {
        Drawable drawable = this.f8055r;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // l0.AbstractC0944b
    public final void e(C0735l c0735l) {
        this.f8055r.setColorFilter(c0735l != null ? c0735l.f9671a : null);
    }

    @Override // l0.AbstractC0944b
    public final void f(k kVar) {
        int i5;
        l.f(kVar, "layoutDirection");
        int ordinal = kVar.ordinal();
        if (ordinal != 0) {
            i5 = 1;
            if (ordinal != 1) {
                throw new RuntimeException();
            }
        } else {
            i5 = 0;
        }
        this.f8055r.setLayoutDirection(i5);
    }

    @Override // l0.AbstractC0944b
    public final long h() {
        return ((C0702f) this.f8057t.getValue()).f9529a;
    }

    @Override // l0.AbstractC0944b
    public final void i(InterfaceC0811d interfaceC0811d) {
        l.f(interfaceC0811d, "<this>");
        r I = interfaceC0811d.H().I();
        ((Number) this.f8056s.getValue()).intValue();
        int g02 = E3.a.g0(C0702f.d(interfaceC0811d.d()));
        int g03 = E3.a.g0(C0702f.b(interfaceC0811d.d()));
        Drawable drawable = this.f8055r;
        drawable.setBounds(0, 0, g02, g03);
        try {
            I.n();
            drawable.draw(AbstractC0727d.a(I));
        } finally {
            I.m();
        }
    }
}
