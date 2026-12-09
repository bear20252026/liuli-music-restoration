package j2;

import Q1.B;
import Q1.D;
import x1.y;

/* loaded from: classes.dex */
public final class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public final long f10377a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10378b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10379c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10380d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10381e;

    /* renamed from: f, reason: collision with root package name */
    public final long f10382f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f10383g;

    public h(long j5, int i5, long j6, int i6, long j7, long[] jArr) {
        this.f10377a = j5;
        this.f10378b = i5;
        this.f10379c = j6;
        this.f10380d = i6;
        this.f10381e = j7;
        this.f10383g = jArr;
        this.f10382f = j7 != -1 ? j5 + j7 : -1L;
    }

    @Override // j2.f
    public final long c() {
        return this.f10382f;
    }

    @Override // Q1.C
    public final boolean g() {
        return this.f10383g != null;
    }

    @Override // j2.f
    public final long h(long j5) {
        long j6 = j5 - this.f10377a;
        if (!g() || j6 <= this.f10378b) {
            return 0L;
        }
        long[] jArr = this.f10383g;
        x1.c.j(jArr);
        double d5 = (j6 * 256.0d) / this.f10381e;
        int e5 = y.e(jArr, (long) d5, true);
        long j7 = this.f10379c;
        long j8 = (e5 * j7) / 100;
        long j9 = jArr[e5];
        int i5 = e5 + 1;
        long j10 = (j7 * i5) / 100;
        return Math.round((j9 == (e5 == 99 ? 256L : jArr[i5]) ? 0.0d : (d5 - j9) / (r0 - j9)) * (j10 - j8)) + j8;
    }

    @Override // Q1.C
    public final B j(long j5) {
        double d5;
        boolean g5 = g();
        int i5 = this.f10378b;
        long j6 = this.f10377a;
        if (!g5) {
            D d6 = new D(0L, j6 + i5);
            return new B(d6, d6);
        }
        long j7 = y.j(j5, 0L, this.f10379c);
        double d7 = (j7 * 100.0d) / this.f10379c;
        double d8 = 0.0d;
        if (d7 > 0.0d) {
            if (d7 >= 100.0d) {
                d5 = 256.0d;
                d8 = 256.0d;
                double d9 = d8 / d5;
                long j8 = this.f10381e;
                D d10 = new D(j7, j6 + y.j(Math.round(d9 * j8), i5, j8 - 1));
                return new B(d10, d10);
            }
            int i6 = (int) d7;
            long[] jArr = this.f10383g;
            x1.c.j(jArr);
            double d11 = jArr[i6];
            d8 = (((i6 == 99 ? 256.0d : jArr[i6 + 1]) - d11) * (d7 - i6)) + d11;
        }
        d5 = 256.0d;
        double d92 = d8 / d5;
        long j82 = this.f10381e;
        D d102 = new D(j7, j6 + y.j(Math.round(d92 * j82), i5, j82 - 1));
        return new B(d102, d102);
    }

    @Override // j2.f
    public final int k() {
        return this.f10380d;
    }

    @Override // Q1.C
    public final long l() {
        return this.f10379c;
    }
}
