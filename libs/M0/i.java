package M0;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f5256a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f5256a == ((i) obj).f5256a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5256a);
    }

    public final String toString() {
        int i5 = this.f5256a;
        return a(i5, 0) ? "Normal" : a(i5, 1) ? "Italic" : "Invalid";
    }
}
