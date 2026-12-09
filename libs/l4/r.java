package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class r {
    public static int a(int i5, int i6, int i7) {
        if ((i6 & 8) != 0) {
            i5--;
        }
        if (i7 <= i5) {
            return i5 - i7;
        }
        throw new IOException(B1.s.e(i7, i5, "PROTOCOL_ERROR padding ", " > remaining length "));
    }
}
