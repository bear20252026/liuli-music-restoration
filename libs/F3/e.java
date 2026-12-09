package F3;

import y3.AbstractC1777a;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: n, reason: collision with root package name */
    public static final d f2497n = new e();

    /* renamed from: o, reason: collision with root package name */
    public static final a f2498o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [F3.d, F3.e] */
    /* JADX WARN: Type inference failed for: r0v3, types: [F3.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        Integer num = AbstractC1777a.f17266a;
        f2498o = (num == null || num.intValue() >= 34) ? new e() : new c();
    }

    public abstract int a(int i5);

    public abstract int b();

    public int c(int i5) {
        return d(i5);
    }

    public int d(int i5) {
        int b5;
        int i6;
        if (i5 <= 0) {
            throw new IllegalArgumentException(("Random range is empty: [" + ((Object) 0) + ", " + Integer.valueOf(i5) + ").").toString());
        }
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                return a(31 - Integer.numberOfLeadingZeros(i5));
            }
            do {
                b5 = b() >>> 1;
                i6 = b5 % i5;
            } while ((i5 - 1) + (b5 - i6) < 0);
            return i6;
        }
        while (true) {
            int b6 = b();
            if (b6 >= 0 && b6 < i5) {
                return b6;
            }
        }
    }

    public long e() {
        return (b() << 32) + b();
    }

    public long f() {
        long e5;
        long j5;
        do {
            e5 = e() >>> 1;
            j5 = e5 % 8999999999L;
        } while ((e5 - j5) + 8999999998L < 0);
        return 1000000000 + j5;
    }
}
