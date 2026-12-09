package u1;

/* renamed from: u1.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1535w {

    /* renamed from: h, reason: collision with root package name */
    public static final C1535w f15517h = new C1535w(new C1534v());

    /* renamed from: i, reason: collision with root package name */
    public static final String f15518i = Integer.toString(0, 36);

    /* renamed from: j, reason: collision with root package name */
    public static final String f15519j = Integer.toString(1, 36);

    /* renamed from: k, reason: collision with root package name */
    public static final String f15520k = Integer.toString(2, 36);

    /* renamed from: l, reason: collision with root package name */
    public static final String f15521l = Integer.toString(3, 36);

    /* renamed from: m, reason: collision with root package name */
    public static final String f15522m = Integer.toString(4, 36);

    /* renamed from: n, reason: collision with root package name */
    public static final String f15523n = Integer.toString(5, 36);

    /* renamed from: o, reason: collision with root package name */
    public static final String f15524o = Integer.toString(6, 36);

    /* renamed from: a, reason: collision with root package name */
    public final long f15525a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15526b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15527c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15528d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15529e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15530f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15531g;

    public C1535w(C1534v c1534v) {
        this.f15525a = x1.y.Q(c1534v.f15512a);
        this.f15527c = x1.y.Q(c1534v.f15513b);
        this.f15526b = c1534v.f15512a;
        this.f15528d = c1534v.f15513b;
        this.f15529e = c1534v.f15514c;
        this.f15530f = c1534v.f15515d;
        this.f15531g = c1534v.f15516e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1535w)) {
            return false;
        }
        C1535w c1535w = (C1535w) obj;
        return this.f15526b == c1535w.f15526b && this.f15528d == c1535w.f15528d && this.f15529e == c1535w.f15529e && this.f15530f == c1535w.f15530f && this.f15531g == c1535w.f15531g;
    }

    public final int hashCode() {
        long j5 = this.f15526b;
        int i5 = ((int) (j5 ^ (j5 >>> 32))) * 31;
        long j6 = this.f15528d;
        return ((((((i5 + ((int) ((j6 >>> 32) ^ j6))) * 31) + (this.f15529e ? 1 : 0)) * 31) + (this.f15530f ? 1 : 0)) * 31) + (this.f15531g ? 1 : 0);
    }
}
