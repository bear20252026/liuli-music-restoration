package i2;

import Q1.C0439k;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final long[] f10120d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f10121a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public int f10122b;

    /* renamed from: c, reason: collision with root package name */
    public int f10123c;

    public static long a(int i5, boolean z4, byte[] bArr) {
        long j5 = bArr[0] & 255;
        if (z4) {
            j5 &= ~f10120d[i5 - 1];
        }
        for (int i6 = 1; i6 < i5; i6++) {
            j5 = (j5 << 8) | (bArr[i6] & 255);
        }
        return j5;
    }

    public static int b(int i5) {
        for (int i6 = 0; i6 < 8; i6++) {
            if ((f10120d[i6] & i5) != 0) {
                return i6 + 1;
            }
        }
        return -1;
    }

    public final long c(C0439k c0439k, boolean z4, boolean z5, int i5) {
        int i6 = this.f10122b;
        byte[] bArr = this.f10121a;
        if (i6 == 0) {
            if (!c0439k.a(bArr, 0, 1, z4)) {
                return -1L;
            }
            int b5 = b(bArr[0] & 255);
            this.f10123c = b5;
            if (b5 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f10122b = 1;
        }
        int i7 = this.f10123c;
        if (i7 > i5) {
            this.f10122b = 0;
            return -2L;
        }
        if (i7 != 1) {
            c0439k.a(bArr, 1, i7 - 1, false);
        }
        this.f10122b = 0;
        return a(this.f10123c, z5, bArr);
    }
}
