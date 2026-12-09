package j2;

import Q1.B;
import Q1.D;
import android.util.Pair;
import x1.y;

/* renamed from: j2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0848c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f10349a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f10350b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10351c;

    public C0848c(long j5, long[] jArr, long[] jArr2) {
        this.f10349a = jArr;
        this.f10350b = jArr2;
        this.f10351c = j5 == -9223372036854775807L ? y.F(jArr2[jArr2.length - 1]) : j5;
    }

    public static Pair a(long j5, long[] jArr, long[] jArr2) {
        int e5 = y.e(jArr, j5, true);
        long j6 = jArr[e5];
        long j7 = jArr2[e5];
        int i5 = e5 + 1;
        if (i5 == jArr.length) {
            return Pair.create(Long.valueOf(j6), Long.valueOf(j7));
        }
        return Pair.create(Long.valueOf(j5), Long.valueOf(((long) ((jArr[i5] == j6 ? 0.0d : (j5 - j6) / (r6 - j6)) * (jArr2[i5] - j7))) + j7));
    }

    @Override // j2.f
    public final long c() {
        return -1L;
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    @Override // j2.f
    public final long h(long j5) {
        return y.F(((Long) a(j5, this.f10349a, this.f10350b).second).longValue());
    }

    @Override // Q1.C
    public final B j(long j5) {
        Pair a5 = a(y.Q(y.j(j5, 0L, this.f10351c)), this.f10350b, this.f10349a);
        D d5 = new D(y.F(((Long) a5.first).longValue()), ((Long) a5.second).longValue());
        return new B(d5, d5);
    }

    @Override // j2.f
    public final int k() {
        return -2147483647;
    }

    @Override // Q1.C
    public final long l() {
        return this.f10351c;
    }
}
