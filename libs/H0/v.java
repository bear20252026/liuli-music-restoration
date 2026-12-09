package H0;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: c, reason: collision with root package name */
    public static final v f2932c = new v(0, false);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2933a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2934b;

    public v() {
        this.f2933a = false;
        this.f2934b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f2933a == vVar.f2933a && this.f2934b == vVar.f2934b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2934b) + (Boolean.hashCode(this.f2933a) * 31);
    }

    public final String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f2933a + ", emojiSupportMatch=" + ((Object) C0208i.a(this.f2934b)) + ')';
    }

    public v(int i5, boolean z4) {
        this.f2933a = z4;
        this.f2934b = i5;
    }
}
