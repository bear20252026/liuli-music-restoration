package d;

import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.J;

/* loaded from: classes.dex */
public final class z implements androidx.lifecycle.r, InterfaceC0630c {

    /* renamed from: n, reason: collision with root package name */
    public final J f9139n;

    /* renamed from: o, reason: collision with root package name */
    public final t f9140o;

    /* renamed from: p, reason: collision with root package name */
    public C0623A f9141p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0625C f9142q;

    public z(C0625C c0625c, J j5, t tVar) {
        C3.l.f(tVar, "onBackPressedCallback");
        this.f9142q = c0625c;
        this.f9139n = j5;
        this.f9140o = tVar;
        j5.a(this);
    }

    @Override // d.InterfaceC0630c
    public final void cancel() {
        this.f9139n.n(this);
        t tVar = this.f9140o;
        tVar.getClass();
        tVar.f9127b.remove(this);
        C0623A c0623a = this.f9141p;
        if (c0623a != null) {
            c0623a.cancel();
        }
        this.f9141p = null;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        if (enumC0519n == EnumC0519n.ON_START) {
            this.f9141p = this.f9142q.b(this.f9140o);
            return;
        }
        if (enumC0519n != EnumC0519n.ON_STOP) {
            if (enumC0519n == EnumC0519n.ON_DESTROY) {
                cancel();
            }
        } else {
            C0623A c0623a = this.f9141p;
            if (c0623a != null) {
                c0623a.cancel();
            }
        }
    }
}
