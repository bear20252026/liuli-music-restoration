package S0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public static final g f7068c = new g(f.f7066b, 17);

    /* renamed from: a, reason: collision with root package name */
    public final float f7069a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7070b;

    public g(float f5, int i5) {
        this.f7069a = f5;
        this.f7070b = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        float f5 = gVar.f7069a;
        float f6 = f.f7065a;
        return Float.compare(this.f7069a, f5) == 0 && this.f7070b == gVar.f7070b;
    }

    public final int hashCode() {
        float f5 = f.f7065a;
        return Integer.hashCode(this.f7070b) + (Float.hashCode(this.f7069a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f5 = this.f7069a;
        if (f5 == 0.0f) {
            float f6 = f.f7065a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f5 == f.f7065a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f5 == f.f7066b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f5 == f.f7067c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f5 + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        int i5 = this.f7070b;
        sb.append((Object) (i5 == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i5 == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i5 == 17 ? "LineHeightStyle.Trim.Both" : i5 == 0 ? "LineHeightStyle.Trim.None" : "Invalid"));
        sb.append(')');
        return sb.toString();
    }
}
