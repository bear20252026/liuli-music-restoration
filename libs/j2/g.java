package j2;

import Q1.B;
import Q1.D;
import x1.y;

/* loaded from: classes.dex */
public final class g implements f {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f10372a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f10373b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10374c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10375d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10376e;

    public g(long[] jArr, long[] jArr2, long j5, long j6, int i5) {
        this.f10372a = jArr;
        this.f10373b = jArr2;
        this.f10374c = j5;
        this.f10375d = j6;
        this.f10376e = i5;
    }

    @Override // j2.f
    public final long c() {
        return this.f10375d;
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    @Override // j2.f
    public final long h(long j5) {
        return this.f10372a[y.e(this.f10373b, j5, true)];
    }

    @Override // Q1.C
    public final B j(long j5) {
        long[] jArr = this.f10372a;
        int e5 = y.e(jArr, j5, true);
        long j6 = jArr[e5];
        long[] jArr2 = this.f10373b;
        D d5 = new D(j6, jArr2[e5]);
        if (j6 >= j5 || e5 == jArr.length - 1) {
            return new B(d5, d5);
        }
        int i5 = e5 + 1;
        return new B(d5, new D(jArr[i5], jArr2[i5]));
    }

    @Override // j2.f
    public final int k() {
        return this.f10376e;
    }

    @Override // Q1.C
    public final long l() {
        return this.f10374c;
    }
}
