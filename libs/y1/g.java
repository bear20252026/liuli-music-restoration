package y1;

import Q1.K;
import f1.AbstractC0703a;
import java.util.Arrays;
import u1.C1522i;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f17262a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f17263b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c, reason: collision with root package name */
    public static final Object f17264c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static int[] f17265d = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i5, int i6, boolean[] zArr) {
        int i7 = i6 - i5;
        x1.c.i(i7 >= 0);
        if (i7 == 0) {
            return i6;
        }
        if (zArr[0]) {
            a(zArr);
            return i5 - 3;
        }
        if (i7 > 1 && zArr[1] && bArr[i5] == 1) {
            a(zArr);
            return i5 - 2;
        }
        if (i7 > 2 && zArr[2] && bArr[i5] == 0 && bArr[i5 + 1] == 1) {
            a(zArr);
            return i5 - 1;
        }
        int i8 = i6 - 1;
        int i9 = i5 + 2;
        while (i9 < i8) {
            byte b5 = bArr[i9];
            if ((b5 & 254) == 0) {
                int i10 = i9 - 2;
                if (bArr[i10] == 0 && bArr[i9 - 1] == 0 && b5 == 1) {
                    a(zArr);
                    return i10;
                }
                i9 -= 2;
            }
            i9 += 3;
        }
        zArr[0] = i7 <= 2 ? !(i7 != 2 ? !(zArr[1] && bArr[i8] == 1) : !(zArr[2] && bArr[i6 + (-2)] == 0 && bArr[i8] == 1)) : bArr[i6 + (-3)] == 0 && bArr[i6 + (-2)] == 0 && bArr[i8] == 1;
        zArr[1] = i7 <= 1 ? zArr[2] && bArr[i8] == 0 : bArr[i6 + (-2)] == 0 && bArr[i8] == 0;
        zArr[2] = bArr[i8] == 0;
        return i6;
    }

    public static C1776d c(byte[] bArr, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        int i16;
        K k5 = new K(bArr, i5 + 2, i6);
        int i17 = 4;
        k5.t(4);
        int i18 = k5.i(3);
        k5.s();
        int i19 = k5.i(2);
        boolean h5 = k5.h();
        int i20 = k5.i(5);
        int i21 = 0;
        for (int i22 = 0; i22 < 32; i22++) {
            if (k5.h()) {
                i21 |= 1 << i22;
            }
        }
        int[] iArr2 = new int[6];
        for (int i23 = 0; i23 < 6; i23++) {
            iArr2[i23] = k5.i(8);
        }
        int i24 = k5.i(8);
        int i25 = 0;
        for (int i26 = 0; i26 < i18; i26++) {
            if (k5.h()) {
                i25 += 89;
            }
            if (k5.h()) {
                i25 += 8;
            }
        }
        k5.t(i25);
        if (i18 > 0) {
            k5.t((8 - i18) * 2);
        }
        k5.m();
        int m2 = k5.m();
        if (m2 == 3) {
            k5.s();
        }
        int m5 = k5.m();
        int m6 = k5.m();
        if (k5.h()) {
            int m7 = k5.m();
            int m8 = k5.m();
            int m9 = k5.m();
            int m10 = k5.m();
            m5 -= (m7 + m8) * ((m2 == 1 || m2 == 2) ? 2 : 1);
            m6 -= (m9 + m10) * (m2 == 1 ? 2 : 1);
        }
        int i27 = m6;
        int i28 = m5;
        int m11 = k5.m();
        int m12 = k5.m();
        int m13 = k5.m();
        int i29 = -1;
        int i30 = -1;
        for (int i31 = k5.h() ? 0 : i18; i31 <= i18; i31++) {
            k5.m();
            i30 = Math.max(k5.m(), i30);
            k5.m();
        }
        k5.m();
        k5.m();
        k5.m();
        k5.m();
        k5.m();
        k5.m();
        if (k5.h() && k5.h()) {
            int i32 = 0;
            while (i32 < i17) {
                int i33 = 0;
                while (i33 < 6) {
                    if (k5.h()) {
                        int min = Math.min(64, 1 << ((i32 << 1) + i17));
                        if (i32 > 1) {
                            k5.n();
                        }
                        for (int i34 = 0; i34 < min; i34++) {
                            k5.n();
                        }
                    } else {
                        k5.m();
                    }
                    i33 += i32 == 3 ? 3 : 1;
                    i17 = 4;
                }
                i32++;
                i17 = 4;
            }
        }
        k5.t(2);
        if (k5.h()) {
            k5.t(8);
            k5.m();
            k5.m();
            k5.s();
        }
        int m14 = k5.m();
        int[] iArr3 = new int[0];
        int[] iArr4 = new int[0];
        int i35 = 0;
        int i36 = -1;
        int i37 = -1;
        while (i35 < m14) {
            if (i35 == 0 || !k5.h()) {
                i11 = m14;
                i12 = i20;
                i13 = i21;
                iArr = iArr2;
                i14 = i24;
                i15 = i30;
                int m15 = k5.m();
                int m16 = k5.m();
                iArr3 = new int[m15];
                int i38 = 0;
                while (i38 < m15) {
                    iArr3[i38] = (i38 > 0 ? iArr3[i38 - 1] : 0) - (k5.m() + 1);
                    k5.s();
                    i38++;
                }
                iArr4 = new int[m16];
                int i39 = 0;
                while (i39 < m16) {
                    iArr4[i39] = k5.m() + 1 + (i39 > 0 ? iArr4[i39 - 1] : 0);
                    k5.s();
                    i39++;
                }
                i36 = m15;
                i16 = m16;
            } else {
                i11 = m14;
                int i40 = i36 + i37;
                int m17 = (1 - ((k5.h() ? 1 : 0) * 2)) * (k5.m() + 1);
                i15 = i30;
                int i41 = i40 + 1;
                i14 = i24;
                boolean[] zArr = new boolean[i41];
                iArr = iArr2;
                for (int i42 = 0; i42 <= i40; i42++) {
                    if (k5.h()) {
                        zArr[i42] = true;
                    } else {
                        zArr[i42] = k5.h();
                    }
                }
                int[] iArr5 = new int[i41];
                int[] iArr6 = new int[i41];
                int i43 = 0;
                for (int i44 = i37 - 1; i44 >= 0; i44--) {
                    int i45 = iArr4[i44] + m17;
                    if (i45 < 0 && zArr[i36 + i44]) {
                        iArr5[i43] = i45;
                        i43++;
                    }
                }
                if (m17 < 0 && zArr[i40]) {
                    iArr5[i43] = m17;
                    i43++;
                }
                i13 = i21;
                int i46 = i43;
                i12 = i20;
                for (int i47 = 0; i47 < i36; i47++) {
                    int i48 = iArr3[i47] + m17;
                    if (i48 < 0 && zArr[i47]) {
                        iArr5[i46] = i48;
                        i46++;
                    }
                }
                int[] copyOf = Arrays.copyOf(iArr5, i46);
                int i49 = 0;
                for (int i50 = i36 - 1; i50 >= 0; i50--) {
                    int i51 = iArr3[i50] + m17;
                    if (i51 > 0 && zArr[i50]) {
                        iArr6[i49] = i51;
                        i49++;
                    }
                }
                if (m17 > 0 && zArr[i40]) {
                    iArr6[i49] = m17;
                    i49++;
                }
                i16 = i49;
                for (int i52 = 0; i52 < i37; i52++) {
                    int i53 = iArr4[i52] + m17;
                    if (i53 > 0 && zArr[i36 + i52]) {
                        iArr6[i16] = i53;
                        i16++;
                    }
                }
                iArr4 = Arrays.copyOf(iArr6, i16);
                iArr3 = copyOf;
                i36 = i46;
            }
            i35++;
            i37 = i16;
            m14 = i11;
            i30 = i15;
            i24 = i14;
            iArr2 = iArr;
            i21 = i13;
            i20 = i12;
        }
        int i54 = i20;
        int i55 = i21;
        int[] iArr7 = iArr2;
        int i56 = i24;
        int i57 = i30;
        if (k5.h()) {
            int m18 = k5.m();
            for (int i58 = 0; i58 < m18; i58++) {
                k5.t(m13 + 5);
            }
        }
        k5.t(2);
        float f5 = 1.0f;
        if (k5.h()) {
            if (k5.h()) {
                int i59 = k5.i(8);
                if (i59 == 255) {
                    int i60 = k5.i(16);
                    int i61 = k5.i(16);
                    if (i60 != 0 && i61 != 0) {
                        f5 = i60 / i61;
                    }
                } else if (i59 < 17) {
                    f5 = f17263b[i59];
                } else {
                    AbstractC0703a.q("Unexpected aspect_ratio_idc value: ", i59, "NalUnitUtil");
                }
            }
            if (k5.h()) {
                k5.s();
            }
            if (k5.h()) {
                k5.t(3);
                i10 = k5.h() ? 1 : 2;
                if (k5.h()) {
                    int i62 = k5.i(8);
                    int i63 = k5.i(8);
                    k5.t(8);
                    i29 = C1522i.f(i62);
                    i8 = C1522i.g(i63);
                } else {
                    i8 = -1;
                }
            } else {
                i10 = -1;
                i8 = -1;
            }
            if (k5.h()) {
                k5.m();
                k5.m();
            }
            k5.s();
            if (k5.h()) {
                i27 *= 2;
            }
            i9 = i10;
            i7 = i27;
        } else {
            i7 = i27;
            i8 = -1;
            i9 = -1;
        }
        return new C1776d(i19, h5, i54, i55, m11, m12, iArr7, i56, i28, i7, f5, i57, i29, i9, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static y1.f d(byte[] r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.g.d(byte[], int, int):y1.f");
    }

    public static void e(K k5) {
        int m2 = k5.m() + 1;
        k5.t(8);
        for (int i5 = 0; i5 < m2; i5++) {
            k5.m();
            k5.m();
            k5.s();
        }
        k5.t(20);
    }

    public static int f(byte[] bArr, int i5) {
        int i6;
        synchronized (f17264c) {
            int i7 = 0;
            int i8 = 0;
            while (i7 < i5) {
                while (true) {
                    if (i7 >= i5 - 2) {
                        i7 = i5;
                        break;
                    }
                    try {
                        if (bArr[i7] == 0 && bArr[i7 + 1] == 0 && bArr[i7 + 2] == 3) {
                            break;
                        }
                        i7++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i7 < i5) {
                    int[] iArr = f17265d;
                    if (iArr.length <= i8) {
                        f17265d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f17265d[i8] = i7;
                    i7 += 3;
                    i8++;
                }
            }
            i6 = i5 - i8;
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                int i12 = f17265d[i11] - i10;
                System.arraycopy(bArr, i10, bArr, i9, i12);
                int i13 = i9 + i12;
                int i14 = i13 + 1;
                bArr[i13] = 0;
                i9 = i13 + 2;
                bArr[i14] = 0;
                i10 += i12 + 3;
            }
            System.arraycopy(bArr, i10, bArr, i9, i6 - i9);
        }
        return i6;
    }
}
