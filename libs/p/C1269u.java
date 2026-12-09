package p;

/* renamed from: p.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1269u {

    /* renamed from: a, reason: collision with root package name */
    public double f13520a;

    /* renamed from: b, reason: collision with root package name */
    public double f13521b;

    public C1269u(double d5, double d6) {
        this.f13520a = d5;
        this.f13521b = d6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1269u)) {
            return false;
        }
        C1269u c1269u = (C1269u) obj;
        return Double.compare(this.f13520a, c1269u.f13520a) == 0 && Double.compare(this.f13521b, c1269u.f13521b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f13521b) + (Double.hashCode(this.f13520a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f13520a + ", _imaginary=" + this.f13521b + ')';
    }
}
