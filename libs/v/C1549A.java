package v;

/* renamed from: v.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1549A implements X {

    /* renamed from: a, reason: collision with root package name */
    public final int f15565a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final int f15566b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final int f15567c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f15568d = 0;

    @Override // v.X
    public final int a(T0.b bVar, T0.k kVar) {
        return this.f15565a;
    }

    @Override // v.X
    public final int b(T0.b bVar, T0.k kVar) {
        return this.f15567c;
    }

    @Override // v.X
    public final int c(T0.b bVar) {
        return this.f15566b;
    }

    @Override // v.X
    public final int d(T0.b bVar) {
        return this.f15568d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1549A)) {
            return false;
        }
        C1549A c1549a = (C1549A) obj;
        return this.f15565a == c1549a.f15565a && this.f15566b == c1549a.f15566b && this.f15567c == c1549a.f15567c && this.f15568d == c1549a.f15568d;
    }

    public final int hashCode() {
        return (((((this.f15565a * 31) + this.f15566b) * 31) + this.f15567c) * 31) + this.f15568d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        sb.append(this.f15565a);
        sb.append(", top=");
        sb.append(this.f15566b);
        sb.append(", right=");
        sb.append(this.f15567c);
        sb.append(", bottom=");
        return B1.s.j(sb, this.f15568d, ')');
    }
}
