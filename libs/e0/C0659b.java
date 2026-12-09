package e0;

/* renamed from: e0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0659b {

    /* renamed from: a, reason: collision with root package name */
    public final int f9198a;

    public static final boolean a(int i5, int i6) {
        return i5 == i6;
    }

    public static String b(int i5) {
        return a(i5, 1) ? "Next" : a(i5, 2) ? "Previous" : a(i5, 3) ? "Left" : a(i5, 4) ? "Right" : a(i5, 5) ? "Up" : a(i5, 6) ? "Down" : a(i5, 7) ? "Enter" : a(i5, 8) ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0659b) {
            return this.f9198a == ((C0659b) obj).f9198a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f9198a);
    }

    public final String toString() {
        return b(this.f9198a);
    }
}
