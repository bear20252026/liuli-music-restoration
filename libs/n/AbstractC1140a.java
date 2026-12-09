package n;

import C3.l;

/* renamed from: n.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1140a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f12704a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f12705b = new long[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f12706c = new Object[0];

    public static final int a(int[] iArr, int i5, int i6) {
        l.f(iArr, "array");
        int i7 = i5 - 1;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) >>> 1;
            int i10 = iArr[i9];
            if (i10 < i6) {
                i8 = i9 + 1;
            } else {
                if (i10 <= i6) {
                    return i9;
                }
                i7 = i9 - 1;
            }
        }
        return ~i8;
    }

    public static final int b(long[] jArr, int i5, long j5) {
        l.f(jArr, "array");
        int i6 = i5 - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            long j6 = jArr[i8];
            if (j6 < j5) {
                i7 = i8 + 1;
            } else {
                if (j6 <= j5) {
                    return i8;
                }
                i6 = i8 - 1;
            }
        }
        return ~i7;
    }

    public static final void c(String str) {
        l.f(str, "message");
        throw new IllegalArgumentException(str);
    }
}
