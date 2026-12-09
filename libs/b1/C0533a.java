package b1;

import android.graphics.Color;
import c1.AbstractC0561a;

/* renamed from: b1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0533a {

    /* renamed from: a, reason: collision with root package name */
    public final float f8632a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8633b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8634c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8635d;

    /* renamed from: e, reason: collision with root package name */
    public final float f8636e;

    /* renamed from: f, reason: collision with root package name */
    public final float f8637f;

    public C0533a(float f5, float f6, float f7, float f8, float f9, float f10) {
        this.f8632a = f5;
        this.f8633b = f6;
        this.f8634c = f7;
        this.f8635d = f8;
        this.f8636e = f9;
        this.f8637f = f10;
    }

    public static C0533a a(int i5) {
        C0540h c0540h = C0540h.f8646k;
        float d5 = AbstractC0534b.d(Color.red(i5));
        float d6 = AbstractC0534b.d(Color.green(i5));
        float d7 = AbstractC0534b.d(Color.blue(i5));
        float[][] fArr = AbstractC0534b.f8641d;
        float[] fArr2 = fArr[0];
        float f5 = (fArr2[2] * d7) + (fArr2[1] * d6) + (fArr2[0] * d5);
        float[] fArr3 = fArr[1];
        float f6 = (fArr3[2] * d7) + (fArr3[1] * d6) + (fArr3[0] * d5);
        float[] fArr4 = fArr[2];
        float f7 = (d7 * fArr4[2]) + (d6 * fArr4[1]) + (d5 * fArr4[0]);
        float[][] fArr5 = AbstractC0534b.f8638a;
        float[] fArr6 = fArr5[0];
        float f8 = (fArr6[2] * f7) + (fArr6[1] * f6) + (fArr6[0] * f5);
        float[] fArr7 = fArr5[1];
        float f9 = (fArr7[2] * f7) + (fArr7[1] * f6) + (fArr7[0] * f5);
        float[] fArr8 = fArr5[2];
        float f10 = (f7 * fArr8[2]) + (f6 * fArr8[1]) + (f5 * fArr8[0]);
        float[] fArr9 = c0540h.f8653g;
        float f11 = fArr9[0] * f8;
        float f12 = fArr9[1] * f9;
        float f13 = fArr9[2] * f10;
        float abs = Math.abs(f11);
        float f14 = c0540h.f8654h;
        float pow = (float) Math.pow((abs * f14) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f12) * f14) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f13) * f14) / 100.0d, 0.42d);
        float signum = ((Math.signum(f11) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f12) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f13) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d8 = signum3;
        float f15 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d8)) / 11.0f;
        float f16 = ((float) ((signum + signum2) - (d8 * 2.0d))) / 9.0f;
        float f17 = signum2 * 20.0f;
        float f18 = ((21.0f * signum3) + ((signum * 20.0f) + f17)) / 20.0f;
        float f19 = (((signum * 40.0f) + f17) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f16, f15)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f20 = atan2;
        float f21 = (3.1415927f * f20) / 180.0f;
        float f22 = f19 * c0540h.f8648b;
        float f23 = c0540h.f8647a;
        float f24 = c0540h.f8650d;
        float pow4 = ((float) Math.pow(f22 / f23, c0540h.f8656j * f24)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f25 = f23 + 4.0f;
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c0540h.f8652f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) f20) < 20.14d ? 360.0f + f20 : f20) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c0540h.f8651e) * c0540h.f8649c) * ((float) Math.sqrt((f16 * f16) + (f15 * f15)))) / (f18 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        float f26 = c0540h.f8655i * pow5;
        Math.sqrt((r3 * f24) / f25);
        float f27 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((f26 * 0.0228f) + 1.0f)) * 43.85965f;
        double d9 = f21;
        return new C0533a(f20, pow5, pow4, f27, log * ((float) Math.cos(d9)), log * ((float) Math.sin(d9)));
    }

    public static C0533a b(float f5, float f6, float f7) {
        C0540h c0540h = C0540h.f8646k;
        float f8 = c0540h.f8650d;
        Math.sqrt(f5 / 100.0d);
        float f9 = c0540h.f8647a + 4.0f;
        float f10 = c0540h.f8655i * f6;
        Math.sqrt(((f6 / ((float) Math.sqrt(r1))) * c0540h.f8650d) / f9);
        float f11 = (1.7f * f5) / ((0.007f * f5) + 1.0f);
        float log = ((float) Math.log((f10 * 0.0228d) + 1.0d)) * 43.85965f;
        double d5 = (3.1415927f * f7) / 180.0f;
        return new C0533a(f7, f6, f5, f11, log * ((float) Math.cos(d5)), log * ((float) Math.sin(d5)));
    }

    public final int c(C0540h c0540h) {
        float f5;
        float f6 = this.f8633b;
        double d5 = f6;
        float f7 = this.f8634c;
        if (d5 != 0.0d) {
            double d6 = f7;
            if (d6 != 0.0d) {
                f5 = f6 / ((float) Math.sqrt(d6 / 100.0d));
                float pow = (float) Math.pow(f5 / Math.pow(1.64d - Math.pow(0.29d, c0540h.f8652f), 0.73d), 1.1111111111111112d);
                double d7 = (this.f8632a * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d7) + 3.8d)) * 0.25f;
                float pow2 = c0540h.f8647a * ((float) Math.pow(f7 / 100.0d, (1.0d / c0540h.f8650d) / c0540h.f8656j));
                float f8 = cos * 3846.1538f * c0540h.f8651e * c0540h.f8649c;
                float f9 = pow2 / c0540h.f8648b;
                float sin = (float) Math.sin(d7);
                float cos2 = (float) Math.cos(d7);
                float f10 = (((0.305f + f9) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (f8 * 23.0f)));
                float f11 = cos2 * f10;
                float f12 = f10 * sin;
                float f13 = f9 * 460.0f;
                float f14 = ((288.0f * f12) + ((451.0f * f11) + f13)) / 1403.0f;
                float f15 = ((f13 - (891.0f * f11)) - (261.0f * f12)) / 1403.0f;
                float f16 = ((f13 - (f11 * 220.0f)) - (f12 * 6300.0f)) / 1403.0f;
                float max = (float) Math.max(0.0d, (Math.abs(f14) * 27.13d) / (400.0d - Math.abs(f14)));
                float signum = Math.signum(f14);
                float f17 = 100.0f / c0540h.f8654h;
                float pow3 = signum * f17 * ((float) Math.pow(max, 2.380952380952381d));
                float signum2 = Math.signum(f15) * f17 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f15) * 27.13d) / (400.0d - Math.abs(f15))), 2.380952380952381d));
                float signum3 = Math.signum(f16) * f17 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f16) * 27.13d) / (400.0d - Math.abs(f16))), 2.380952380952381d));
                float[] fArr = c0540h.f8653g;
                float f18 = pow3 / fArr[0];
                float f19 = signum2 / fArr[1];
                float f20 = signum3 / fArr[2];
                float[][] fArr2 = AbstractC0534b.f8639b;
                float[] fArr3 = fArr2[0];
                float f21 = (fArr3[2] * f20) + (fArr3[1] * f19) + (fArr3[0] * f18);
                float[] fArr4 = fArr2[1];
                float f22 = (fArr4[2] * f20) + (fArr4[1] * f19) + (fArr4[0] * f18);
                float[] fArr5 = fArr2[2];
                return AbstractC0561a.a(f21, f22, (f20 * fArr5[2]) + (f19 * fArr5[1]) + (f18 * fArr5[0]));
            }
        }
        f5 = 0.0f;
        float pow4 = (float) Math.pow(f5 / Math.pow(1.64d - Math.pow(0.29d, c0540h.f8652f), 0.73d), 1.1111111111111112d);
        double d72 = (this.f8632a * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d72) + 3.8d)) * 0.25f;
        float pow22 = c0540h.f8647a * ((float) Math.pow(f7 / 100.0d, (1.0d / c0540h.f8650d) / c0540h.f8656j));
        float f82 = cos3 * 3846.1538f * c0540h.f8651e * c0540h.f8649c;
        float f92 = pow22 / c0540h.f8648b;
        float sin2 = (float) Math.sin(d72);
        float cos22 = (float) Math.cos(d72);
        float f102 = (((0.305f + f92) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (((11.0f * pow4) * cos22) + (f82 * 23.0f)));
        float f112 = cos22 * f102;
        float f122 = f102 * sin2;
        float f132 = f92 * 460.0f;
        float f142 = ((288.0f * f122) + ((451.0f * f112) + f132)) / 1403.0f;
        float f152 = ((f132 - (891.0f * f112)) - (261.0f * f122)) / 1403.0f;
        float f162 = ((f132 - (f112 * 220.0f)) - (f122 * 6300.0f)) / 1403.0f;
        float max2 = (float) Math.max(0.0d, (Math.abs(f142) * 27.13d) / (400.0d - Math.abs(f142)));
        float signum4 = Math.signum(f142);
        float f172 = 100.0f / c0540h.f8654h;
        float pow32 = signum4 * f172 * ((float) Math.pow(max2, 2.380952380952381d));
        float signum22 = Math.signum(f152) * f172 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f152) * 27.13d) / (400.0d - Math.abs(f152))), 2.380952380952381d));
        float signum32 = Math.signum(f162) * f172 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f162) * 27.13d) / (400.0d - Math.abs(f162))), 2.380952380952381d));
        float[] fArr6 = c0540h.f8653g;
        float f182 = pow32 / fArr6[0];
        float f192 = signum22 / fArr6[1];
        float f202 = signum32 / fArr6[2];
        float[][] fArr22 = AbstractC0534b.f8639b;
        float[] fArr32 = fArr22[0];
        float f212 = (fArr32[2] * f202) + (fArr32[1] * f192) + (fArr32[0] * f182);
        float[] fArr42 = fArr22[1];
        float f222 = (fArr42[2] * f202) + (fArr42[1] * f192) + (fArr42[0] * f182);
        float[] fArr52 = fArr22[2];
        return AbstractC0561a.a(f212, f222, (f202 * fArr52[2]) + (f192 * fArr52[1]) + (f182 * fArr52[0]));
    }
}
