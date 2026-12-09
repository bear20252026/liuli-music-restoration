package p;

/* renamed from: p.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1236E implements InterfaceC1234C {

    /* renamed from: a, reason: collision with root package name */
    public final int f13193a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13194b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1274z f13195c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13196d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13197e;

    public C1236E(int i5, int i6, InterfaceC1274z interfaceC1274z) {
        this.f13193a = i5;
        this.f13194b = i6;
        this.f13195c = interfaceC1274z;
        this.f13196d = i5 * 1000000;
        this.f13197e = i6 * 1000000;
    }

    @Override // p.InterfaceC1234C
    public final float b(long j5, float f5, float f6, float f7) {
        float r5 = this.f13193a == 0 ? 1.0f : ((float) m4.d.r(j5 - this.f13197e, 0L, this.f13196d)) / ((float) this.f13196d);
        if (r5 < 0.0f) {
            r5 = 0.0f;
        }
        float f8 = this.f13195c.f(r5 <= 1.0f ? r5 : 1.0f);
        B0 b02 = C0.f13182a;
        return (f6 * f8) + ((1 - f8) * f5);
    }

    @Override // p.InterfaceC1234C
    public final float c(long j5, float f5, float f6, float f7) {
        long r5 = m4.d.r(j5 - this.f13197e, 0L, this.f13196d);
        if (r5 < 0) {
            return 0.0f;
        }
        if (r5 == 0) {
            return f7;
        }
        return (b(r5, f5, f6, f7) - b(r5 - 1000000, f5, f6, f7)) * 1000.0f;
    }

    @Override // p.InterfaceC1234C
    public final long d(float f5, float f6, float f7) {
        return (this.f13194b + this.f13193a) * 1000000;
    }
}
