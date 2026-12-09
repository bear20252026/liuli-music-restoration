package e4;

import f1.AbstractC0703a;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import p3.AbstractC1304l;

/* renamed from: e4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0690b {

    /* renamed from: a, reason: collision with root package name */
    public static final C0690b f9355a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final C0690b f9356b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final C0690b f9357c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final C0690b f9358d = new Object();

    public static final j a(C0690b c0690b, String str) {
        j jVar = new j(str);
        j.f9379d.put(str, jVar);
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [r4.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [r4.h] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static String b(String str, int i5, int i6, String str2, boolean z4, boolean z5, boolean z6, boolean z7, Charset charset, int i7) {
        int i8 = (i7 & 1) != 0 ? 0 : i5;
        int length = (i7 & 2) != 0 ? str.length() : i6;
        boolean z8 = (i7 & 8) != 0 ? false : z4;
        boolean z9 = (i7 & 16) != 0 ? false : z5;
        boolean z10 = (i7 & 32) != 0 ? false : z6;
        boolean z11 = (i7 & 64) != 0 ? false : z7;
        int i9 = 128;
        Charset charset2 = (i7 & 128) != 0 ? null : charset;
        C3.l.f(str, "<this>");
        int i10 = i8;
        while (i10 < length) {
            int codePointAt = str.codePointAt(i10);
            int i11 = 32;
            int i12 = 127;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= i9 && !z11) || K3.o.k0(str2, (char) codePointAt) || ((codePointAt == 37 && (!z8 || (z9 && !d(i10, length, str)))) || (codePointAt == 43 && z10)))) {
                ?? obj = new Object();
                obj.W(i8, i10, str);
                ?? r32 = 0;
                while (i10 < length) {
                    int codePointAt2 = str.codePointAt(i10);
                    if (!z8 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == 43 && z10) {
                            obj.X(z8 ? "+" : "%2B");
                        } else {
                            if (codePointAt2 >= i11 && codePointAt2 != i12) {
                                if ((codePointAt2 < 128 || z11) && !K3.o.k0(str2, (char) codePointAt2) && (codePointAt2 != 37 || (z8 && (!z9 || d(i10, length, str))))) {
                                    obj.Y(codePointAt2);
                                    i10 += Character.charCount(codePointAt2);
                                    i12 = 127;
                                    i11 = 32;
                                    r32 = r32;
                                }
                            }
                            if (r32 == 0) {
                                r32 = new Object();
                            }
                            if (charset2 == null || charset2.equals(StandardCharsets.UTF_8)) {
                                r32.Y(codePointAt2);
                            } else {
                                int charCount = Character.charCount(codePointAt2) + i10;
                                if (i10 < 0) {
                                    throw new IllegalArgumentException(AbstractC0703a.g("beginIndex < 0: ", i10).toString());
                                }
                                if (charCount < i10) {
                                    throw new IllegalArgumentException(B1.s.e(charCount, i10, "endIndex < beginIndex: ", " < ").toString());
                                }
                                if (charCount > str.length()) {
                                    StringBuilder j5 = AbstractC0703a.j("endIndex > string.length: ", charCount, " > ");
                                    j5.append(str.length());
                                    throw new IllegalArgumentException(j5.toString().toString());
                                }
                                if (charset2.equals(K3.a.f4666a)) {
                                    r32.W(i10, charCount, str);
                                } else {
                                    String substring = str.substring(i10, charCount);
                                    C3.l.e(substring, "substring(...)");
                                    byte[] bytes = substring.getBytes(charset2);
                                    C3.l.e(bytes, "getBytes(...)");
                                    r32.H(bytes, 0, bytes.length);
                                }
                            }
                            while (!r32.v()) {
                                byte readByte = r32.readByte();
                                obj.Q(37);
                                char[] cArr = s.f9435j;
                                obj.Q(cArr[((readByte & 255) >> 4) & 15]);
                                obj.Q(cArr[readByte & 15]);
                            }
                            i10 += Character.charCount(codePointAt2);
                            i12 = 127;
                            i11 = 32;
                            r32 = r32;
                        }
                    }
                    i10 += Character.charCount(codePointAt2);
                    i12 = 127;
                    i11 = 32;
                    r32 = r32;
                }
                return obj.A(obj.f14154o, K3.a.f4666a);
            }
            i10 += Character.charCount(codePointAt);
            i9 = 128;
        }
        String substring2 = str.substring(i8, length);
        C3.l.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring2;
    }

    public static boolean d(int i5, int i6, String str) {
        int i7 = i5 + 2;
        return i7 < i6 && str.charAt(i5) == '%' && f4.b.r(str.charAt(i5 + 1)) != -1 && f4.b.r(str.charAt(i7)) != -1;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [r4.h, java.lang.Object] */
    public static String f(String str, int i5, int i6, boolean z4, int i7) {
        int i8;
        if ((i7 & 1) != 0) {
            i5 = 0;
        }
        if ((i7 & 2) != 0) {
            i6 = str.length();
        }
        if ((i7 & 4) != 0) {
            z4 = false;
        }
        C3.l.f(str, "<this>");
        int i9 = i5;
        while (i9 < i6) {
            char charAt = str.charAt(i9);
            if (charAt == '%' || (charAt == '+' && z4)) {
                ?? obj = new Object();
                obj.W(i5, i9, str);
                while (i9 < i6) {
                    int codePointAt = str.codePointAt(i9);
                    if (codePointAt != 37 || (i8 = i9 + 2) >= i6) {
                        if (codePointAt == 43 && z4) {
                            obj.Q(32);
                            i9++;
                        }
                        obj.Y(codePointAt);
                        i9 += Character.charCount(codePointAt);
                    } else {
                        int r5 = f4.b.r(str.charAt(i9 + 1));
                        int r6 = f4.b.r(str.charAt(i8));
                        if (r5 != -1 && r6 != -1) {
                            obj.Q((r5 << 4) + r6);
                            i9 = Character.charCount(codePointAt) + i8;
                        }
                        obj.Y(codePointAt);
                        i9 += Character.charCount(codePointAt);
                    }
                }
                return obj.A(obj.f14154o, K3.a.f4666a);
            }
            i9++;
        }
        String substring = str.substring(i5, i6);
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 <= str.length()) {
            int r02 = K3.o.r0(str, '&', i5, false, 4);
            if (r02 == -1) {
                r02 = str.length();
            }
            int r03 = K3.o.r0(str, '=', i5, false, 4);
            if (r03 == -1 || r03 > r02) {
                String substring = str.substring(i5, r02);
                C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring);
                arrayList.add(null);
            } else {
                String substring2 = str.substring(i5, r03);
                C3.l.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring2);
                String substring3 = str.substring(r03 + 1, r02);
                C3.l.e(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring3);
            }
            i5 = r02 + 1;
        }
        return arrayList;
    }

    public static void h(List list, StringBuilder sb) {
        C3.l.f(list, "<this>");
        H3.b P4 = m4.d.P(m4.d.S(0, list.size()), 2);
        int i5 = P4.f3024n;
        int i6 = P4.f3025o;
        int i7 = P4.f3026p;
        if ((i7 <= 0 || i5 > i6) && (i7 >= 0 || i6 > i5)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i5);
            String str2 = (String) list.get(i5 + 1);
            if (i5 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i5 == i6) {
                return;
            } else {
                i5 += i7;
            }
        }
    }

    public synchronized j c(String str) {
        j jVar;
        String str2;
        try {
            C3.l.f(str, "javaName");
            LinkedHashMap linkedHashMap = j.f9379d;
            jVar = (j) linkedHashMap.get(str);
            if (jVar == null) {
                if (K3.v.g0(false, str, "TLS_")) {
                    String substring = str.substring(4);
                    C3.l.e(substring, "this as java.lang.String).substring(startIndex)");
                    str2 = "SSL_".concat(substring);
                } else if (K3.v.g0(false, str, "SSL_")) {
                    String substring2 = str.substring(4);
                    C3.l.e(substring2, "this as java.lang.String).substring(startIndex)");
                    str2 = "TLS_".concat(substring2);
                } else {
                    str2 = str;
                }
                jVar = (j) linkedHashMap.get(str2);
                if (jVar == null) {
                    jVar = new j(str);
                }
                linkedHashMap.put(str, jVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return jVar;
    }

    public List e(String str) {
        C3.l.f(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            C3.l.e(allByName, "getAllByName(hostname)");
            return AbstractC1304l.U(allByName);
        } catch (NullPointerException e5) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e5);
            throw unknownHostException;
        }
    }
}
