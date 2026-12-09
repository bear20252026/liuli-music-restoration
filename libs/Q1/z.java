package Q1;

/* loaded from: classes.dex */
public final class z implements C {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f6668a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f6669b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6670c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6671d;

    public z(long j5, long[] jArr, long[] jArr2) {
        x1.c.d(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z4 = length > 0;
        this.f6671d = z4;
        if (!z4 || jArr2[0] <= 0) {
            this.f6668a = jArr;
            this.f6669b = jArr2;
        } else {
            int i5 = length + 1;
            long[] jArr3 = new long[i5];
            this.f6668a = jArr3;
            long[] jArr4 = new long[i5];
            this.f6669b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f6670c = j5;
    }

    @Override // Q1.C
    public final boolean g() {
        return this.f6671d;
    }

    @Override // Q1.C
    public final B j(long j5) {
        if (!this.f6671d) {
            D d5 = D.f6521c;
            return new B(d5, d5);
        }
        long[] jArr = this.f6669b;
        int e5 = x1.y.e(jArr, j5, true);
        long j6 = jArr[e5];
        long[] jArr2 = this.f6668a;
        D d6 = new D(j6, jArr2[e5]);
        if (j6 == j5 || e5 == jArr.length - 1) {
            return new B(d6, d6);
        }
        int i5 = e5 + 1;
        return new B(d6, new D(jArr[i5], jArr2[i5]));
    }

    @Override // Q1.C
    public final long l() {
        return this.f6670c;
    }
}
