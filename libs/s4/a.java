package s4;

import C3.l;
import r4.C;
import r4.C1392h;
import r4.x;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f14700a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(K3.a.f4666a);
        l.e(bytes, "getBytes(...)");
        f14700a = bytes;
    }

    public static final String a(C1392h c1392h, long j5) {
        l.f(c1392h, "<this>");
        if (j5 > 0) {
            long j6 = j5 - 1;
            if (c1392h.g(j6) == 13) {
                String A4 = c1392h.A(j6, K3.a.f4666a);
                c1392h.l(2L);
                return A4;
            }
        }
        String A5 = c1392h.A(j5, K3.a.f4666a);
        c1392h.l(1L);
        return A5;
    }

    public static final int b(C1392h c1392h, x xVar, boolean z4) {
        int i5;
        int i6;
        C c5;
        byte[] bArr;
        int i7;
        l.f(c1392h, "<this>");
        l.f(xVar, "options");
        C c6 = c1392h.f14153n;
        int i8 = -2;
        if (c6 == null) {
            return z4 ? -2 : -1;
        }
        int i9 = c6.f14116b;
        int i10 = c6.f14117c;
        byte[] bArr2 = c6.f14115a;
        C c7 = c6;
        int i11 = -1;
        int i12 = 0;
        loop0: while (true) {
            int i13 = i12 + 1;
            int[] iArr = xVar.f14189o;
            int i14 = iArr[i12];
            int i15 = i12 + 2;
            int i16 = iArr[i13];
            if (i16 != -1) {
                i11 = i16;
            }
            if (c7 == null) {
                break;
            }
            if (i14 >= 0) {
                int i17 = i9 + 1;
                int i18 = bArr2[i9] & 255;
                int i19 = i15 + i14;
                while (i15 != i19) {
                    if (i18 == iArr[i15]) {
                        i5 = iArr[i15 + i14];
                        if (i17 == i10) {
                            c7 = c7.f14120f;
                            l.c(c7);
                            i6 = c7.f14116b;
                            i10 = c7.f14117c;
                            bArr2 = c7.f14115a;
                            if (c7 == c6) {
                                c7 = null;
                            }
                        } else {
                            i6 = i17;
                        }
                    } else {
                        i15++;
                    }
                }
                return i11;
            }
            int i20 = (i14 * (-1)) + i15;
            while (true) {
                int i21 = i9 + 1;
                int i22 = i15 + 1;
                if ((bArr2[i9] & 255) != iArr[i15]) {
                    return i11;
                }
                boolean z5 = i22 == i20;
                if (i21 == i10) {
                    l.c(c7);
                    C c8 = c7.f14120f;
                    l.c(c8);
                    i7 = c8.f14116b;
                    int i23 = c8.f14117c;
                    bArr = c8.f14115a;
                    if (c8 != c6) {
                        c5 = c8;
                        i10 = i23;
                    } else {
                        if (!z5) {
                            break loop0;
                        }
                        i10 = i23;
                        c5 = null;
                    }
                } else {
                    c5 = c7;
                    bArr = bArr2;
                    i7 = i21;
                }
                if (z5) {
                    i5 = iArr[i22];
                    i6 = i7;
                    bArr2 = bArr;
                    c7 = c5;
                    break;
                }
                i9 = i7;
                bArr2 = bArr;
                c7 = c5;
                i15 = i22;
            }
            if (i5 >= 0) {
                return i5;
            }
            i12 = -i5;
            i9 = i6;
            i8 = -2;
        }
        return z4 ? i8 : i11;
    }
}
