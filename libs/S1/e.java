package S1;

import Q1.B;
import Q1.D;
import Q1.I;
import x1.y;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final I f7115a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7116b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7117c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7118d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7119e;

    /* renamed from: f, reason: collision with root package name */
    public int f7120f;

    /* renamed from: g, reason: collision with root package name */
    public int f7121g;

    /* renamed from: h, reason: collision with root package name */
    public int f7122h;

    /* renamed from: i, reason: collision with root package name */
    public int f7123i;

    /* renamed from: j, reason: collision with root package name */
    public int f7124j;

    /* renamed from: k, reason: collision with root package name */
    public long[] f7125k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f7126l;

    public e(int i5, int i6, long j5, int i7, I i8) {
        boolean z4 = true;
        if (i6 != 1 && i6 != 2) {
            z4 = false;
        }
        x1.c.d(z4);
        this.f7118d = j5;
        this.f7119e = i7;
        this.f7115a = i8;
        int i9 = (((i5 % 10) + 48) << 8) | ((i5 / 10) + 48);
        this.f7116b = (i6 == 2 ? 1667497984 : 1651965952) | i9;
        this.f7117c = i6 == 2 ? i9 | 1650720768 : -1;
        this.f7125k = new long[512];
        this.f7126l = new int[512];
    }

    public final D a(int i5) {
        return new D(((this.f7118d * 1) / this.f7119e) * this.f7126l[i5], this.f7125k[i5]);
    }

    public final B b(long j5) {
        int i5 = (int) (j5 / ((this.f7118d * 1) / this.f7119e));
        int d5 = y.d(this.f7126l, i5, true, true);
        if (this.f7126l[d5] == i5) {
            D a5 = a(d5);
            return new B(a5, a5);
        }
        D a6 = a(d5);
        int i6 = d5 + 1;
        return i6 < this.f7125k.length ? new B(a6, a(i6)) : new B(a6, a6);
    }
}
