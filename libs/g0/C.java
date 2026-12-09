package g0;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public final int f9584a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C) {
            return this.f9584a == ((C) obj).f9584a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9584a);
    }

    public final String toString() {
        int i5 = this.f9584a;
        return a(i5, 0) ? "Argb8888" : a(i5, 1) ? "Alpha8" : a(i5, 2) ? "Rgb565" : a(i5, 3) ? "F16" : a(i5, 4) ? "Gpu" : "Unknown";
    }
}
