package m;

/* renamed from: m.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0990D {

    /* renamed from: a, reason: collision with root package name */
    public static final long[] f11539a = {-9187201950435737345L, -1};

    static {
        new x(0);
    }

    public static final void a(long[] jArr, int i5) {
        C3.l.f(jArr, "metadata");
        int i6 = (i5 + 7) >> 3;
        for (int i7 = 0; i7 < i6; i7++) {
            long j5 = jArr[i7] & (-9187201950435737472L);
            jArr[i7] = (-72340172838076674L) & ((~j5) + (j5 >>> 7));
        }
        int length = jArr.length;
        int i8 = length - 1;
        int i9 = length - 2;
        jArr[i9] = (jArr[i9] & 72057594037927935L) | (-72057594037927936L);
        jArr[i8] = jArr[0];
    }

    public static final int b(long[] jArr, int i5, int i6) {
        C3.l.f(jArr, "metadata");
        while (i5 < i6) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) == 128) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public static final int c(int i5) {
        if (i5 == 7) {
            return 6;
        }
        return i5 - (i5 / 8);
    }

    public static final x d() {
        return new x();
    }

    public static final int e(int i5) {
        if (i5 == 0) {
            return 6;
        }
        return (i5 * 2) + 1;
    }

    public static final int f(int i5) {
        if (i5 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i5);
        }
        return 0;
    }

    public static final int g(int i5) {
        if (i5 == 7) {
            return 8;
        }
        return ((i5 - 1) / 7) + i5;
    }
}
