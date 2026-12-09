package p;

import f1.AbstractC0703a;

/* renamed from: p.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1270v implements InterfaceC1274z {

    /* renamed from: n, reason: collision with root package name */
    public final float f13526n;

    /* renamed from: o, reason: collision with root package name */
    public final float f13527o;

    /* renamed from: p, reason: collision with root package name */
    public final float f13528p;

    /* renamed from: q, reason: collision with root package name */
    public final float f13529q;

    /* renamed from: r, reason: collision with root package name */
    public final float f13530r;

    public C1270v(float f5, float f6, float f7) {
        int M4;
        this.f13526n = f5;
        this.f13527o = f6;
        this.f13528p = f7;
        if (Float.isNaN(f5) || Float.isNaN(f6) || Float.isNaN(f7) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f5 + ", " + f6 + ", " + f7 + ", 1.0.");
        }
        float[] fArr = new float[5];
        float f8 = (f6 - 0.0f) * 3.0f;
        float f9 = (1.0f - f6) * 3.0f;
        double d5 = f8;
        double d6 = f9;
        double d7 = 0.0f;
        double d8 = d6 * 2.0d;
        double d9 = (d5 - d8) + d7;
        if (d9 == 0.0d) {
            M4 = d6 == d7 ? 0 : g0.L.M((float) ((d8 - d7) / (d8 - (d7 * 2.0d))), fArr, 0);
        } else {
            double d10 = -Math.sqrt((d6 * d6) - (d7 * d5));
            double d11 = (-d5) + d6;
            int M5 = g0.L.M((float) ((-(d10 + d11)) / d9), fArr, 0);
            M4 = g0.L.M((float) ((d10 - d11) / d9), fArr, M5) + M5;
            if (M4 > 1) {
                float f10 = fArr[0];
                float f11 = fArr[1];
                if (f10 > f11) {
                    fArr[0] = f11;
                    fArr[1] = f10;
                } else if (f10 == f11) {
                    M4--;
                }
            }
        }
        float f12 = (f9 - f8) * 2.0f;
        int M6 = g0.L.M((-f12) / (((0.0f - f9) * 2.0f) - f12), fArr, M4) + M4;
        float min = Math.min(0.0f, 1.0f);
        float max = Math.max(0.0f, 1.0f);
        for (int i5 = 0; i5 < M6; i5++) {
            float f13 = fArr[i5];
            float f14 = (((((((((f6 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * f13) + (((1.0f - (f6 * 2.0f)) + 0.0f) * 3.0f)) * f13) + f8) * f13) + 0.0f;
            min = Math.min(min, f14);
            max = Math.max(max, f14);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(max) & 4294967295L);
        this.f13529q = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
        this.f13530r = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1270v) {
            C1270v c1270v = (C1270v) obj;
            if (this.f13526n == c1270v.f13526n && this.f13527o == c1270v.f13527o && this.f13528p == c1270v.f13528p) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x01e7, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01f3, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0220, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0073, code lost:
    
        r2 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0080, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0082, code lost:
    
        r2 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c9, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d4, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x019f, code lost:
    
        if (r2 >= (-8.34465E-7f)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ab, code lost:
    
        if (r2 <= 1.0000008f) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    @Override // p.InterfaceC1274z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float f(float r26) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p.C1270v.f(float):float");
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + AbstractC0703a.a(this.f13528p, AbstractC0703a.a(this.f13527o, Float.hashCode(this.f13526n) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.f13526n + ", b=" + this.f13527o + ", c=" + this.f13528p + ", d=1.0)";
    }
}
