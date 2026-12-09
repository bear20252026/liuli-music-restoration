package p;

/* renamed from: p.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1235D implements InterfaceC1234C {

    /* renamed from: a, reason: collision with root package name */
    public final float f13191a;

    /* renamed from: b, reason: collision with root package name */
    public final C1249f0 f13192b;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, p.f0] */
    public C1235D(float f5, float f6, float f7) {
        this.f13191a = f7;
        ?? obj = new Object();
        obj.f13384a = 1.0f;
        double sqrt = Math.sqrt(50.0d);
        obj.f13385b = sqrt;
        obj.f13390g = 1.0f;
        if (f5 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        obj.f13390g = f5;
        obj.f13386c = false;
        if (((float) (sqrt * sqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        obj.f13385b = Math.sqrt(f6);
        obj.f13386c = false;
        this.f13192b = obj;
    }

    @Override // p.InterfaceC1234C
    public final float b(long j5, float f5, float f6, float f7) {
        C1249f0 c1249f0 = this.f13192b;
        c1249f0.f13384a = f6;
        return Float.intBitsToFloat((int) (c1249f0.a(f5, f7, j5 / 1000000) >> 32));
    }

    @Override // p.InterfaceC1234C
    public final float c(long j5, float f5, float f6, float f7) {
        C1249f0 c1249f0 = this.f13192b;
        c1249f0.f13384a = f6;
        return Float.intBitsToFloat((int) (c1249f0.a(f5, f7, j5 / 1000000) & 4294967295L));
    }

    @Override // p.InterfaceC1234C
    public final long d(float f5, float f6, float f7) {
        double d5;
        C1269u c1269u;
        C1269u c1269u2;
        C1269u c1269u3;
        boolean z4;
        boolean z5;
        double d6;
        double d7;
        long j5;
        double d8;
        double d9;
        double d10;
        long j6;
        C1249f0 c1249f0 = this.f13192b;
        double d11 = c1249f0.f13385b;
        float f8 = (float) (d11 * d11);
        float f9 = c1249f0.f13390g;
        float f10 = this.f13191a;
        float f11 = (f5 - f6) / f10;
        float f12 = f7 / f10;
        if (f9 == 0.0f) {
            j6 = 9223372036854L;
        } else {
            double d12 = f8;
            double d13 = f9;
            double d14 = f12;
            double d15 = f11;
            double d16 = 1.0f;
            double sqrt = d13 * 2.0d * Math.sqrt(d12);
            double d17 = (sqrt * sqrt) - (d12 * 4.0d);
            double d18 = -sqrt;
            if (d17 < 0.0d) {
                d5 = d16;
                c1269u = new C1269u(0.0d, Math.sqrt(Math.abs(d17)));
            } else {
                d5 = d16;
                c1269u = new C1269u(Math.sqrt(d17), 0.0d);
            }
            c1269u.f13520a = (c1269u.f13520a + d18) * 0.5d;
            c1269u.f13521b *= 0.5d;
            if (d17 < 0.0d) {
                c1269u2 = c1269u;
                c1269u3 = new C1269u(0.0d, Math.sqrt(Math.abs(d17)));
            } else {
                c1269u2 = c1269u;
                c1269u3 = new C1269u(Math.sqrt(d17), 0.0d);
            }
            double d19 = -1;
            double d20 = c1269u3.f13520a * d19;
            double d21 = c1269u3.f13521b * d19;
            c1269u3.f13520a = (d20 + d18) * 0.5d;
            c1269u3.f13521b = d21 * 0.5d;
            if (d15 == 0.0d && d14 == 0.0d) {
                j5 = 0;
            } else {
                if (d15 < 0.0d) {
                    d14 = -d14;
                }
                double abs = Math.abs(d15);
                int i5 = 0;
                if (d13 > 1.0d) {
                    double d22 = c1269u2.f13520a;
                    double d23 = c1269u3.f13520a;
                    double d24 = (d22 * abs) - d14;
                    double d25 = d22 - d23;
                    double d26 = d24 / d25;
                    double d27 = abs - d26;
                    d7 = Math.log(Math.abs(d5 / d27)) / d22;
                    double log = Math.log(Math.abs(d5 / d26)) / d23;
                    if (!((Double.isInfinite(d7) || Double.isNaN(d7)) ? false : true)) {
                        d7 = log;
                    } else if (!(!((Double.isInfinite(log) || Double.isNaN(log)) ? false : true))) {
                        d7 = Math.max(d7, log);
                    }
                    double d28 = d27 * d22;
                    double log2 = Math.log(d28 / ((-d26) * d23)) / (d23 - d22);
                    if (Double.isNaN(log2) || log2 <= 0.0d) {
                        d8 = -d5;
                    } else {
                        if (log2 > 0.0d) {
                            if ((-((Math.exp(log2 * d23) * d26) + (Math.exp(d22 * log2) * d27))) < d5) {
                                if (d26 <= 0.0d || d27 >= 0.0d) {
                                    d9 = d7;
                                    d10 = d5;
                                } else {
                                    d10 = d5;
                                    d9 = 0.0d;
                                }
                                d8 = -d10;
                                d7 = d9;
                            }
                        }
                        d8 = d5;
                        d7 = Math.log((-((d26 * d23) * d23)) / (d28 * d22)) / d25;
                    }
                    double d29 = d26 * d23;
                    if (Math.abs((Math.exp(d23 * d7) * d29) + (Math.exp(d22 * d7) * d28)) >= 1.0E-4d) {
                        double d30 = Double.MAX_VALUE;
                        for (double d31 = 0.001d; d30 > d31 && i5 < 100; d31 = 0.001d) {
                            i5++;
                            double d32 = d22 * d7;
                            double d33 = d23 * d7;
                            double exp = d7 - ((((Math.exp(d33) * d26) + (Math.exp(d32) * d27)) + d8) / ((Math.exp(d33) * d29) + (Math.exp(d32) * d28)));
                            d30 = Math.abs(d7 - exp);
                            d7 = exp;
                        }
                    }
                } else {
                    C1269u c1269u4 = c1269u2;
                    double d34 = d5;
                    if (d13 < 1.0d) {
                        double d35 = c1269u4.f13520a;
                        double d36 = (d14 - (d35 * abs)) / c1269u4.f13521b;
                        d7 = Math.log(d34 / Math.sqrt((d36 * d36) + (abs * abs))) / d35;
                    } else {
                        double d37 = c1269u4.f13520a;
                        double d38 = d37 * abs;
                        double d39 = d14 - d38;
                        double log3 = Math.log(Math.abs(d34 / abs)) / d37;
                        double log4 = Math.log(Math.abs(d34 / d39));
                        double d40 = log4;
                        for (int i6 = 0; i6 < 6; i6++) {
                            d40 = log4 - Math.log(Math.abs(d40 / d37));
                        }
                        double d41 = d40 / d37;
                        if (Double.isInfinite(log3) || Double.isNaN(log3)) {
                            z4 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z4 = true;
                        }
                        if (!z4) {
                            log3 = d41;
                        } else if (!(!((Double.isInfinite(d41) || Double.isNaN(d41)) ? false : z5))) {
                            log3 = Math.max(log3, d41);
                        }
                        double d42 = (-(d38 + d39)) / (d37 * d39);
                        double d43 = d37 * d42;
                        double d44 = log3;
                        double exp2 = (Math.exp(d43) * d39 * d42) + (Math.exp(d43) * abs);
                        if (Double.isNaN(d42) || d42 <= 0.0d) {
                            d34 = -d34;
                            d6 = d44;
                        } else if (d42 <= 0.0d || (-exp2) >= d34) {
                            d6 = (-(2.0d / d37)) - (abs / d39);
                        } else {
                            d6 = (d39 >= 0.0d || abs <= 0.0d) ? d44 : 0.0d;
                            d34 = -d34;
                        }
                        double d45 = Double.MAX_VALUE;
                        for (double d46 = 0.001d; d45 > d46 && i5 < 100; d46 = 0.001d) {
                            i5++;
                            double d47 = d37 * d6;
                            double exp3 = d6 - (((Math.exp(d47) * ((d39 * d6) + abs)) + d34) / (Math.exp(d47) * (((d47 + 1) * d39) + d38)));
                            d45 = Math.abs(d6 - exp3);
                            d6 = exp3;
                        }
                        d7 = d6;
                    }
                }
                j5 = (long) (d7 * 1000.0d);
            }
            j6 = j5;
        }
        return j6 * 1000000;
    }

    @Override // p.InterfaceC1234C
    public final float e(float f5, float f6, float f7) {
        return 0.0f;
    }
}
