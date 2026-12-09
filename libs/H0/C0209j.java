package H0;

/* renamed from: H0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0209j extends AbstractC0211l {

    /* renamed from: a, reason: collision with root package name */
    public final String f2887a;

    /* renamed from: b, reason: collision with root package name */
    public final H f2888b;

    public C0209j(String str, H h5) {
        this.f2887a = str;
        this.f2888b = h5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0209j)) {
            return false;
        }
        C0209j c0209j = (C0209j) obj;
        if (!C3.l.a(this.f2887a, c0209j.f2887a)) {
            return false;
        }
        if (!C3.l.a(this.f2888b, c0209j.f2888b)) {
            return false;
        }
        c0209j.getClass();
        return C3.l.a(null, null);
    }

    public final int hashCode() {
        int hashCode = this.f2887a.hashCode() * 31;
        H h5 = this.f2888b;
        return (hashCode + (h5 != null ? h5.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return B1.s.k(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f2887a, ')');
    }
}
