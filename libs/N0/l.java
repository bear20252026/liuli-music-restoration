package N0;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f5879a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public static String b(int i5) {
        return a(i5, -1) ? "Unspecified" : a(i5, 0) ? "None" : a(i5, 1) ? "Default" : a(i5, 2) ? "Go" : a(i5, 3) ? "Search" : a(i5, 4) ? "Send" : a(i5, 5) ? "Previous" : a(i5, 6) ? "Next" : a(i5, 7) ? "Done" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f5879a == ((l) obj).f5879a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5879a);
    }

    public final String toString() {
        return b(this.f5879a);
    }
}
