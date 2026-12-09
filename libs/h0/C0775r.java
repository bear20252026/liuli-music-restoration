package h0;

/* renamed from: h0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0775r {

    /* renamed from: a, reason: collision with root package name */
    public final double f9862a;

    /* renamed from: b, reason: collision with root package name */
    public final double f9863b;

    /* renamed from: c, reason: collision with root package name */
    public final double f9864c;

    /* renamed from: d, reason: collision with root package name */
    public final double f9865d;

    /* renamed from: e, reason: collision with root package name */
    public final double f9866e;

    /* renamed from: f, reason: collision with root package name */
    public final double f9867f;

    /* renamed from: g, reason: collision with root package name */
    public final double f9868g;

    public /* synthetic */ C0775r(double d5, double d6, double d7, double d8, double d9) {
        this(d5, d6, d7, d8, d9, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0775r)) {
            return false;
        }
        C0775r c0775r = (C0775r) obj;
        return Double.compare(this.f9862a, c0775r.f9862a) == 0 && Double.compare(this.f9863b, c0775r.f9863b) == 0 && Double.compare(this.f9864c, c0775r.f9864c) == 0 && Double.compare(this.f9865d, c0775r.f9865d) == 0 && Double.compare(this.f9866e, c0775r.f9866e) == 0 && Double.compare(this.f9867f, c0775r.f9867f) == 0 && Double.compare(this.f9868g, c0775r.f9868g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f9868g) + ((Double.hashCode(this.f9867f) + ((Double.hashCode(this.f9866e) + ((Double.hashCode(this.f9865d) + ((Double.hashCode(this.f9864c) + ((Double.hashCode(this.f9863b) + (Double.hashCode(this.f9862a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f9862a + ", a=" + this.f9863b + ", b=" + this.f9864c + ", c=" + this.f9865d + ", d=" + this.f9866e + ", e=" + this.f9867f + ", f=" + this.f9868g + ')';
    }

    public C0775r(double d5, double d6, double d7, double d8, double d9, double d10, double d11) {
        this.f9862a = d5;
        this.f9863b = d6;
        this.f9864c = d7;
        this.f9865d = d8;
        this.f9866e = d9;
        this.f9867f = d10;
        this.f9868g = d11;
        if (Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d9) || Double.isNaN(d10) || Double.isNaN(d11) || Double.isNaN(d5)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d9 < 0.0d || d9 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d9);
        }
        if (d9 == 0.0d && (d6 == 0.0d || d5 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d9 >= 1.0d && d8 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d6 == 0.0d || d5 == 0.0d) && d8 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d8 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d6 < 0.0d || d5 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
