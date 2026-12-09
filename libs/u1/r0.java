package u1;

/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: e, reason: collision with root package name */
    public static final r0 f15493e = new r0(0, 0, 0, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    public static final String f15494f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f15495g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f15496h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f15497i;

    /* renamed from: a, reason: collision with root package name */
    public final int f15498a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15499b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15500c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15501d;

    static {
        int i5 = x1.y.f16720a;
        f15494f = Integer.toString(0, 36);
        f15495g = Integer.toString(1, 36);
        f15496h = Integer.toString(2, 36);
        f15497i = Integer.toString(3, 36);
    }

    public r0(int i5, int i6, int i7, float f5) {
        this.f15498a = i5;
        this.f15499b = i6;
        this.f15500c = i7;
        this.f15501d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f15498a == r0Var.f15498a && this.f15499b == r0Var.f15499b && this.f15500c == r0Var.f15500c && this.f15501d == r0Var.f15501d;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f15501d) + ((((((217 + this.f15498a) * 31) + this.f15499b) * 31) + this.f15500c) * 31);
    }
}
