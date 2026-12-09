package K3;

import B2.b0;
import K.C0258l1;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p3.AbstractC1304l;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public abstract class o extends v {
    public static final boolean A0(CharSequence charSequence, int i5, CharSequence charSequence2, int i6, int i7, boolean z4) {
        C3.l.f(charSequence, "<this>");
        C3.l.f(charSequence2, "other");
        if (i6 < 0 || i5 < 0 || i5 > charSequence.length() - i7 || i6 > charSequence2.length() - i7) {
            return false;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            if (!android.support.v4.media.session.b.k(charSequence.charAt(i5 + i8), charSequence2.charAt(i6 + i8), z4)) {
                return false;
            }
        }
        return true;
    }

    public static String B0(String str, String str2) {
        C3.l.f(str, "<this>");
        if (!v.g0(false, str, str2)) {
            return str;
        }
        String substring = str.substring(str2.length());
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static String C0(String str, String str2) {
        if (!n0(str, str2)) {
            return str;
        }
        String substring = str.substring(0, str.length() - str2.length());
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static final void D0(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("Limit must be non-negative, but was ", i5).toString());
        }
    }

    public static List E0(CharSequence charSequence, char[] cArr) {
        C3.l.f(charSequence, "<this>");
        boolean z4 = false;
        if (cArr.length != 1) {
            D0(0);
            c<H3.d> cVar = new c(charSequence, 0, 0, new C0258l1(1, cArr, z4));
            ArrayList arrayList = new ArrayList(AbstractC1308p.c0(new J3.p(0, cVar), 10));
            for (H3.d dVar : cVar) {
                C3.l.f(dVar, "range");
                arrayList.add(charSequence.subSequence(dVar.f3024n, dVar.f3025o + 1).toString());
            }
            return arrayList;
        }
        String valueOf = String.valueOf(cArr[0]);
        D0(0);
        int q02 = q0(charSequence, valueOf, 0, false);
        if (q02 == -1) {
            return e4.l.G(charSequence.toString());
        }
        ArrayList arrayList2 = new ArrayList(10);
        int i5 = 0;
        do {
            arrayList2.add(charSequence.subSequence(i5, q02).toString());
            i5 = valueOf.length() + q02;
            q02 = q0(charSequence, valueOf, i5, false);
        } while (q02 != -1);
        arrayList2.add(charSequence.subSequence(i5, charSequence.length()).toString());
        return arrayList2;
    }

    public static boolean F0(CharSequence charSequence, char c5) {
        return charSequence.length() > 0 && android.support.v4.media.session.b.k(charSequence.charAt(0), c5, false);
    }

    public static String G0(String str, char c5, String str2) {
        C3.l.f(str, "<this>");
        C3.l.f(str2, "missingDelimiterValue");
        int r02 = r0(str, c5, 0, false, 6);
        if (r02 == -1) {
            return str2;
        }
        String substring = str.substring(r02 + 1, str.length());
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static String H0(String str, String str2) {
        C3.l.f(str, "<this>");
        C3.l.f(str2, "delimiter");
        C3.l.f(str, "missingDelimiterValue");
        int s02 = s0(str, str2, 0, false, 6);
        if (s02 == -1) {
            return str;
        }
        String substring = str.substring(str2.length() + s02, str.length());
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static String I0(String str, char c5, String str2) {
        C3.l.f(str, "<this>");
        C3.l.f(str2, "missingDelimiterValue");
        int w02 = w0(str, c5, 0, 6);
        if (w02 == -1) {
            return str2;
        }
        String substring = str.substring(w02 + 1, str.length());
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static String J0(String str, char c5) {
        C3.l.f(str, "<this>");
        C3.l.f(str, "missingDelimiterValue");
        int r02 = r0(str, c5, 0, false, 6);
        if (r02 == -1) {
            return str;
        }
        String substring = str.substring(0, r02);
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static String K0(String str, String str2) {
        C3.l.f(str, "<this>");
        C3.l.f(str, "missingDelimiterValue");
        int s02 = s0(str, str2, 0, false, 6);
        if (s02 == -1) {
            return str;
        }
        String substring = str.substring(0, s02);
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static String L0(String str, char c5) {
        C3.l.f(str, "<this>");
        C3.l.f(str, "missingDelimiterValue");
        int w02 = w0(str, c5, 0, 6);
        if (w02 == -1) {
            return str;
        }
        String substring = str.substring(0, w02);
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static String M0(int i5, String str) {
        C3.l.f(str, "<this>");
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("Requested character count ", i5, " is less than zero.").toString());
        }
        int length = str.length();
        if (i5 > length) {
            i5 = length;
        }
        String substring = str.substring(0, i5);
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static CharSequence N0(CharSequence charSequence) {
        C3.l.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i5 = 0;
        boolean z4 = false;
        while (i5 <= length) {
            boolean z5 = android.support.v4.media.session.b.z(charSequence.charAt(!z4 ? i5 : length));
            if (z4) {
                if (!z5) {
                    break;
                }
                length--;
            } else if (z5) {
                i5++;
            } else {
                z4 = true;
            }
        }
        return charSequence.subSequence(i5, length + 1);
    }

    public static String O0(String str, char... cArr) {
        CharSequence charSequence;
        C3.l.f(str, "<this>");
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i5 = length - 1;
                char charAt = str.charAt(length);
                int length2 = cArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length2) {
                        i6 = -1;
                        break;
                    }
                    if (charAt == cArr[i6]) {
                        break;
                    }
                    i6++;
                }
                if (!(i6 >= 0)) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i5 < 0) {
                    break;
                }
                length = i5;
            }
        }
        charSequence = "";
        return charSequence.toString();
    }

    public static boolean k0(CharSequence charSequence, char c5) {
        C3.l.f(charSequence, "<this>");
        return r0(charSequence, c5, 0, false, 2) >= 0;
    }

    public static boolean l0(CharSequence charSequence, String str) {
        C3.l.f(charSequence, "<this>");
        C3.l.f(str, "other");
        return s0(charSequence, str, 0, false, 2) >= 0;
    }

    public static String m0(int i5, String str) {
        C3.l.f(str, "<this>");
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("Requested character count ", i5, " is less than zero.").toString());
        }
        int length = str.length();
        if (i5 > length) {
            i5 = length;
        }
        String substring = str.substring(i5);
        C3.l.e(substring, "substring(...)");
        return substring;
    }

    public static boolean n0(CharSequence charSequence, String str) {
        return charSequence instanceof String ? v.Y(false, (String) charSequence, str) : A0(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean o0(String str, char c5) {
        return str.length() > 0 && android.support.v4.media.session.b.k(str.charAt(p0(str)), c5, false);
    }

    public static int p0(CharSequence charSequence) {
        C3.l.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int q0(CharSequence charSequence, String str, int i5, boolean z4) {
        C3.l.f(charSequence, "<this>");
        C3.l.f(str, "string");
        if (!z4 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i5);
        }
        int length = charSequence.length();
        if (i5 < 0) {
            i5 = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        H3.b bVar = new H3.b(i5, length, 1);
        boolean z5 = charSequence instanceof String;
        int i6 = bVar.f3026p;
        int i7 = bVar.f3025o;
        int i8 = bVar.f3024n;
        if (z5 && (str instanceof String)) {
            if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
                while (!v.b0(str, 0, (String) charSequence, i8, str.length(), z4)) {
                    if (i8 != i7) {
                        i8 += i6;
                    }
                }
                return i8;
            }
            return -1;
        }
        if ((i6 > 0 && i8 <= i7) || (i6 < 0 && i7 <= i8)) {
            while (!A0(str, 0, charSequence, i8, str.length(), z4)) {
                if (i8 != i7) {
                    i8 += i6;
                }
            }
            return i8;
        }
        return -1;
    }

    public static int r0(CharSequence charSequence, char c5, int i5, boolean z4, int i6) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        C3.l.f(charSequence, "<this>");
        return (z4 || !(charSequence instanceof String)) ? t0(charSequence, new char[]{c5}, i5, z4) : ((String) charSequence).indexOf(c5, i5);
    }

    public static /* synthetic */ int s0(CharSequence charSequence, String str, int i5, boolean z4, int i6) {
        if ((i6 & 2) != 0) {
            i5 = 0;
        }
        if ((i6 & 4) != 0) {
            z4 = false;
        }
        return q0(charSequence, str, i5, z4);
    }

    public static final int t0(CharSequence charSequence, char[] cArr, int i5, boolean z4) {
        C3.l.f(charSequence, "<this>");
        if (!z4 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC1304l.T(cArr), i5);
        }
        if (i5 < 0) {
            i5 = 0;
        }
        int p02 = p0(charSequence);
        if (i5 > p02) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i5);
            for (char c5 : cArr) {
                if (android.support.v4.media.session.b.k(c5, charAt, z4)) {
                    return i5;
                }
            }
            if (i5 == p02) {
                return -1;
            }
            i5++;
        }
    }

    public static boolean u0(CharSequence charSequence) {
        C3.l.f(charSequence, "<this>");
        for (int i5 = 0; i5 < charSequence.length(); i5++) {
            if (!android.support.v4.media.session.b.z(charSequence.charAt(i5))) {
                return false;
            }
        }
        return true;
    }

    public static char v0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(p0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int w0(CharSequence charSequence, char c5, int i5, int i6) {
        if ((i6 & 2) != 0) {
            i5 = p0(charSequence);
        }
        C3.l.f(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c5, i5);
        }
        char[] cArr = {c5};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(AbstractC1304l.T(cArr), i5);
        }
        int p02 = p0(charSequence);
        if (i5 > p02) {
            i5 = p02;
        }
        while (-1 < i5) {
            if (android.support.v4.media.session.b.k(cArr[0], charSequence.charAt(i5), false)) {
                return i5;
            }
            i5--;
        }
        return -1;
    }

    public static int x0(String str, int i5, String str2) {
        int p02 = (i5 & 2) != 0 ? p0(str) : 0;
        C3.l.f(str, "<this>");
        C3.l.f(str2, "string");
        return str.lastIndexOf(str2, p02);
    }

    public static J3.r y0(CharSequence charSequence) {
        C3.l.f(charSequence, "<this>");
        D0(0);
        return new J3.r(new c(charSequence, 0, 0, new C0258l1(2, AbstractC1304l.C(new String[]{"\r\n", "\n", "\r"}), false)), new b0(10, charSequence), 1);
    }

    public static String z0(int i5, String str) {
        CharSequence charSequence;
        C3.l.f(str, "<this>");
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("Desired length ", i5, " is less than zero."));
        }
        if (i5 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i5);
            int length = i5 - str.length();
            int i6 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                }
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }
}
