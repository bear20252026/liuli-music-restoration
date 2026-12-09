package v1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f15740a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15741b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15742c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15743d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15744e;

    /* renamed from: f, reason: collision with root package name */
    public final int f15745f;

    /* renamed from: g, reason: collision with root package name */
    public final int f15746g;

    /* renamed from: h, reason: collision with root package name */
    public final int f15747h;

    /* renamed from: i, reason: collision with root package name */
    public final short[] f15748i;

    /* renamed from: j, reason: collision with root package name */
    public short[] f15749j;

    /* renamed from: k, reason: collision with root package name */
    public int f15750k;

    /* renamed from: l, reason: collision with root package name */
    public short[] f15751l;

    /* renamed from: m, reason: collision with root package name */
    public int f15752m;

    /* renamed from: n, reason: collision with root package name */
    public short[] f15753n;

    /* renamed from: o, reason: collision with root package name */
    public int f15754o;

    /* renamed from: p, reason: collision with root package name */
    public int f15755p;

    /* renamed from: q, reason: collision with root package name */
    public int f15756q;

    /* renamed from: r, reason: collision with root package name */
    public int f15757r;

    /* renamed from: s, reason: collision with root package name */
    public int f15758s;

    /* renamed from: t, reason: collision with root package name */
    public int f15759t;

    /* renamed from: u, reason: collision with root package name */
    public int f15760u;

    /* renamed from: v, reason: collision with root package name */
    public int f15761v;

    public f(float f5, float f6, int i5, int i6, int i7) {
        this.f15740a = i5;
        this.f15741b = i6;
        this.f15742c = f5;
        this.f15743d = f6;
        this.f15744e = i5 / i7;
        this.f15745f = i5 / 400;
        int i8 = i5 / 65;
        this.f15746g = i8;
        int i9 = i8 * 2;
        this.f15747h = i9;
        this.f15748i = new short[i9];
        this.f15749j = new short[i9 * i6];
        this.f15751l = new short[i9 * i6];
        this.f15753n = new short[i9 * i6];
    }

    public static void e(int i5, int i6, short[] sArr, int i7, short[] sArr2, int i8, short[] sArr3, int i9) {
        for (int i10 = 0; i10 < i6; i10++) {
            int i11 = (i7 * i6) + i10;
            int i12 = (i9 * i6) + i10;
            int i13 = (i8 * i6) + i10;
            for (int i14 = 0; i14 < i5; i14++) {
                sArr[i11] = (short) (((sArr3[i12] * i14) + ((i5 - i14) * sArr2[i13])) / i5);
                i11 += i6;
                i13 += i6;
                i12 += i6;
            }
        }
    }

    public final void a(short[] sArr, int i5, int i6) {
        short[] c5 = c(this.f15751l, this.f15752m, i6);
        this.f15751l = c5;
        int i7 = this.f15741b;
        System.arraycopy(sArr, i5 * i7, c5, this.f15752m * i7, i7 * i6);
        this.f15752m += i6;
    }

    public final void b(short[] sArr, int i5, int i6) {
        int i7 = this.f15747h / i6;
        int i8 = this.f15741b;
        int i9 = i6 * i8;
        int i10 = i5 * i8;
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                i12 += sArr[(i11 * i9) + i10 + i13];
            }
            this.f15748i[i11] = (short) (i12 / i9);
        }
    }

    public final short[] c(short[] sArr, int i5, int i6) {
        int length = sArr.length;
        int i7 = this.f15741b;
        int i8 = length / i7;
        return i5 + i6 <= i8 ? sArr : Arrays.copyOf(sArr, (((i8 * 3) / 2) + i6) * i7);
    }

    public final int d(short[] sArr, int i5, int i6, int i7) {
        int i8 = i5 * this.f15741b;
        int i9 = 255;
        int i10 = 1;
        int i11 = 0;
        int i12 = 0;
        while (i6 <= i7) {
            int i13 = 0;
            for (int i14 = 0; i14 < i6; i14++) {
                i13 += Math.abs(sArr[i8 + i14] - sArr[(i8 + i6) + i14]);
            }
            if (i13 * i11 < i10 * i6) {
                i11 = i6;
                i10 = i13;
            }
            if (i13 * i9 > i12 * i6) {
                i9 = i6;
                i12 = i13;
            }
            i6++;
        }
        this.f15760u = i10 / i11;
        this.f15761v = i12 / i9;
        return i11;
    }

    public final void f() {
        int i5;
        int i6;
        float f5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = this.f15752m;
        float f6 = this.f15742c;
        float f7 = this.f15743d;
        float f8 = f6 / f7;
        float f9 = this.f15744e * f7;
        double d5 = f8;
        int i17 = this.f15740a;
        int i18 = this.f15741b;
        int i19 = 1;
        if (d5 > 1.00001d || d5 < 0.99999d) {
            int i20 = this.f15750k;
            int i21 = this.f15747h;
            if (i20 >= i21) {
                int i22 = 0;
                while (true) {
                    int i23 = this.f15757r;
                    if (i23 > 0) {
                        int min = Math.min(i21, i23);
                        a(this.f15749j, i22, min);
                        this.f15757r -= min;
                        i22 += min;
                        i6 = i16;
                        f5 = f9;
                        i5 = i17;
                    } else {
                        short[] sArr = this.f15749j;
                        int i24 = i17 > 4000 ? i17 / 4000 : i19;
                        int i25 = this.f15746g;
                        int i26 = this.f15745f;
                        if (i18 == i19 && i24 == i19) {
                            i7 = d(sArr, i22, i26, i25);
                            i6 = i16;
                            f5 = f9;
                            i5 = i17;
                        } else {
                            b(sArr, i22, i24);
                            i5 = i17;
                            i6 = i16;
                            short[] sArr2 = this.f15748i;
                            f5 = f9;
                            int d6 = d(sArr2, 0, i26 / i24, i25 / i24);
                            if (i24 != 1) {
                                int i27 = d6 * i24;
                                int i28 = i24 * 4;
                                int i29 = i27 - i28;
                                int i30 = i27 + i28;
                                if (i29 >= i26) {
                                    i26 = i29;
                                }
                                if (i30 <= i25) {
                                    i25 = i30;
                                }
                                if (i18 == 1) {
                                    i7 = d(sArr, i22, i26, i25);
                                } else {
                                    b(sArr, i22, 1);
                                    i7 = d(sArr2, 0, i26, i25);
                                }
                            } else {
                                i7 = d6;
                            }
                        }
                        int i31 = this.f15760u;
                        int i32 = this.f15761v;
                        if (i31 == 0 || (i8 = this.f15758s) == 0 || i32 > i31 * 3 || i31 * 2 <= this.f15759t * 3) {
                            i8 = i7;
                        }
                        this.f15759t = i31;
                        this.f15758s = i7;
                        if (d5 > 1.0d) {
                            short[] sArr3 = this.f15749j;
                            if (f8 >= 2.0f) {
                                i10 = (int) (i8 / (f8 - 1.0f));
                            } else {
                                this.f15757r = (int) (((2.0f - f8) * i8) / (f8 - 1.0f));
                                i10 = i8;
                            }
                            short[] c5 = c(this.f15751l, this.f15752m, i10);
                            this.f15751l = c5;
                            int i33 = i22;
                            e(i10, this.f15741b, c5, this.f15752m, sArr3, i33, sArr3, i22 + i8);
                            this.f15752m += i10;
                            i22 = i8 + i10 + i33;
                        } else {
                            int i34 = i22;
                            short[] sArr4 = this.f15749j;
                            if (f8 < 0.5f) {
                                i9 = (int) ((i8 * f8) / (1.0f - f8));
                            } else {
                                this.f15757r = (int) ((((2.0f * f8) - 1.0f) * i8) / (1.0f - f8));
                                i9 = i8;
                            }
                            int i35 = i8 + i9;
                            short[] c6 = c(this.f15751l, this.f15752m, i35);
                            this.f15751l = c6;
                            System.arraycopy(sArr4, i34 * i18, c6, this.f15752m * i18, i8 * i18);
                            e(i9, this.f15741b, this.f15751l, this.f15752m + i8, sArr4, i34 + i8, sArr4, i34);
                            this.f15752m += i35;
                            i22 = i34 + i9;
                        }
                    }
                    if (i22 + i21 > i20) {
                        break;
                    }
                    i17 = i5;
                    i16 = i6;
                    f9 = f5;
                    i19 = 1;
                }
                int i36 = this.f15750k - i22;
                short[] sArr5 = this.f15749j;
                System.arraycopy(sArr5, i22 * i18, sArr5, 0, i36 * i18);
                this.f15750k = i36;
                if (f5 != 1.0f || this.f15752m == (i11 = i6)) {
                }
                int i37 = i5;
                int i38 = (int) (i37 / f5);
                int i39 = i37;
                while (true) {
                    if (i38 <= 16384 && i39 <= 16384) {
                        break;
                    }
                    i38 /= 2;
                    i39 /= 2;
                }
                int i40 = this.f15752m - i11;
                short[] c7 = c(this.f15753n, this.f15754o, i40);
                this.f15753n = c7;
                System.arraycopy(this.f15751l, i11 * i18, c7, this.f15754o * i18, i40 * i18);
                this.f15752m = i11;
                this.f15754o += i40;
                int i41 = 0;
                while (true) {
                    i12 = this.f15754o;
                    i13 = i12 - 1;
                    if (i41 >= i13) {
                        break;
                    }
                    while (true) {
                        i14 = this.f15755p + 1;
                        int i42 = i14 * i38;
                        i15 = this.f15756q;
                        if (i42 <= i15 * i39) {
                            break;
                        }
                        this.f15751l = c(this.f15751l, this.f15752m, 1);
                        for (int i43 = 0; i43 < i18; i43++) {
                            short[] sArr6 = this.f15751l;
                            int i44 = (this.f15752m * i18) + i43;
                            short[] sArr7 = this.f15753n;
                            int i45 = (i41 * i18) + i43;
                            short s5 = sArr7[i45];
                            short s6 = sArr7[i45 + i18];
                            int i46 = this.f15756q * i39;
                            int i47 = this.f15755p;
                            int i48 = i47 * i38;
                            int i49 = (i47 + 1) * i38;
                            int i50 = i49 - i46;
                            int i51 = i49 - i48;
                            sArr6[i44] = (short) ((((i51 - i50) * s6) + (s5 * i50)) / i51);
                        }
                        this.f15756q++;
                        this.f15752m++;
                    }
                    this.f15755p = i14;
                    if (i14 == i39) {
                        this.f15755p = 0;
                        x1.c.i(i15 == i38);
                        this.f15756q = 0;
                    }
                    i41++;
                }
                if (i13 == 0) {
                    return;
                }
                short[] sArr8 = this.f15753n;
                System.arraycopy(sArr8, i13 * i18, sArr8, 0, (i12 - i13) * i18);
                this.f15754o -= i13;
                return;
            }
        } else {
            a(this.f15749j, 0, this.f15750k);
            this.f15750k = 0;
        }
        i6 = i16;
        f5 = f9;
        i5 = i17;
        if (f5 != 1.0f) {
        }
    }
}
