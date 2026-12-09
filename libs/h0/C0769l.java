package h0;

import g0.L;

/* renamed from: h0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0769l extends AbstractC0760c {

    /* renamed from: d, reason: collision with root package name */
    public static final float[] f9835d;

    /* renamed from: e, reason: collision with root package name */
    public static final float[] f9836e;

    /* renamed from: f, reason: collision with root package name */
    public static final float[] f9837f;

    /* renamed from: g, reason: collision with root package name */
    public static final float[] f9838g;

    static {
        float[] h5 = AbstractC0767j.h(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, AbstractC0767j.c(C0758a.f9790b.f9791a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f9835d = h5;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f9836e = fArr;
        f9837f = AbstractC0767j.g(h5);
        f9838g = AbstractC0767j.g(fArr);
    }

    @Override // h0.AbstractC0760c
    public final float a(int i5) {
        return i5 == 0 ? 1.0f : 0.5f;
    }

    @Override // h0.AbstractC0760c
    public final float b(int i5) {
        return i5 == 0 ? 0.0f : -0.5f;
    }

    @Override // h0.AbstractC0760c
    public final long d(float f5, float f6, float f7) {
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        if (f6 < -0.5f) {
            f6 = -0.5f;
        }
        if (f6 > 0.5f) {
            f6 = 0.5f;
        }
        if (f7 < -0.5f) {
            f7 = -0.5f;
        }
        float f8 = f7 <= 0.5f ? f7 : 0.5f;
        float[] fArr = f9838g;
        float f9 = (fArr[6] * f8) + (fArr[3] * f6) + (fArr[0] * f5);
        float f10 = (fArr[7] * f8) + (fArr[4] * f6) + (fArr[1] * f5);
        float f11 = (fArr[8] * f8) + (fArr[5] * f6) + (fArr[2] * f5);
        float f12 = f10 * f10 * f10;
        float f13 = f11 * f11 * f11;
        float[] fArr2 = f9837f;
        float f14 = (fArr2[6] * f13) + (fArr2[3] * f12) + (fArr2[0] * f9 * f9 * f9);
        return (Float.floatToRawIntBits((fArr2[7] * f13) + (fArr2[4] * f12) + (fArr2[1] * r11)) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32);
    }

    @Override // h0.AbstractC0760c
    public final float e(float f5, float f6, float f7) {
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > 1.0f) {
            f5 = 1.0f;
        }
        if (f6 < -0.5f) {
            f6 = -0.5f;
        }
        if (f6 > 0.5f) {
            f6 = 0.5f;
        }
        if (f7 < -0.5f) {
            f7 = -0.5f;
        }
        float f8 = f7 <= 0.5f ? f7 : 0.5f;
        float[] fArr = f9838g;
        float f9 = (fArr[6] * f8) + (fArr[3] * f6) + (fArr[0] * f5);
        float f10 = (fArr[7] * f8) + (fArr[4] * f6) + (fArr[1] * f5);
        float f11 = (fArr[8] * f8) + (fArr[5] * f6) + (fArr[2] * f5);
        float f12 = f9 * f9 * f9;
        float f13 = f10 * f10 * f10;
        float f14 = f11 * f11 * f11;
        float[] fArr2 = f9837f;
        return (fArr2[8] * f14) + (fArr2[5] * f13) + (fArr2[2] * f12);
    }

    @Override // h0.AbstractC0760c
    public final long f(float f5, float f6, float f7, float f8, AbstractC0760c abstractC0760c) {
        float[] fArr = f9835d;
        float f9 = (fArr[6] * f7) + (fArr[3] * f6) + (fArr[0] * f5);
        float f10 = (fArr[7] * f7) + (fArr[4] * f6) + (fArr[1] * f5);
        float f11 = (fArr[8] * f7) + (fArr[5] * f6) + (fArr[2] * f5);
        float O4 = E3.a.O(f9);
        float O5 = E3.a.O(f10);
        float O6 = E3.a.O(f11);
        float[] fArr2 = f9836e;
        return L.b((fArr2[6] * O6) + (fArr2[3] * O5) + (fArr2[0] * O4), (fArr2[7] * O6) + (fArr2[4] * O5) + (fArr2[1] * O4), (fArr2[8] * O6) + (fArr2[5] * O5) + (fArr2[2] * O4), f8, abstractC0760c);
    }
}
