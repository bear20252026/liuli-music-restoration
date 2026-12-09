package j3;

import androidx.lifecycle.InterfaceC0510e;
import androidx.lifecycle.InterfaceC0524t;

/* renamed from: j3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0857d implements InterfaceC0510e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0860g f10409n;

    public C0857d(C0860g c0860g) {
        this.f10409n = c0860g;
    }

    @Override // androidx.lifecycle.InterfaceC0510e
    public final void g(InterfaceC0524t interfaceC0524t) {
        C3.l.f(interfaceC0524t, "owner");
        this.f10409n.f10425k = false;
        C0860g.a(this.f10409n);
    }

    @Override // androidx.lifecycle.InterfaceC0510e
    public final void i(InterfaceC0524t interfaceC0524t) {
        this.f10409n.f10425k = true;
        C0860g.a(this.f10409n);
    }
}
