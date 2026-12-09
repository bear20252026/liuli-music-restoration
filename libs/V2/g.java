package V2;

import androidx.lifecycle.EnumC0520o;
import androidx.lifecycle.InterfaceC0510e;
import androidx.lifecycle.InterfaceC0523s;
import androidx.lifecycle.J;

/* loaded from: classes.dex */
public final class g extends J {

    /* renamed from: e, reason: collision with root package name */
    public static final g f7389e = new J();

    /* renamed from: f, reason: collision with root package name */
    public static final f f7390f = new Object();

    @Override // androidx.lifecycle.J
    public final void a(InterfaceC0523s interfaceC0523s) {
        if (!(interfaceC0523s instanceof InterfaceC0510e)) {
            throw new IllegalArgumentException((interfaceC0523s + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC0510e interfaceC0510e = (InterfaceC0510e) interfaceC0523s;
        interfaceC0510e.getClass();
        f fVar = f7390f;
        C3.l.f(fVar, "owner");
        interfaceC0510e.g(fVar);
        interfaceC0510e.b(fVar);
    }

    @Override // androidx.lifecycle.J
    public final EnumC0520o j() {
        return EnumC0520o.f8581r;
    }

    @Override // androidx.lifecycle.J
    public final void n(InterfaceC0523s interfaceC0523s) {
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
