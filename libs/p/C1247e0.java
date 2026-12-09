package p;

/* renamed from: p.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1247e0 implements InterfaceC1273y {

    /* renamed from: a, reason: collision with root package name */
    public final int f13376a = 0;

    public final boolean equals(Object obj) {
        return (obj instanceof C1247e0) && ((C1247e0) obj).f13376a == this.f13376a;
    }

    public final int hashCode() {
        return this.f13376a;
    }

    @Override // p.InterfaceC1233B, p.InterfaceC1260l
    public final /* bridge */ /* synthetic */ F0 a(B0 b02) {
        return a(C0.f13182a);
    }

    @Override // p.InterfaceC1260l
    public final E0 a(B0 b02) {
        return new K0(this.f13376a);
    }
}
