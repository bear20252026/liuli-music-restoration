package Q1;

/* renamed from: Q1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0438j implements C {

    /* renamed from: a, reason: collision with root package name */
    public final long f6612a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6613b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6614c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6615d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6616e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6617f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6618g;

    public C0438j(long j5, long j6, int i5, int i6, boolean z4) {
        this.f6612a = j5;
        this.f6613b = j6;
        this.f6614c = i6 == -1 ? 1 : i6;
        this.f6616e = i5;
        this.f6618g = z4;
        if (j5 == -1) {
            this.f6615d = -1L;
            this.f6617f = -9223372036854775807L;
        } else {
            long j7 = j5 - j6;
            this.f6615d = j7;
            this.f6617f = (Math.max(0L, j7) * 8000000) / i5;
        }
    }

    @Override // Q1.C
    public final boolean g() {
        return this.f6615d != -1 || this.f6618g;
    }

    @Override // Q1.C
    public final B j(long j5) {
        long j6 = this.f6615d;
        long j7 = this.f6613b;
        if (j6 == -1 && !this.f6618g) {
            D d5 = new D(0L, j7);
            return new B(d5, d5);
        }
        int i5 = this.f6616e;
        long j8 = this.f6614c;
        long j9 = (((i5 * j5) / 8000000) / j8) * j8;
        if (j6 != -1) {
            j9 = Math.min(j9, j6 - j8);
        }
        long max = Math.max(j9, 0L) + j7;
        long max2 = (Math.max(0L, max - j7) * 8000000) / i5;
        D d6 = new D(max2, max);
        if (j6 != -1 && max2 < j5) {
            long j10 = max + j8;
            if (j10 < this.f6612a) {
                return new B(d6, new D((Math.max(0L, j10 - j7) * 8000000) / i5, j10));
            }
        }
        return new B(d6, d6);
    }

    @Override // Q1.C
    public final long l() {
        return this.f6617f;
    }
}
