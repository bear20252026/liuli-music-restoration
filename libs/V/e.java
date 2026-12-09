package V;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f7327a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f7328b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f7329c;

    public e(int i5, long[] jArr, Object[] objArr) {
        this.f7327a = i5;
        this.f7328b = jArr;
        this.f7329c = objArr;
    }

    public final int a(long j5) {
        int i5 = this.f7327a - 1;
        if (i5 == -1) {
            return -1;
        }
        long[] jArr = this.f7328b;
        int i6 = 0;
        if (i5 == 0) {
            long j6 = jArr[0];
            if (j6 == j5) {
                return 0;
            }
            return j6 > j5 ? -2 : -1;
        }
        while (i6 <= i5) {
            int i7 = (i6 + i5) >>> 1;
            long j7 = jArr[i7] - j5;
            if (j7 < 0) {
                i6 = i7 + 1;
            } else {
                if (j7 <= 0) {
                    return i7;
                }
                i5 = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public final e b(long j5, Object obj) {
        long[] jArr;
        int i5;
        Object[] objArr = this.f7329c;
        int i6 = 0;
        int i7 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i7++;
            }
        }
        int i8 = i7 + 1;
        long[] jArr2 = new long[i8];
        Object[] objArr2 = new Object[i8];
        if (i8 > 1) {
            int i9 = 0;
            while (true) {
                jArr = this.f7328b;
                i5 = this.f7327a;
                if (i6 >= i8 || i9 >= i5) {
                    break;
                }
                long j6 = jArr[i9];
                Object obj3 = objArr[i9];
                if (j6 > j5) {
                    jArr2[i6] = j5;
                    objArr2[i6] = obj;
                    i6++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i6] = j6;
                    objArr2[i6] = obj3;
                    i6++;
                }
                i9++;
            }
            if (i9 == i5) {
                jArr2[i7] = j5;
                objArr2[i7] = obj;
            } else {
                while (i6 < i8) {
                    long j7 = jArr[i9];
                    Object obj4 = objArr[i9];
                    if (obj4 != null) {
                        jArr2[i6] = j7;
                        objArr2[i6] = obj4;
                        i6++;
                    }
                    i9++;
                }
            }
        } else {
            jArr2[0] = j5;
            objArr2[0] = obj;
        }
        return new e(i8, jArr2, objArr2);
    }
}
