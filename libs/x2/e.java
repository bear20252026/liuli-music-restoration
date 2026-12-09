package x2;

import N0.j;
import Q1.B;
import Q1.C;
import Q1.D;
import java.math.RoundingMode;
import x1.y;

/* loaded from: classes.dex */
public final class e implements C {

    /* renamed from: a, reason: collision with root package name */
    public final j f16764a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16765b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16766c;

    /* renamed from: d, reason: collision with root package name */
    public final long f16767d;

    /* renamed from: e, reason: collision with root package name */
    public final long f16768e;

    public e(j jVar, int i5, long j5, long j6) {
        this.f16764a = jVar;
        this.f16765b = i5;
        this.f16766c = j5;
        long j7 = (j6 - j5) / jVar.f5876q;
        this.f16767d = j7;
        this.f16768e = a(j7);
    }

    public final long a(long j5) {
        long j6 = j5 * this.f16765b;
        long j7 = this.f16764a.f5875p;
        int i5 = y.f16720a;
        return y.L(j6, 1000000L, j7, RoundingMode.FLOOR);
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    @Override // Q1.C
    public final B j(long j5) {
        j jVar = this.f16764a;
        long j6 = this.f16767d;
        long j7 = y.j((jVar.f5875p * j5) / (this.f16765b * 1000000), 0L, j6 - 1);
        long j8 = this.f16766c;
        long a5 = a(j7);
        D d5 = new D(a5, (jVar.f5876q * j7) + j8);
        if (a5 >= j5 || j7 == j6 - 1) {
            return new B(d5, d5);
        }
        long j9 = j7 + 1;
        return new B(d5, new D(a(j9), (jVar.f5876q * j9) + j8));
    }

    @Override // Q1.C
    public final long l() {
        return this.f16768e;
    }
}
