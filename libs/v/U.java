package v;

/* loaded from: classes.dex */
public final class U implements X {

    /* renamed from: a, reason: collision with root package name */
    public final X f15616a;

    /* renamed from: b, reason: collision with root package name */
    public final X f15617b;

    public U(X x4, X x5) {
        this.f15616a = x4;
        this.f15617b = x5;
    }

    @Override // v.X
    public final int a(T0.b bVar, T0.k kVar) {
        return Math.max(this.f15616a.a(bVar, kVar), this.f15617b.a(bVar, kVar));
    }

    @Override // v.X
    public final int b(T0.b bVar, T0.k kVar) {
        return Math.max(this.f15616a.b(bVar, kVar), this.f15617b.b(bVar, kVar));
    }

    @Override // v.X
    public final int c(T0.b bVar) {
        return Math.max(this.f15616a.c(bVar), this.f15617b.c(bVar));
    }

    @Override // v.X
    public final int d(T0.b bVar) {
        return Math.max(this.f15616a.d(bVar), this.f15617b.d(bVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u4 = (U) obj;
        return C3.l.a(u4.f15616a, this.f15616a) && C3.l.a(u4.f15617b, this.f15617b);
    }

    public final int hashCode() {
        return (this.f15617b.hashCode() * 31) + this.f15616a.hashCode();
    }

    public final String toString() {
        return "(" + this.f15616a + " ∪ " + this.f15617b + ')';
    }
}
