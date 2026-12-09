package f3;

import java.util.Arrays;

/* renamed from: f3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0712c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f9553a;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i5 = 0; i5 < 10; i5++) {
            bArr[i5 + 48] = (byte) i5;
        }
        for (int i6 = 0; i6 < 26; i6++) {
            byte b5 = (byte) (i6 + 10);
            bArr[i6 + 65] = b5;
            bArr[i6 + 97] = b5;
        }
        f9553a = bArr;
    }
}
