package c4;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f8989a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f8990b;

    static {
        String[] strArr = new String[93];
        for (int i5 = 0; i5 < 32; i5++) {
            strArr[i5] = "\\u" + b(i5 >> 12) + b(i5 >> 8) + b(i5 >> 4) + b(i5);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f8989a = strArr;
        byte[] bArr = new byte[93];
        for (int i6 = 0; i6 < 32; i6++) {
            bArr[i6] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f8990b = bArr;
    }

    public static final void a(StringBuilder sb, String str) {
        C3.l.f(str, "value");
        sb.append('\"');
        int length = str.length();
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            String[] strArr = f8989a;
            if (charAt < strArr.length && strArr[charAt] != null) {
                sb.append((CharSequence) str, i5, i6);
                sb.append(strArr[charAt]);
                i5 = i6 + 1;
            }
        }
        if (i5 != 0) {
            sb.append((CharSequence) str, i5, str.length());
        } else {
            sb.append(str);
        }
        sb.append('\"');
    }

    public static final char b(int i5) {
        int i6 = i5 & 15;
        return (char) (i6 < 10 ? i6 + 48 : i6 + 87);
    }
}
