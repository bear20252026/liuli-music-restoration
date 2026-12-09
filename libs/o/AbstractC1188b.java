package o;

/* renamed from: o.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1188b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f12888a;

    static {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float[] fArr = new float[101];
        f12888a = fArr;
        float[] fArr2 = new float[101];
        float f13 = 0.0f;
        float f14 = 0.0f;
        for (int i5 = 0; i5 < 100; i5++) {
            float f15 = i5 / 100;
            float f16 = 1.0f;
            while (true) {
                f5 = ((f16 - f13) / 2.0f) + f13;
                f6 = 1.0f - f5;
                f7 = f5 * 3.0f * f6;
                f8 = f5 * f5 * f5;
                float f17 = (((f5 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
                if (Math.abs(f17 - f15) < 1.0E-5d) {
                    break;
                } else if (f17 > f15) {
                    f16 = f5;
                } else {
                    f13 = f5;
                }
            }
            float f18 = 0.5f;
            fArr[i5] = (((f6 * 0.5f) + f5) * f7) + f8;
            float f19 = 1.0f;
            while (true) {
                f9 = ((f19 - f14) / 2.0f) + f14;
                f10 = 1.0f - f9;
                f11 = f9 * 3.0f * f10;
                f12 = f9 * f9 * f9;
                float f20 = (((f10 * f18) + f9) * f11) + f12;
                if (Math.abs(f20 - f15) >= 1.0E-5d) {
                    if (f20 > f15) {
                        f19 = f9;
                    } else {
                        f14 = f9;
                    }
                    f18 = 0.5f;
                }
            }
            fArr2[i5] = (((f9 * 0.35000002f) + (f10 * 0.175f)) * f11) + f12;
        }
        fArr2[100] = 1.0f;
        fArr[100] = 1.0f;
    }

    public static C1187a a(float f5) {
        float f6 = 0.0f;
        float f7 = 1.0f;
        float p4 = m4.d.p(f5, 0.0f, 1.0f);
        float f8 = 100;
        int i5 = (int) (f8 * p4);
        if (i5 < 100) {
            float f9 = i5 / f8;
            int i6 = i5 + 1;
            float f10 = i6 / f8;
            float[] fArr = f12888a;
            float f11 = fArr[i5];
            float f12 = (fArr[i6] - f11) / (f10 - f9);
            float f13 = ((p4 - f9) * f12) + f11;
            f6 = f12;
            f7 = f13;
        }
        return new C1187a(f7, f6);
    }
}
