package androidx.lifecycle;

import A2.C0032v;
import android.os.Handler;

/* loaded from: classes.dex */
public final class B implements InterfaceC0524t {

    /* renamed from: v, reason: collision with root package name */
    public static final B f8516v = new B();

    /* renamed from: n, reason: collision with root package name */
    public int f8517n;

    /* renamed from: o, reason: collision with root package name */
    public int f8518o;

    /* renamed from: r, reason: collision with root package name */
    public Handler f8521r;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8519p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f8520q = true;

    /* renamed from: s, reason: collision with root package name */
    public final C0526v f8522s = new C0526v(this);

    /* renamed from: t, reason: collision with root package name */
    public final F1.I f8523t = new F1.I(7, this);

    /* renamed from: u, reason: collision with root package name */
    public final C0032v f8524u = new C0032v(this);

    public final void c() {
        int i5 = this.f8518o + 1;
        this.f8518o = i5;
        if (i5 == 1) {
            if (this.f8519p) {
                this.f8522s.t(EnumC0519n.ON_RESUME);
                this.f8519p = false;
            } else {
                Handler handler = this.f8521r;
                C3.l.c(handler);
                handler.removeCallbacks(this.f8523t);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0524t
    public final J f() {
        return this.f8522s;
    }
}
