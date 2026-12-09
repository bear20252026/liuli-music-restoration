package v;

/* renamed from: v.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1578y implements X {

    /* renamed from: a, reason: collision with root package name */
    public final X f15719a;

    /* renamed from: b, reason: collision with root package name */
    public final X f15720b;

    public C1578y(X x4, X x5) {
        this.f15719a = x4;
        this.f15720b = x5;
    }

    @Override // v.X
    public final int a(T0.b bVar, T0.k kVar) {
        int a5 = this.f15719a.a(bVar, kVar) - this.f15720b.a(bVar, kVar);
        if (a5 < 0) {
            return 0;
        }
        return a5;
    }

    @Override // v.X
    public final int b(T0.b bVar, T0.k kVar) {
        int b5 = this.f15719a.b(bVar, kVar) - this.f15720b.b(bVar, kVar);
        if (b5 < 0) {
            return 0;
        }
        return b5;
    }

    @Override // v.X
    public final int c(T0.b bVar) {
        int c5 = this.f15719a.c(bVar) - this.f15720b.c(bVar);
        if (c5 < 0) {
            return 0;
        }
        return c5;
    }

    @Override // v.X
    public final int d(T0.b bVar) {
        int d5 = this.f15719a.d(bVar) - this.f15720b.d(bVar);
        if (d5 < 0) {
            return 0;
        }
        return d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578y)) {
            return false;
        }
        C1578y c1578y = (C1578y) obj;
        return C3.l.a(c1578y.f15719a, this.f15719a) && C3.l.a(c1578y.f15720b, this.f15720b);
    }

    public final int hashCode() {
        return this.f15720b.hashCode() + (this.f15719a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f15719a + " - " + this.f15720b + ')';
    }
}
