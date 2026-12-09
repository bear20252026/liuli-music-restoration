package j2;

import Q1.B;
import Q1.D;
import java.math.RoundingMode;
import t0.C1499b;
import x1.y;

/* renamed from: j2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0847b implements f {

    /* renamed from: a, reason: collision with root package name */
    public final long f10344a;

    /* renamed from: b, reason: collision with root package name */
    public final C1499b f10345b;

    /* renamed from: c, reason: collision with root package name */
    public final C1499b f10346c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10347d;

    /* renamed from: e, reason: collision with root package name */
    public long f10348e;

    public C0847b(long j5, long j6, long j7) {
        this.f10348e = j5;
        this.f10344a = j7;
        C1499b c1499b = new C1499b();
        this.f10345b = c1499b;
        C1499b c1499b2 = new C1499b();
        this.f10346c = c1499b2;
        c1499b.a(0L);
        c1499b2.a(j6);
        int i5 = -2147483647;
        if (j5 == -9223372036854775807L) {
            this.f10347d = -2147483647;
            return;
        }
        long L4 = y.L(j6 - j7, 8L, j5, RoundingMode.HALF_UP);
        if (L4 > 0 && L4 <= 2147483647L) {
            i5 = (int) L4;
        }
        this.f10347d = i5;
    }

    public final boolean a(long j5) {
        C1499b c1499b = this.f10345b;
        return j5 - c1499b.d(c1499b.f14790a - 1) < 100000;
    }

    @Override // j2.f
    public final long c() {
        return this.f10344a;
    }

    @Override // Q1.C
    public final boolean g() {
        return true;
    }

    @Override // j2.f
    public final long h(long j5) {
        return this.f10345b.d(y.c(this.f10346c, j5));
    }

    @Override // Q1.C
    public final B j(long j5) {
        C1499b c1499b = this.f10345b;
        int c5 = y.c(c1499b, j5);
        long d5 = c1499b.d(c5);
        C1499b c1499b2 = this.f10346c;
        D d6 = new D(d5, c1499b2.d(c5));
        if (d5 == j5 || c5 == c1499b.f14790a - 1) {
            return new B(d6, d6);
        }
        int i5 = c5 + 1;
        return new B(d6, new D(c1499b.d(i5), c1499b2.d(i5)));
    }

    @Override // j2.f
    public final int k() {
        return this.f10347d;
    }

    @Override // Q1.C
    public final long l() {
        return this.f10348e;
    }
}
