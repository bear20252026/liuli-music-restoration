package d;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.InterfaceC0524t;

/* renamed from: d.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0633f implements androidx.lifecycle.r {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0625C f9080n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l f9081o;

    public /* synthetic */ C0633f(C0625C c0625c, l lVar) {
        this.f9080n = c0625c;
        this.f9081o = lVar;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        C0625C c0625c = this.f9080n;
        C3.l.f(c0625c, "$dispatcher");
        l lVar = this.f9081o;
        C3.l.f(lVar, "this$0");
        if (enumC0519n == EnumC0519n.ON_CREATE) {
            OnBackInvokedDispatcher a5 = C0634g.f9082a.a(lVar);
            C3.l.f(a5, "invoker");
            c0625c.f9061e = a5;
            c0625c.e(c0625c.f9063g);
        }
    }
}
