package androidx.lifecycle;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class H implements r, Closeable {

    /* renamed from: n, reason: collision with root package name */
    public final String f8535n;

    /* renamed from: o, reason: collision with root package name */
    public final G f8536o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8537p;

    public H(String str, G g5) {
        this.f8535n = str;
        this.f8536o = g5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        if (enumC0519n == EnumC0519n.ON_DESTROY) {
            this.f8537p = false;
            interfaceC0524t.f().n(this);
        }
    }

    public final void j(F2.e eVar, J j5) {
        C3.l.f(eVar, "registry");
        C3.l.f(j5, "lifecycle");
        if (!(!this.f8537p)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.f8537p = true;
        j5.a(this);
        eVar.c(this.f8535n, this.f8536o.f8534e);
    }
}
