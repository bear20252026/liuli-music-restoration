package S0;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f7079a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public static String b(int i5) {
        return a(i5, 1) ? "Ltr" : a(i5, 2) ? "Rtl" : a(i5, 3) ? "Content" : a(i5, 4) ? "ContentOrLtr" : a(i5, 5) ? "ContentOrRtl" : a(i5, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f7079a == ((k) obj).f7079a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7079a);
    }

    public final String toString() {
        return b(this.f7079a);
    }
}
