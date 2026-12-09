package Q1;

import java.util.Arrays;

/* renamed from: Q1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0437i implements C {

    /* renamed from: a, reason: collision with root package name */
    public final int f6606a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6607b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f6608c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f6609d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f6610e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6611f;

    public C0437i(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f6607b = iArr;
        this.f6608c = jArr;
        this.f6609d = jArr2;
        this.f6610e = jArr3;
        int length = iArr.length;
        this.f6606a = length;
        if (length > 0) {
            this.f6611f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f6611f = 0L;
        }
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    @Override // Q1.C
    public final B j(long j5) {
        long[] jArr = this.f6610e;
        int e5 = x1.y.e(jArr, j5, true);
        long j6 = jArr[e5];
        long[] jArr2 = this.f6608c;
        D d5 = new D(j6, jArr2[e5]);
        if (j6 >= j5 || e5 == this.f6606a - 1) {
            return new B(d5, d5);
        }
        int i5 = e5 + 1;
        return new B(d5, new D(jArr[i5], jArr2[i5]));
    }

    @Override // Q1.C
    public final long l() {
        return this.f6611f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f6606a + ", sizes=" + Arrays.toString(this.f6607b) + ", offsets=" + Arrays.toString(this.f6608c) + ", timeUs=" + Arrays.toString(this.f6610e) + ", durationsUs=" + Arrays.toString(this.f6609d) + ")";
    }
}
