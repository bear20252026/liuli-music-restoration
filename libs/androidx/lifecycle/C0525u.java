package androidx.lifecycle;

/* renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0525u {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0520o f8584a;

    /* renamed from: b, reason: collision with root package name */
    public r f8585b;

    public final void a(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
        EnumC0520o a5 = enumC0519n.a();
        EnumC0520o enumC0520o = this.f8584a;
        C3.l.f(enumC0520o, "state1");
        if (a5.compareTo(enumC0520o) < 0) {
            enumC0520o = a5;
        }
        this.f8584a = enumC0520o;
        this.f8585b.f(interfaceC0524t, enumC0519n);
        this.f8584a = a5;
    }
}
