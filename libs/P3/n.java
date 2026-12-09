package P3;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static final m f6500b = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f6501a;

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return C3.l.a(this.f6501a, ((n) obj).f6501a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f6501a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f6501a;
        if (obj instanceof l) {
            return ((l) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
