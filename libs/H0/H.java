package H0;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final C f2842a;

    /* renamed from: b, reason: collision with root package name */
    public final C f2843b;

    /* renamed from: c, reason: collision with root package name */
    public final C f2844c;

    /* renamed from: d, reason: collision with root package name */
    public final C f2845d;

    public H(C c5, C c6, C c7, C c8) {
        this.f2842a = c5;
        this.f2843b = c6;
        this.f2844c = c7;
        this.f2845d = c8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof H)) {
            return false;
        }
        H h5 = (H) obj;
        return C3.l.a(this.f2842a, h5.f2842a) && C3.l.a(this.f2843b, h5.f2843b) && C3.l.a(this.f2844c, h5.f2844c) && C3.l.a(this.f2845d, h5.f2845d);
    }

    public final int hashCode() {
        C c5 = this.f2842a;
        int hashCode = (c5 != null ? c5.hashCode() : 0) * 31;
        C c6 = this.f2843b;
        int hashCode2 = (hashCode + (c6 != null ? c6.hashCode() : 0)) * 31;
        C c7 = this.f2844c;
        int hashCode3 = (hashCode2 + (c7 != null ? c7.hashCode() : 0)) * 31;
        C c8 = this.f2845d;
        return hashCode3 + (c8 != null ? c8.hashCode() : 0);
    }
}
