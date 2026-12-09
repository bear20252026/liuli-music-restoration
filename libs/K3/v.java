package K3;

/* loaded from: classes.dex */
public abstract class v extends u {
    public static boolean Y(boolean z4, String str, String str2) {
        C3.l.f(str, "<this>");
        return !z4 ? str.endsWith(str2) : b0(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static boolean Z(boolean z4, String str, String str2) {
        return str == null ? str2 == null : !z4 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static final void a0(String str) {
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    public static boolean b0(String str, int i5, String str2, int i6, int i7, boolean z4) {
        C3.l.f(str, "<this>");
        C3.l.f(str2, "other");
        return !z4 ? str.regionMatches(i5, str2, i6, i7) : str.regionMatches(z4, i5, str2, i6, i7);
    }

    public static String c0(int i5, String str) {
        if (i5 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i5 + '.').toString());
        }
        if (i5 == 0) {
            return "";
        }
        int i6 = 1;
        if (i5 == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char charAt = str.charAt(0);
            char[] cArr = new char[i5];
            for (int i7 = 0; i7 < i5; i7++) {
                cArr[i7] = charAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i5);
        if (1 <= i5) {
            while (true) {
                sb.append((CharSequence) str);
                if (i6 == i5) {
                    break;
                }
                i6++;
            }
        }
        String sb2 = sb.toString();
        C3.l.c(sb2);
        return sb2;
    }

    public static String d0(String str, char c5, char c6) {
        C3.l.f(str, "<this>");
        String replace = str.replace(c5, c6);
        C3.l.e(replace, "replace(...)");
        return replace;
    }

    public static String e0(String str, String str2, String str3) {
        C3.l.f(str, "<this>");
        int q02 = o.q0(str, str2, 0, false);
        if (q02 < 0) {
            return str;
        }
        int length = str2.length();
        int i5 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i6 = 0;
        do {
            sb.append((CharSequence) str, i6, q02);
            sb.append(str3);
            i6 = q02 + length;
            if (q02 >= str.length()) {
                break;
            }
            q02 = o.q0(str, str2, q02 + i5, false);
        } while (q02 > 0);
        sb.append((CharSequence) str, i6, str.length());
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        return sb2;
    }

    public static boolean f0(String str, String str2, int i5, boolean z4) {
        C3.l.f(str, "<this>");
        return !z4 ? str.startsWith(str2, i5) : b0(str, i5, str2, 0, str2.length(), z4);
    }

    public static boolean g0(boolean z4, String str, String str2) {
        C3.l.f(str, "<this>");
        C3.l.f(str2, "prefix");
        return !z4 ? str.startsWith(str2) : b0(str, 0, str2, 0, str2.length(), z4);
    }

    public static Integer h0(int i5, String str) {
        boolean z4;
        int i6;
        int i7;
        C3.l.f(str, "<this>");
        android.support.v4.media.session.b.h(i5);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i8 = 0;
        char charAt = str.charAt(0);
        int i9 = -2147483647;
        if (C3.l.g(charAt, 48) < 0) {
            i6 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z4 = false;
            } else {
                if (charAt != '-') {
                    return null;
                }
                i9 = Integer.MIN_VALUE;
                z4 = true;
            }
        } else {
            z4 = false;
            i6 = 0;
        }
        int i10 = -59652323;
        while (i6 < length) {
            int digit = Character.digit((int) str.charAt(i6), i5);
            if (digit < 0) {
                return null;
            }
            if ((i8 < i10 && (i10 != -59652323 || i8 < (i10 = i9 / i5))) || (i7 = i8 * i5) < i9 + digit) {
                return null;
            }
            i8 = i7 - digit;
            i6++;
        }
        return z4 ? Integer.valueOf(i8) : Integer.valueOf(-i8);
    }

    public static Integer i0(String str) {
        C3.l.f(str, "<this>");
        return h0(10, str);
    }

    public static Long j0(String str) {
        boolean z4;
        C3.l.f(str, "<this>");
        android.support.v4.media.session.b.h(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i5 = 0;
        char charAt = str.charAt(0);
        long j5 = -9223372036854775807L;
        if (C3.l.g(charAt, 48) < 0) {
            z4 = true;
            if (length == 1) {
                return null;
            }
            if (charAt == '+') {
                z4 = false;
                i5 = 1;
            } else {
                if (charAt != '-') {
                    return null;
                }
                j5 = Long.MIN_VALUE;
                i5 = 1;
            }
        } else {
            z4 = false;
        }
        long j6 = -256204778801521550L;
        long j7 = 0;
        long j8 = -256204778801521550L;
        while (i5 < length) {
            int digit = Character.digit((int) str.charAt(i5), 10);
            if (digit < 0) {
                return null;
            }
            if (j7 < j8) {
                if (j8 != j6) {
                    return null;
                }
                j8 = j5 / 10;
                if (j7 < j8) {
                    return null;
                }
            }
            long j9 = j7 * 10;
            long j10 = digit;
            if (j9 < j5 + j10) {
                return null;
            }
            j7 = j9 - j10;
            i5++;
            j6 = -256204778801521550L;
        }
        return z4 ? Long.valueOf(j7) : Long.valueOf(-j7);
    }
}
