package S0;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f7074a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public static String b(int i5) {
        return a(i5, 1) ? "Left" : a(i5, 2) ? "Right" : a(i5, 3) ? "Center" : a(i5, 4) ? "Justify" : a(i5, 5) ? "Start" : a(i5, 6) ? "End" : a(i5, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f7074a == ((i) obj).f7074a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7074a);
    }

    public final String toString() {
        return b(this.f7074a);
    }
}
