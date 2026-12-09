package K3;

import f1.AbstractC0703a;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f4679a;

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f4680b;

    static {
        int[] iArr = new int[256];
        int i5 = 0;
        for (int i6 = 0; i6 < 256; i6++) {
            iArr[i6] = "0123456789abcdef".charAt(i6 & 15) | ("0123456789abcdef".charAt(i6 >> 4) << '\b');
        }
        f4679a = iArr;
        int[] iArr2 = new int[256];
        for (int i7 = 0; i7 < 256; i7++) {
            iArr2[i7] = "0123456789ABCDEF".charAt(i7 & 15) | ("0123456789ABCDEF".charAt(i7 >> 4) << '\b');
        }
        int[] iArr3 = new int[256];
        for (int i8 = 0; i8 < 256; i8++) {
            iArr3[i8] = -1;
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i9)] = i10;
            i9++;
            i10++;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i11)] = i12;
            i11++;
            i12++;
        }
        long[] jArr = new long[256];
        for (int i13 = 0; i13 < 256; i13++) {
            jArr[i13] = -1;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        int i16 = 0;
        while (i5 < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i5)] = i16;
            i5++;
            i16++;
        }
        f4680b = jArr;
    }

    public static final void a(int i5, int i6, String str) {
        int i7 = i6 - i5;
        if (i7 < 1) {
            String substring = str.substring(i5, i6);
            C3.l.e(substring, "substring(...)");
            throw new NumberFormatException("Expected at least 1 hexadecimal digits at index " + i5 + ", but was \"" + substring + "\" of length " + i7);
        }
        if (i7 > 16) {
            int i8 = (i7 + i5) - 16;
            while (i5 < i8) {
                if (str.charAt(i5) != '0') {
                    StringBuilder j5 = AbstractC0703a.j("Expected the hexadecimal digit '0' at index ", i5, ", but was '");
                    j5.append(str.charAt(i5));
                    j5.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(j5.toString());
                }
                i5++;
            }
        }
    }

    public static long b(int i5, int i6, String str) {
        g gVar = g.f4684d;
        C3.l.f(gVar, "format");
        e3.g.t(i5, i6, str.length());
        if (gVar.f4687c.f4683a) {
            a(i5, i6, str);
            return c(i5, i6, str);
        }
        if (i6 - i5 > 0) {
            a(i5, i6, str);
            return c(i5, i6, str);
        }
        String substring = str.substring(i5, i6);
        C3.l.e(substring, "substring(...)");
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"\" and suffix \"\", but was ".concat(substring));
    }

    public static final long c(int i5, int i6, String str) {
        long j5 = 0;
        while (i5 < i6) {
            long j6 = j5 << 4;
            char charAt = str.charAt(i5);
            if ((charAt >>> '\b') == 0) {
                long j7 = f4680b[charAt];
                if (j7 >= 0) {
                    j5 = j6 | j7;
                    i5++;
                }
            }
            StringBuilder j8 = AbstractC0703a.j("Expected a hexadecimal digit at index ", i5, ", but was ");
            j8.append(str.charAt(i5));
            throw new NumberFormatException(j8.toString());
        }
        return j5;
    }
}
