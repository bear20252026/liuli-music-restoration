package F0;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f2122a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2122a == ((f) obj).f2122a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2122a);
    }

    public final String toString() {
        int i5 = this.f2122a;
        return a(i5, 0) ? "Button" : a(i5, 1) ? "Checkbox" : a(i5, 2) ? "Switch" : a(i5, 3) ? "RadioButton" : a(i5, 4) ? "Tab" : a(i5, 5) ? "Image" : a(i5, 6) ? "DropdownList" : "Unknown";
    }
}
