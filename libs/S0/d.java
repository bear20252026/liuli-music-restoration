package S0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f7062a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public static String b(int i5) {
        return a(i5, 1) ? "Hyphens.None" : a(i5, 2) ? "Hyphens.Auto" : a(i5, Integer.MIN_VALUE) ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f7062a == ((d) obj).f7062a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7062a);
    }

    public final String toString() {
        return b(this.f7062a);
    }
}
