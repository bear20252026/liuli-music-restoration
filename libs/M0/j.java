package M0;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f5257a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public static String b(int i5) {
        return a(i5, 0) ? "None" : a(i5, 1) ? "All" : a(i5, 2) ? "Weight" : a(i5, 3) ? "Style" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f5257a == ((j) obj).f5257a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5257a);
    }

    public final String toString() {
        return b(this.f5257a);
    }
}
