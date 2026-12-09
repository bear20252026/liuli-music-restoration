package l4;

import d.F;
import r4.C1395k;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final C1395k f11421a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f11422b;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f11423c;

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f11424d;

    static {
        C1395k c1395k = C1395k.f14155q;
        f11421a = F.t("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f11422b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f11423c = new String[64];
        String[] strArr = new String[256];
        for (int i5 = 0; i5 < 256; i5++) {
            String binaryString = Integer.toBinaryString(i5);
            C3.l.e(binaryString, "toBinaryString(it)");
            strArr[i5] = K3.v.d0(f4.b.i("%8s", binaryString), ' ', '0');
        }
        f11424d = strArr;
        String[] strArr2 = f11423c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i6 = iArr[0];
        strArr2[i6 | 8] = B1.s.l(new StringBuilder(), strArr2[i6], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr2[i7];
            int i9 = iArr[0];
            String[] strArr3 = f11423c;
            int i10 = i9 | i8;
            strArr3[i10] = strArr3[i9] + '|' + strArr3[i8];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i9]);
            sb.append('|');
            strArr3[i10 | 8] = B1.s.l(sb, strArr3[i8], "|PADDED");
        }
        int length = f11423c.length;
        for (int i11 = 0; i11 < length; i11++) {
            String[] strArr4 = f11423c;
            if (strArr4[i11] == null) {
                strArr4[i11] = f11424d[i11];
            }
        }
    }

    public static String a(boolean z4, int i5, int i6, int i7, int i8) {
        String str;
        String str2;
        String[] strArr = f11422b;
        String i9 = i7 < strArr.length ? strArr[i7] : f4.b.i("0x%02x", Integer.valueOf(i7));
        if (i8 == 0) {
            str = "";
        } else {
            String[] strArr2 = f11424d;
            if (i7 != 2 && i7 != 3) {
                if (i7 == 4 || i7 == 6) {
                    str = i8 == 1 ? "ACK" : strArr2[i8];
                } else if (i7 != 7 && i7 != 8) {
                    String[] strArr3 = f11423c;
                    if (i8 < strArr3.length) {
                        str2 = strArr3[i8];
                        C3.l.c(str2);
                    } else {
                        str2 = strArr2[i8];
                    }
                    str = (i7 != 5 || (i8 & 4) == 0) ? (i7 != 0 || (i8 & 32) == 0) ? str2 : K3.v.e0(str2, "PRIORITY", "COMPRESSED") : K3.v.e0(str2, "HEADERS", "PUSH_PROMISE");
                }
            }
            str = strArr2[i8];
        }
        return f4.b.i("%s 0x%08x %5d %-13s %s", z4 ? "<<" : ">>", Integer.valueOf(i5), Integer.valueOf(i6), i9, str);
    }
}
