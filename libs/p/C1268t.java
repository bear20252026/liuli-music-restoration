package p;

import java.util.Arrays;

/* renamed from: p.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1268t {

    /* renamed from: s, reason: collision with root package name */
    public static float[] f13486s;

    /* renamed from: a, reason: collision with root package name */
    public final float f13487a;

    /* renamed from: b, reason: collision with root package name */
    public final float f13488b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13489c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13490d;

    /* renamed from: e, reason: collision with root package name */
    public final float f13491e;

    /* renamed from: f, reason: collision with root package name */
    public final float f13492f;

    /* renamed from: g, reason: collision with root package name */
    public final float f13493g;

    /* renamed from: h, reason: collision with root package name */
    public float f13494h;

    /* renamed from: i, reason: collision with root package name */
    public float f13495i;

    /* renamed from: j, reason: collision with root package name */
    public final float[] f13496j;

    /* renamed from: k, reason: collision with root package name */
    public final float f13497k;

    /* renamed from: l, reason: collision with root package name */
    public final float f13498l;

    /* renamed from: m, reason: collision with root package name */
    public final float f13499m;

    /* renamed from: n, reason: collision with root package name */
    public final float f13500n;

    /* renamed from: o, reason: collision with root package name */
    public final float f13501o;

    /* renamed from: p, reason: collision with root package name */
    public final float f13502p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f13503q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f13504r;

    public C1268t(int i5, float f5, float f6, float f7, float f8, float f9, float f10) {
        boolean z4;
        float f11;
        float f12;
        float f13 = f7;
        this.f13487a = f5;
        this.f13488b = f6;
        this.f13489c = f13;
        this.f13490d = f8;
        this.f13491e = f9;
        this.f13492f = f10;
        float f14 = f9 - f13;
        float f15 = f10 - f8;
        int i6 = 1;
        boolean z5 = i5 == 1 || (i5 == 4 ? f15 > 0.0f : !(i5 != 5 || f15 >= 0.0f));
        this.f13503q = z5;
        float f16 = f6 - f5;
        float f17 = 1 / f16;
        this.f13497k = f17;
        boolean z6 = 3 == i5;
        if (z6 || Math.abs(f14) < 0.001f || Math.abs(f15) < 0.001f) {
            float hypot = (float) Math.hypot(f15, f14);
            this.f13493g = hypot;
            this.f13502p = hypot * f17;
            this.f13500n = f14 / f16;
            this.f13501o = f15 / f16;
            this.f13496j = new float[101];
            this.f13498l = Float.NaN;
            this.f13499m = Float.NaN;
            z4 = true;
        } else {
            this.f13496j = new float[101];
            this.f13498l = (z5 ? -1 : 1) * f14;
            this.f13499m = f15 * (z5 ? 1 : -1);
            this.f13500n = z5 ? f9 : f13;
            this.f13501o = z5 ? f8 : f10;
            float f18 = f8 - f10;
            int length = d.F.l().length;
            float f19 = 0.0f;
            float f20 = 0.0f;
            float f21 = 0.0f;
            int i7 = 0;
            while (i7 < length) {
                double radians = (float) Math.toRadians((i7 * 90.0d) / (d.F.l().length - i6));
                float sin = ((float) Math.sin(radians)) * f14;
                float cos = ((float) Math.cos(radians)) * f18;
                if (i7 > 0) {
                    f11 = f18;
                    f12 = cos;
                    f19 += (float) Math.hypot(sin - f20, cos - f21);
                    d.F.l()[i7] = f19;
                } else {
                    f11 = f18;
                    f12 = cos;
                }
                i7++;
                f18 = f11;
                f21 = f12;
                f20 = sin;
                i6 = 1;
            }
            this.f13493g = f19;
            int length2 = d.F.l().length;
            for (int i8 = 0; i8 < length2; i8++) {
                float[] l5 = d.F.l();
                l5[i8] = l5[i8] / f19;
            }
            float[] fArr = this.f13496j;
            int length3 = fArr.length;
            for (int i9 = 0; i9 < length3; i9++) {
                float length4 = i9 / (fArr.length - 1);
                float[] l6 = d.F.l();
                int binarySearch = Arrays.binarySearch(l6, 0, l6.length, length4);
                if (binarySearch >= 0) {
                    fArr[i9] = binarySearch / (d.F.l().length - 1);
                } else if (binarySearch == -1) {
                    fArr[i9] = 0.0f;
                } else {
                    int i10 = -binarySearch;
                    int i11 = i10 - 2;
                    fArr[i9] = (((length4 - d.F.l()[i11]) / (d.F.l()[i10 - 1] - d.F.l()[i11])) + i11) / (d.F.l().length - 1);
                }
            }
            this.f13502p = this.f13493g * this.f13497k;
            z4 = z6;
        }
        this.f13504r = z4;
    }

    public final float a() {
        float f5 = this.f13498l * this.f13495i;
        float hypot = this.f13502p / ((float) Math.hypot(f5, (-this.f13499m) * this.f13494h));
        if (this.f13503q) {
            f5 = -f5;
        }
        return f5 * hypot;
    }

    public final float b() {
        float f5 = this.f13498l * this.f13495i;
        float f6 = (-this.f13499m) * this.f13494h;
        float hypot = this.f13502p / ((float) Math.hypot(f5, f6));
        return this.f13503q ? (-f6) * hypot : f6 * hypot;
    }

    public final void c(float f5) {
        float f6 = (this.f13503q ? this.f13488b - f5 : f5 - this.f13487a) * this.f13497k;
        float f7 = 0.0f;
        if (f6 > 0.0f) {
            f7 = 1.0f;
            if (f6 < 1.0f) {
                float[] fArr = this.f13496j;
                float length = f6 * (fArr.length - 1);
                int i5 = (int) length;
                float f8 = fArr[i5];
                f7 = ((fArr[i5 + 1] - f8) * (length - i5)) + f8;
            }
        }
        double d5 = f7 * 1.5707964f;
        this.f13494h = (float) Math.sin(d5);
        this.f13495i = (float) Math.cos(d5);
    }
}
