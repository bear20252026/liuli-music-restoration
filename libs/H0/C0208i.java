package H0;

/* renamed from: H0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0208i {

    /* renamed from: a, reason: collision with root package name */
    public final int f2886a;

    public static String a(int i5) {
        if (i5 == 0) {
            return "EmojiSupportMatch.Default";
        }
        if (i5 == 1) {
            return "EmojiSupportMatch.None";
        }
        if (i5 == 2) {
            return "EmojiSupportMatch.All";
        }
        return "Invalid(value=" + i5 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0208i) {
            return this.f2886a == ((C0208i) obj).f2886a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2886a);
    }

    public final String toString() {
        return a(this.f2886a);
    }
}
