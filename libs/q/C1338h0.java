package q;

/* renamed from: q.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1338h0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f13798a;

    public static String a(int i5) {
        if (i5 == 0) {
            return "Immediately";
        }
        if (i5 == 1) {
            return "WhileFocused";
        }
        throw new IllegalStateException(("invalid value: " + i5).toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1338h0) {
            return this.f13798a == ((C1338h0) obj).f13798a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13798a);
    }

    public final String toString() {
        return a(this.f13798a);
    }
}
