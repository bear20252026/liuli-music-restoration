package D1;

/* renamed from: D1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0123h {

    /* renamed from: a, reason: collision with root package name */
    public final long f1579a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1580b;

    /* renamed from: c, reason: collision with root package name */
    public final float f1581c;

    /* renamed from: d, reason: collision with root package name */
    public long f1582d = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public long f1583e = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    public long f1585g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    public long f1586h = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    public float f1589k = 0.97f;

    /* renamed from: j, reason: collision with root package name */
    public float f1588j = 1.03f;

    /* renamed from: l, reason: collision with root package name */
    public float f1590l = 1.0f;

    /* renamed from: m, reason: collision with root package name */
    public long f1591m = -9223372036854775807L;

    /* renamed from: f, reason: collision with root package name */
    public long f1584f = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    public long f1587i = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    public long f1592n = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public long f1593o = -9223372036854775807L;

    public C0123h(long j5, long j6, float f5) {
        this.f1579a = j5;
        this.f1580b = j6;
        this.f1581c = f5;
    }

    public final void a() {
        long j5;
        long j6 = this.f1582d;
        if (j6 != -9223372036854775807L) {
            j5 = this.f1583e;
            if (j5 == -9223372036854775807L) {
                long j7 = this.f1585g;
                if (j7 != -9223372036854775807L && j6 < j7) {
                    j6 = j7;
                }
                j5 = this.f1586h;
                if (j5 == -9223372036854775807L || j6 <= j5) {
                    j5 = j6;
                }
            }
        } else {
            j5 = -9223372036854775807L;
        }
        if (this.f1584f == j5) {
            return;
        }
        this.f1584f = j5;
        this.f1587i = j5;
        this.f1592n = -9223372036854775807L;
        this.f1593o = -9223372036854775807L;
        this.f1591m = -9223372036854775807L;
    }
}
