package D1;

import android.os.SystemClock;
import java.util.List;

/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: u, reason: collision with root package name */
    public static final K1.A f1655u = new K1.A(new Object());

    /* renamed from: a, reason: collision with root package name */
    public final u1.g0 f1656a;

    /* renamed from: b, reason: collision with root package name */
    public final K1.A f1657b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1658c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1659d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1660e;

    /* renamed from: f, reason: collision with root package name */
    public final C0128m f1661f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1662g;

    /* renamed from: h, reason: collision with root package name */
    public final K1.h0 f1663h;

    /* renamed from: i, reason: collision with root package name */
    public final M1.v f1664i;

    /* renamed from: j, reason: collision with root package name */
    public final List f1665j;

    /* renamed from: k, reason: collision with root package name */
    public final K1.A f1666k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f1667l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1668m;

    /* renamed from: n, reason: collision with root package name */
    public final int f1669n;

    /* renamed from: o, reason: collision with root package name */
    public final u1.Q f1670o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f1671p;

    /* renamed from: q, reason: collision with root package name */
    public volatile long f1672q;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f1673r;

    /* renamed from: s, reason: collision with root package name */
    public volatile long f1674s;

    /* renamed from: t, reason: collision with root package name */
    public volatile long f1675t;

    public n0(u1.g0 g0Var, K1.A a5, long j5, long j6, int i5, C0128m c0128m, boolean z4, K1.h0 h0Var, M1.v vVar, List list, K1.A a6, boolean z5, int i6, int i7, u1.Q q5, long j7, long j8, long j9, long j10, boolean z6) {
        this.f1656a = g0Var;
        this.f1657b = a5;
        this.f1658c = j5;
        this.f1659d = j6;
        this.f1660e = i5;
        this.f1661f = c0128m;
        this.f1662g = z4;
        this.f1663h = h0Var;
        this.f1664i = vVar;
        this.f1665j = list;
        this.f1666k = a6;
        this.f1667l = z5;
        this.f1668m = i6;
        this.f1669n = i7;
        this.f1670o = q5;
        this.f1672q = j7;
        this.f1673r = j8;
        this.f1674s = j9;
        this.f1675t = j10;
        this.f1671p = z6;
    }

    public static n0 h(M1.v vVar) {
        u1.c0 c0Var = u1.g0.f15224a;
        K1.A a5 = f1655u;
        return new n0(c0Var, a5, -9223372036854775807L, 0L, 1, null, false, K1.h0.f4560d, vVar, c3.f0.f8859r, a5, false, 1, 0, u1.Q.f15089d, 0L, 0L, 0L, 0L, false);
    }

    public final n0 a(K1.A a5) {
        return new n0(this.f1656a, this.f1657b, this.f1658c, this.f1659d, this.f1660e, this.f1661f, this.f1662g, this.f1663h, this.f1664i, this.f1665j, a5, this.f1667l, this.f1668m, this.f1669n, this.f1670o, this.f1672q, this.f1673r, this.f1674s, this.f1675t, this.f1671p);
    }

    public final n0 b(K1.A a5, long j5, long j6, long j7, long j8, K1.h0 h0Var, M1.v vVar, List list) {
        return new n0(this.f1656a, a5, j6, j7, this.f1660e, this.f1661f, this.f1662g, h0Var, vVar, list, this.f1666k, this.f1667l, this.f1668m, this.f1669n, this.f1670o, this.f1672q, j8, j5, SystemClock.elapsedRealtime(), this.f1671p);
    }

    public final n0 c(int i5, int i6, boolean z4) {
        return new n0(this.f1656a, this.f1657b, this.f1658c, this.f1659d, this.f1660e, this.f1661f, this.f1662g, this.f1663h, this.f1664i, this.f1665j, this.f1666k, z4, i5, i6, this.f1670o, this.f1672q, this.f1673r, this.f1674s, this.f1675t, this.f1671p);
    }

    public final n0 d(C0128m c0128m) {
        return new n0(this.f1656a, this.f1657b, this.f1658c, this.f1659d, this.f1660e, c0128m, this.f1662g, this.f1663h, this.f1664i, this.f1665j, this.f1666k, this.f1667l, this.f1668m, this.f1669n, this.f1670o, this.f1672q, this.f1673r, this.f1674s, this.f1675t, this.f1671p);
    }

    public final n0 e(u1.Q q5) {
        return new n0(this.f1656a, this.f1657b, this.f1658c, this.f1659d, this.f1660e, this.f1661f, this.f1662g, this.f1663h, this.f1664i, this.f1665j, this.f1666k, this.f1667l, this.f1668m, this.f1669n, q5, this.f1672q, this.f1673r, this.f1674s, this.f1675t, this.f1671p);
    }

    public final n0 f(int i5) {
        return new n0(this.f1656a, this.f1657b, this.f1658c, this.f1659d, i5, this.f1661f, this.f1662g, this.f1663h, this.f1664i, this.f1665j, this.f1666k, this.f1667l, this.f1668m, this.f1669n, this.f1670o, this.f1672q, this.f1673r, this.f1674s, this.f1675t, this.f1671p);
    }

    public final n0 g(u1.g0 g0Var) {
        return new n0(g0Var, this.f1657b, this.f1658c, this.f1659d, this.f1660e, this.f1661f, this.f1662g, this.f1663h, this.f1664i, this.f1665j, this.f1666k, this.f1667l, this.f1668m, this.f1669n, this.f1670o, this.f1672q, this.f1673r, this.f1674s, this.f1675t, this.f1671p);
    }

    public final long i() {
        long j5;
        long j6;
        if (!j()) {
            return this.f1674s;
        }
        do {
            j5 = this.f1675t;
            j6 = this.f1674s;
        } while (j5 != this.f1675t);
        return x1.y.F(x1.y.Q(j6) + (((float) (SystemClock.elapsedRealtime() - j5)) * this.f1670o.f15092a));
    }

    public final boolean j() {
        return this.f1660e == 3 && this.f1667l && this.f1669n == 0;
    }
}
