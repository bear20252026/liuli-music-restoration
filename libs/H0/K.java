package H0;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final String f2853a;

    public K(String str) {
        this.f2853a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof K) {
            return C3.l.a(this.f2853a, ((K) obj).f2853a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2853a.hashCode();
    }

    public final String toString() {
        return B1.s.k(new StringBuilder("UrlAnnotation(url="), this.f2853a, ')');
    }
}
