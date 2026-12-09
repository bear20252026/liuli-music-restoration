package p;

/* renamed from: p.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1237F implements InterfaceC1260l {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1273y f13198a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13199b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13200c;

    public C1237F(InterfaceC1273y interfaceC1273y, int i5, long j5) {
        this.f13198a = interfaceC1273y;
        this.f13199b = i5;
        this.f13200c = j5;
    }

    @Override // p.InterfaceC1260l
    public final D0 a(B0 b02) {
        return new G0(this.f13198a.a(b02), this.f13199b, this.f13200c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1237F)) {
            return false;
        }
        C1237F c1237f = (C1237F) obj;
        return C3.l.a(c1237f.f13198a, this.f13198a) && c1237f.f13199b == this.f13199b && c1237f.f13200c == this.f13200c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f13200c) + ((AbstractC1254i.c(this.f13199b) + (this.f13198a.hashCode() * 31)) * 31);
    }
}
