package x2;

import N0.j;
import Q1.C0439k;
import Q1.I;
import Q1.q;
import java.math.RoundingMode;
import u1.C1529p;
import u1.C1530q;
import u1.M;
import u1.N;
import x1.y;

/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final q f16749a;

    /* renamed from: b, reason: collision with root package name */
    public final I f16750b;

    /* renamed from: c, reason: collision with root package name */
    public final j f16751c;

    /* renamed from: d, reason: collision with root package name */
    public final C1530q f16752d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16753e;

    /* renamed from: f, reason: collision with root package name */
    public long f16754f;

    /* renamed from: g, reason: collision with root package name */
    public int f16755g;

    /* renamed from: h, reason: collision with root package name */
    public long f16756h;

    public c(q qVar, I i5, j jVar, String str, int i6) {
        this.f16749a = qVar;
        this.f16750b = i5;
        this.f16751c = jVar;
        int i7 = jVar.f5877r;
        int i8 = jVar.f5874o;
        int i9 = (i7 * i8) / 8;
        int i10 = jVar.f5876q;
        if (i10 != i9) {
            throw N.a(null, "Expected block size: " + i9 + "; got: " + i10);
        }
        int i11 = jVar.f5875p;
        int i12 = i11 * i9;
        int i13 = i12 * 8;
        int max = Math.max(i9, i12 / 10);
        this.f16753e = max;
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i(str);
        c1529p.f15400g = i13;
        c1529p.f15401h = i13;
        c1529p.f15407n = max;
        c1529p.f15386A = i8;
        c1529p.f15387B = i11;
        c1529p.f15388C = i6;
        this.f16752d = new C1530q(c1529p);
    }

    @Override // x2.b
    public final void a(long j5, int i5) {
        this.f16749a.K(new e(this.f16751c, 1, i5, j5));
        this.f16750b.d(this.f16752d);
    }

    @Override // x2.b
    public final void b(long j5) {
        this.f16754f = j5;
        this.f16755g = 0;
        this.f16756h = 0L;
    }

    @Override // x2.b
    public final boolean c(C0439k c0439k, long j5) {
        int i5;
        int i6;
        long j6 = j5;
        while (j6 > 0 && (i5 = this.f16755g) < (i6 = this.f16753e)) {
            int a5 = this.f16750b.a(c0439k, (int) Math.min(i6 - i5, j6), true);
            if (a5 == -1) {
                j6 = 0;
            } else {
                this.f16755g += a5;
                j6 -= a5;
            }
        }
        j jVar = this.f16751c;
        int i7 = jVar.f5876q;
        int i8 = this.f16755g / i7;
        if (i8 > 0) {
            long j7 = this.f16754f;
            long j8 = this.f16756h;
            long j9 = jVar.f5875p;
            int i9 = y.f16720a;
            long L4 = j7 + y.L(j8, 1000000L, j9, RoundingMode.FLOOR);
            int i10 = i8 * i7;
            int i11 = this.f16755g - i10;
            this.f16750b.b(L4, 1, i10, i11, null);
            this.f16756h += i8;
            this.f16755g = i11;
        }
        return j6 <= 0;
    }
}
