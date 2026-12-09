package S0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final int f7063b = 66305;

    /* renamed from: a, reason: collision with root package name */
    public final int f7064a;

    public static String a(int i5) {
        StringBuilder sb = new StringBuilder("LineBreak(strategy=");
        int i6 = i5 & 255;
        String str = "Invalid";
        sb.append((Object) (android.support.v4.media.session.b.l(i6, 1) ? "Strategy.Simple" : android.support.v4.media.session.b.l(i6, 2) ? "Strategy.HighQuality" : android.support.v4.media.session.b.l(i6, 3) ? "Strategy.Balanced" : android.support.v4.media.session.b.l(i6, 0) ? "Strategy.Unspecified" : "Invalid"));
        sb.append(", strictness=");
        int i7 = (i5 >> 8) & 255;
        sb.append((Object) (m4.d.z(i7, 1) ? "Strictness.None" : m4.d.z(i7, 2) ? "Strictness.Loose" : m4.d.z(i7, 3) ? "Strictness.Normal" : m4.d.z(i7, 4) ? "Strictness.Strict" : m4.d.z(i7, 0) ? "Strictness.Unspecified" : "Invalid"));
        sb.append(", wordBreak=");
        int i8 = (i5 >> 16) & 255;
        if (i8 == 1) {
            str = "WordBreak.None";
        } else if (i8 == 2) {
            str = "WordBreak.Phrase";
        } else if (i8 == 0) {
            str = "WordBreak.Unspecified";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f7064a == ((e) obj).f7064a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7064a);
    }

    public final String toString() {
        return a(this.f7064a);
    }
}
