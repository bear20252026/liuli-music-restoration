package F0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f2118d = new e(0.0f, new H3.a(0.0f, 0.0f), 0);

    /* renamed from: a, reason: collision with root package name */
    public final float f2119a;

    /* renamed from: b, reason: collision with root package name */
    public final H3.a f2120b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2121c;

    public e(float f5, H3.a aVar, int i5) {
        this.f2119a = f5;
        this.f2120b = aVar;
        this.f2121c = i5;
        if (!(!Float.isNaN(f5))) {
            throw new IllegalArgumentException("current must not be NaN".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f2119a == eVar.f2119a && C3.l.a(this.f2120b, eVar.f2120b) && this.f2121c == eVar.f2121c;
    }

    public final int hashCode() {
        return ((this.f2120b.hashCode() + (Float.hashCode(this.f2119a) * 31)) * 31) + this.f2121c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.f2119a);
        sb.append(", range=");
        sb.append(this.f2120b);
        sb.append(", steps=");
        return B1.s.j(sb, this.f2121c, ')');
    }
}
