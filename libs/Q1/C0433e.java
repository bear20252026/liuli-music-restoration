package Q1;

/* renamed from: Q1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0433e {

    /* renamed from: a, reason: collision with root package name */
    public final long f6594a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6595b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6596c;

    /* renamed from: d, reason: collision with root package name */
    public long f6597d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f6598e;

    /* renamed from: f, reason: collision with root package name */
    public long f6599f;

    /* renamed from: g, reason: collision with root package name */
    public long f6600g;

    /* renamed from: h, reason: collision with root package name */
    public long f6601h;

    public C0433e(long j5, long j6, long j7, long j8, long j9, long j10) {
        this.f6594a = j5;
        this.f6595b = j6;
        this.f6598e = j7;
        this.f6599f = j8;
        this.f6600g = j9;
        this.f6596c = j10;
        this.f6601h = a(j6, 0L, j7, j8, j9, j10);
    }

    public static long a(long j5, long j6, long j7, long j8, long j9, long j10) {
        if (j8 + 1 >= j9 || j6 + 1 >= j7) {
            return j8;
        }
        long j11 = ((float) (j5 - j6)) * (((float) (j9 - j8)) / ((float) (j7 - j6)));
        return x1.y.j(((j11 + j8) - j10) - (j11 / 20), j8, j9 - 1);
    }
}
