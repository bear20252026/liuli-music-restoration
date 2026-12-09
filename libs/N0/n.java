package N0;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f5887a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public static String b(int i5) {
        return a(i5, -1) ? "Unspecified" : a(i5, 0) ? "None" : a(i5, 1) ? "Characters" : a(i5, 2) ? "Words" : a(i5, 3) ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f5887a == ((n) obj).f5887a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5887a);
    }

    public final String toString() {
        return b(this.f5887a);
    }
}
