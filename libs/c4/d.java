package c4;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f8937a = new char[117];

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f8938b = new byte[126];

    static {
        int i5 = 0;
        for (int i6 = 0; i6 < 32; i6++) {
        }
        a(8, 'b');
        a(9, 't');
        a(10, 'n');
        a(12, 'f');
        a(13, 'r');
        a(47, '/');
        a(34, '\"');
        a(92, '\\');
        while (true) {
            byte[] bArr = f8938b;
            if (i5 >= 33) {
                bArr[9] = 3;
                bArr[10] = 3;
                bArr[13] = 3;
                bArr[32] = 3;
                bArr[44] = 4;
                bArr[58] = 5;
                bArr[123] = 6;
                bArr[125] = 7;
                bArr[91] = 8;
                bArr[93] = 9;
                bArr[34] = 1;
                bArr[92] = 2;
                return;
            }
            bArr[i5] = Byte.MAX_VALUE;
            i5++;
        }
    }

    public static void a(int i5, char c5) {
        if (c5 != 'u') {
            f8937a[c5] = (char) i5;
        }
    }
}
