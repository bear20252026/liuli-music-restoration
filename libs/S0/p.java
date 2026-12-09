package S0;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final p f7087c = new p(2, false);

    /* renamed from: d, reason: collision with root package name */
    public static final p f7088d = new p(1, true);

    /* renamed from: a, reason: collision with root package name */
    public final int f7089a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7090b;

    public p(int i5, boolean z4) {
        this.f7089a = i5;
        this.f7090b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f7089a == pVar.f7089a && this.f7090b == pVar.f7090b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f7090b) + (Integer.hashCode(this.f7089a) * 31);
    }

    public final String toString() {
        return equals(f7087c) ? "TextMotion.Static" : equals(f7088d) ? "TextMotion.Animated" : "Invalid";
    }
}
