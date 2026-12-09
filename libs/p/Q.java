package p;

/* loaded from: classes.dex */
public final class Q implements InterfaceC1233B {

    /* renamed from: a, reason: collision with root package name */
    public final int f13265a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1273y f13266b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13267c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13268d;

    public Q(int i5, A0 a02, int i6, long j5) {
        this.f13265a = i5;
        this.f13266b = a02;
        this.f13267c = i6;
        this.f13268d = j5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q5 = (Q) obj;
        return q5.f13265a == this.f13265a && C3.l.a(q5.f13266b, this.f13266b) && q5.f13267c == this.f13267c && q5.f13268d == this.f13268d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f13268d) + ((AbstractC1254i.c(this.f13267c) + ((this.f13266b.hashCode() + (this.f13265a * 31)) * 31)) * 31);
    }

    @Override // p.InterfaceC1260l
    public final F0 a(B0 b02) {
        return new J0(this.f13265a, this.f13266b.a(b02), this.f13267c, this.f13268d);
    }
}
