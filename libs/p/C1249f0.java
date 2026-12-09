package p;

/* renamed from: p.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1249f0 {

    /* renamed from: a, reason: collision with root package name */
    public float f13384a;

    /* renamed from: b, reason: collision with root package name */
    public double f13385b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13386c;

    /* renamed from: d, reason: collision with root package name */
    public double f13387d;

    /* renamed from: e, reason: collision with root package name */
    public double f13388e;

    /* renamed from: f, reason: collision with root package name */
    public double f13389f;

    /* renamed from: g, reason: collision with root package name */
    public float f13390g;

    public final long a(float f5, float f6, long j5) {
        double cos;
        double d5;
        if (!this.f13386c) {
            if (this.f13384a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f7 = this.f13390g;
            double d6 = f7;
            double d7 = d6 * d6;
            if (f7 > 1.0f) {
                double d8 = this.f13385b;
                double d9 = d7 - 1;
                this.f13387d = (Math.sqrt(d9) * d8) + ((-f7) * d8);
                double d10 = -this.f13390g;
                double d11 = this.f13385b;
                this.f13388e = (d10 * d11) - (Math.sqrt(d9) * d11);
            } else if (f7 >= 0.0f && f7 < 1.0f) {
                this.f13389f = Math.sqrt(1 - d7) * this.f13385b;
            }
            this.f13386c = true;
        }
        float f8 = f5 - this.f13384a;
        double d12 = j5 / 1000.0d;
        float f9 = this.f13390g;
        if (f9 > 1.0f) {
            double d13 = f8;
            double d14 = this.f13388e;
            double d15 = f6;
            double d16 = this.f13387d;
            double d17 = d13 - (((d14 * d13) - d15) / (d14 - d16));
            double d18 = ((d13 * d14) - d15) / (d14 - d16);
            d5 = (Math.exp(this.f13387d * d12) * d18) + (Math.exp(d14 * d12) * d17);
            double d19 = this.f13388e;
            double exp = Math.exp(d19 * d12) * d17 * d19;
            double d20 = this.f13387d;
            cos = (Math.exp(d20 * d12) * d18 * d20) + exp;
        } else if (f9 == 1.0f) {
            double d21 = this.f13385b;
            double d22 = f8;
            double d23 = (d21 * d22) + f6;
            double d24 = (d23 * d12) + d22;
            d5 = Math.exp((-d21) * d12) * d24;
            double exp2 = Math.exp((-this.f13385b) * d12) * d24;
            double d25 = this.f13385b;
            cos = (Math.exp((-d25) * d12) * d23) + (exp2 * (-d25));
        } else {
            double d26 = 1 / this.f13389f;
            double d27 = this.f13385b;
            double d28 = f8;
            double d29 = ((f9 * d27 * d28) + f6) * d26;
            double exp3 = Math.exp((-f9) * d27 * d12) * ((Math.sin(this.f13389f * d12) * d29) + (Math.cos(this.f13389f * d12) * d28));
            double d30 = this.f13385b;
            double d31 = (-d30) * exp3 * this.f13390g;
            double exp4 = Math.exp((-r7) * d30 * d12);
            double d32 = this.f13389f;
            double sin = Math.sin(d32 * d12) * (-d32) * d28;
            double d33 = this.f13389f;
            cos = (((Math.cos(d33 * d12) * d29 * d33) + sin) * exp4) + d31;
            d5 = exp3;
        }
        return (Float.floatToRawIntBits((float) cos) & 4294967295L) | (Float.floatToRawIntBits((float) (d5 + this.f13384a)) << 32);
    }
}
