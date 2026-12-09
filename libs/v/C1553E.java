package v;

/* renamed from: v.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1553E {

    /* renamed from: a, reason: collision with root package name */
    public final int f15579a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15580b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15581c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15582d;

    public C1553E(int i5, int i6, int i7, int i8) {
        this.f15579a = i5;
        this.f15580b = i6;
        this.f15581c = i7;
        this.f15582d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1553E)) {
            return false;
        }
        C1553E c1553e = (C1553E) obj;
        return this.f15579a == c1553e.f15579a && this.f15580b == c1553e.f15580b && this.f15581c == c1553e.f15581c && this.f15582d == c1553e.f15582d;
    }

    public final int hashCode() {
        return (((((this.f15579a * 31) + this.f15580b) * 31) + this.f15581c) * 31) + this.f15582d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InsetsValues(left=");
        sb.append(this.f15579a);
        sb.append(", top=");
        sb.append(this.f15580b);
        sb.append(", right=");
        sb.append(this.f15581c);
        sb.append(", bottom=");
        return B1.s.j(sb, this.f15582d, ')');
    }
}
