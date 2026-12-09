package H0;

/* renamed from: H0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0210k extends AbstractC0211l {

    /* renamed from: a, reason: collision with root package name */
    public final String f2889a;

    /* renamed from: b, reason: collision with root package name */
    public final H f2890b;

    public C0210k(String str, H h5) {
        this.f2889a = str;
        this.f2890b = h5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0210k)) {
            return false;
        }
        C0210k c0210k = (C0210k) obj;
        if (!C3.l.a(this.f2889a, c0210k.f2889a)) {
            return false;
        }
        if (!C3.l.a(this.f2890b, c0210k.f2890b)) {
            return false;
        }
        c0210k.getClass();
        return C3.l.a(null, null);
    }

    public final int hashCode() {
        int hashCode = this.f2889a.hashCode() * 31;
        H h5 = this.f2890b;
        return (hashCode + (h5 != null ? h5.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return B1.s.k(new StringBuilder("LinkAnnotation.Url(url="), this.f2889a, ')');
    }
}
