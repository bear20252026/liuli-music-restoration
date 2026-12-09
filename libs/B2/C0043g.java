package B2;

/* renamed from: B2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0043g {

    /* renamed from: a, reason: collision with root package name */
    public final Z f584a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f585b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f586c;

    public C0043g(Z z4, String str, boolean z5) {
        if (z5 && str == null) {
            throw new IllegalArgumentException(("Argument with type " + z4.b() + " has null value but is not nullable.").toString());
        }
        this.f584a = z4;
        this.f586c = str;
        this.f585b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C0043g.class.equals(obj.getClass())) {
            return false;
        }
        C0043g c0043g = (C0043g) obj;
        if (this.f585b != c0043g.f585b || !C3.l.a(this.f584a, c0043g.f584a)) {
            return false;
        }
        Object obj2 = c0043g.f586c;
        Object obj3 = this.f586c;
        return obj3 != null ? obj3.equals(obj2) : obj2 == null;
    }

    public final int hashCode() {
        int hashCode = ((this.f584a.hashCode() * 961) + (this.f585b ? 1 : 0)) * 31;
        Object obj = this.f586c;
        return hashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C0043g.class.getSimpleName());
        sb.append(" Type: " + this.f584a);
        sb.append(" Nullable: false");
        if (this.f585b) {
            sb.append(" DefaultValue: " + this.f586c);
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "sb.toString()");
        return sb2;
    }
}
