package D1;

import android.util.Pair;
import c3.AbstractC0582K;
import c3.C0579H;
import java.util.ArrayList;
import java.util.List;
import u1.C1515b;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: c, reason: collision with root package name */
    public final E1.f f1515c;

    /* renamed from: d, reason: collision with root package name */
    public final x1.i f1516d;

    /* renamed from: e, reason: collision with root package name */
    public final G f1517e;

    /* renamed from: f, reason: collision with root package name */
    public long f1518f;

    /* renamed from: g, reason: collision with root package name */
    public int f1519g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1520h;

    /* renamed from: i, reason: collision with root package name */
    public Z f1521i;

    /* renamed from: j, reason: collision with root package name */
    public Z f1522j;

    /* renamed from: k, reason: collision with root package name */
    public Z f1523k;

    /* renamed from: l, reason: collision with root package name */
    public int f1524l;

    /* renamed from: m, reason: collision with root package name */
    public Object f1525m;

    /* renamed from: n, reason: collision with root package name */
    public long f1526n;

    /* renamed from: a, reason: collision with root package name */
    public final u1.d0 f1513a = new u1.d0();

    /* renamed from: b, reason: collision with root package name */
    public final u1.f0 f1514b = new u1.f0();

    /* renamed from: o, reason: collision with root package name */
    public List f1527o = new ArrayList();

    public c0(E1.f fVar, x1.v vVar, G g5) {
        this.f1515c = fVar;
        this.f1516d = vVar;
        this.f1517e = g5;
    }

    public static K1.A m(u1.g0 g0Var, Object obj, long j5, long j6, u1.f0 f0Var, u1.d0 d0Var) {
        g0Var.h(obj, d0Var);
        g0Var.o(d0Var.f15169c, f0Var);
        int b5 = g0Var.b(obj);
        Object obj2 = obj;
        while (true) {
            int i5 = d0Var.f15173g.f15153b;
            if (i5 == 0) {
                break;
            }
            if ((i5 == 1 && d0Var.h(0)) || !d0Var.i(d0Var.f15173g.f15156e)) {
                break;
            }
            long j7 = 0;
            if (d0Var.c(0L) != -1) {
                break;
            }
            if (d0Var.f15170d != 0) {
                int i6 = i5 - (d0Var.h(i5 + (-1)) ? 2 : 1);
                for (int i7 = 0; i7 <= i6; i7++) {
                    j7 += d0Var.f15173g.a(i7).f15138h;
                }
                if (d0Var.f15170d > j7) {
                    break;
                }
            }
            if (b5 > f0Var.f15220o) {
                break;
            }
            g0Var.g(b5, d0Var, true);
            obj2 = d0Var.f15168b;
            obj2.getClass();
            b5++;
        }
        g0Var.h(obj2, d0Var);
        int c5 = d0Var.c(j5);
        return c5 == -1 ? new K1.A(d0Var.b(j5), j6, obj2) : new K1.A(obj2, c5, d0Var.f(c5), j6, -1);
    }

    public final Z a() {
        Z z4 = this.f1521i;
        if (z4 == null) {
            return null;
        }
        if (z4 == this.f1522j) {
            this.f1522j = z4.f1488l;
        }
        z4.g();
        int i5 = this.f1524l - 1;
        this.f1524l = i5;
        if (i5 == 0) {
            this.f1523k = null;
            Z z5 = this.f1521i;
            this.f1525m = z5.f1478b;
            this.f1526n = z5.f1482f.f1495a.f4335d;
        }
        this.f1521i = this.f1521i.f1488l;
        k();
        return this.f1521i;
    }

    public final void b() {
        if (this.f1524l == 0) {
            return;
        }
        Z z4 = this.f1521i;
        x1.c.j(z4);
        this.f1525m = z4.f1478b;
        this.f1526n = z4.f1482f.f1495a.f4335d;
        while (z4 != null) {
            z4.g();
            z4 = z4.f1488l;
        }
        this.f1521i = null;
        this.f1523k = null;
        this.f1522j = null;
        this.f1524l = 0;
        k();
    }

    public final a0 c(u1.g0 g0Var, Z z4, long j5) {
        a0 a0Var;
        long j6;
        long j7;
        long j8;
        Object obj;
        long j9;
        long o5;
        a0 a0Var2 = z4.f1482f;
        int d5 = g0Var.d(g0Var.b(a0Var2.f1495a.f4332a), this.f1513a, this.f1514b, this.f1519g, this.f1520h);
        if (d5 == -1) {
            return null;
        }
        u1.d0 d0Var = this.f1513a;
        boolean z5 = true;
        int i5 = g0Var.g(d5, d0Var, true).f15169c;
        Object obj2 = d0Var.f15168b;
        obj2.getClass();
        K1.A a5 = a0Var2.f1495a;
        long j10 = a5.f4335d;
        if (g0Var.n(i5, this.f1514b, 0L).f15219n == d5) {
            Pair k5 = g0Var.k(this.f1514b, this.f1513a, i5, -9223372036854775807L, Math.max(0L, j5));
            if (k5 == null) {
                return null;
            }
            Object obj3 = k5.first;
            long longValue = ((Long) k5.second).longValue();
            Z z6 = z4.f1488l;
            if (z6 == null || !z6.f1478b.equals(obj3)) {
                o5 = o(obj3);
                if (o5 == -1) {
                    o5 = this.f1518f;
                    this.f1518f = 1 + o5;
                }
            } else {
                o5 = z6.f1482f.f1495a.f4335d;
            }
            a0Var = a0Var2;
            j6 = longValue;
            j7 = -9223372036854775807L;
            j8 = o5;
            obj = obj3;
        } else {
            a0Var = a0Var2;
            j6 = 0;
            j7 = 0;
            j8 = j10;
            obj = obj2;
        }
        K1.A m2 = m(g0Var, obj, j6, j8, this.f1514b, this.f1513a);
        if (j7 != -9223372036854775807L) {
            long j11 = a0Var.f1497c;
            if (j11 != -9223372036854775807L) {
                int i6 = g0Var.h(a5.f4332a, d0Var).f15173g.f15153b;
                int i7 = d0Var.f15173g.f15156e;
                if (i6 <= 0 || !d0Var.i(i7) || (i6 <= 1 && d0Var.d(i7) == Long.MIN_VALUE)) {
                    z5 = false;
                }
                if (m2.b() && z5) {
                    j9 = j11;
                    return e(g0Var, m2, j9, j6);
                }
                if (z5) {
                    j6 = j11;
                }
            }
        }
        j9 = j7;
        return e(g0Var, m2, j9, j6);
    }

    public final a0 d(u1.g0 g0Var, Z z4, long j5) {
        a0 a0Var = z4.f1482f;
        long j6 = (z4.f1491o + a0Var.f1499e) - j5;
        if (a0Var.f1501g) {
            return c(g0Var, z4, j6);
        }
        K1.A a5 = a0Var.f1495a;
        Object obj = a5.f4332a;
        u1.d0 d0Var = this.f1513a;
        g0Var.h(obj, d0Var);
        boolean b5 = a5.b();
        Object obj2 = a5.f4332a;
        if (!b5) {
            int i5 = a5.f4336e;
            if (i5 != -1 && d0Var.h(i5)) {
                return c(g0Var, z4, j6);
            }
            int f5 = d0Var.f(i5);
            boolean z5 = d0Var.i(i5) && d0Var.e(i5, f5) == 3;
            if (f5 != d0Var.f15173g.a(i5).f15132b && !z5) {
                return f(g0Var, a5.f4332a, a5.f4336e, f5, a0Var.f1499e, a5.f4335d);
            }
            g0Var.h(obj2, d0Var);
            long d5 = d0Var.d(i5);
            return g(g0Var, a5.f4332a, d5 == Long.MIN_VALUE ? d0Var.f15170d : d0Var.f15173g.a(i5).f15138h + d5, a0Var.f1499e, a5.f4335d);
        }
        C1515b c1515b = d0Var.f15173g;
        int i6 = a5.f4333b;
        int i7 = c1515b.a(i6).f15132b;
        if (i7 != -1) {
            int a6 = d0Var.f15173g.a(i6).a(a5.f4334c);
            if (a6 < i7) {
                return f(g0Var, a5.f4332a, i6, a6, a0Var.f1497c, a5.f4335d);
            }
            long j7 = a0Var.f1497c;
            if (j7 == -9223372036854775807L) {
                Pair k5 = g0Var.k(this.f1514b, d0Var, d0Var.f15169c, -9223372036854775807L, Math.max(0L, j6));
                if (k5 != null) {
                    j7 = ((Long) k5.second).longValue();
                }
            }
            g0Var.h(obj2, d0Var);
            int i8 = a5.f4333b;
            long d6 = d0Var.d(i8);
            return g(g0Var, a5.f4332a, Math.max(d6 == Long.MIN_VALUE ? d0Var.f15170d : d0Var.f15173g.a(i8).f15138h + d6, j7), a0Var.f1497c, a5.f4335d);
        }
        return null;
    }

    public final a0 e(u1.g0 g0Var, K1.A a5, long j5, long j6) {
        g0Var.h(a5.f4332a, this.f1513a);
        if (!a5.b()) {
            return g(g0Var, a5.f4332a, j6, j5, a5.f4335d);
        }
        return f(g0Var, a5.f4332a, a5.f4333b, a5.f4334c, j5, a5.f4335d);
    }

    public final a0 f(u1.g0 g0Var, Object obj, int i5, int i6, long j5, long j6) {
        K1.A a5 = new K1.A(obj, i5, i6, j6, -1);
        u1.d0 d0Var = this.f1513a;
        long a6 = g0Var.h(obj, d0Var).a(i5, i6);
        long j7 = i6 == d0Var.f(i5) ? d0Var.f15173g.f15154c : 0L;
        return new a0(a5, (a6 == -9223372036854775807L || j7 < a6) ? j7 : Math.max(0L, a6 - 1), j5, -9223372036854775807L, a6, d0Var.i(i5), false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final D1.a0 g(u1.g0 r27, java.lang.Object r28, long r29, long r31, long r33) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.c0.g(u1.g0, java.lang.Object, long, long, long):D1.a0");
    }

    public final a0 h(u1.g0 g0Var, a0 a0Var) {
        K1.A a5 = a0Var.f1495a;
        boolean b5 = a5.b();
        int i5 = a5.f4336e;
        boolean z4 = !b5 && i5 == -1;
        boolean j5 = j(g0Var, a5);
        boolean i6 = i(g0Var, a5, z4);
        Object obj = a0Var.f1495a.f4332a;
        u1.d0 d0Var = this.f1513a;
        g0Var.h(obj, d0Var);
        long d5 = (a5.b() || i5 == -1) ? -9223372036854775807L : d0Var.d(i5);
        boolean b6 = a5.b();
        int i7 = a5.f4333b;
        return new a0(a5, a0Var.f1496b, a0Var.f1497c, d5, b6 ? d0Var.a(i7, a5.f4334c) : (d5 == -9223372036854775807L || d5 == Long.MIN_VALUE) ? d0Var.f15170d : d5, a5.b() ? d0Var.i(i7) : i5 != -1 && d0Var.i(i5), z4, j5, i6);
    }

    public final boolean i(u1.g0 g0Var, K1.A a5, boolean z4) {
        int b5 = g0Var.b(a5.f4332a);
        if (g0Var.n(g0Var.g(b5, this.f1513a, false).f15169c, this.f1514b, 0L).f15214i) {
            return false;
        }
        return g0Var.d(b5, this.f1513a, this.f1514b, this.f1519g, this.f1520h) == -1 && z4;
    }

    public final boolean j(u1.g0 g0Var, K1.A a5) {
        if (!(!a5.b() && a5.f4336e == -1)) {
            return false;
        }
        Object obj = a5.f4332a;
        return g0Var.n(g0Var.h(obj, this.f1513a).f15169c, this.f1514b, 0L).f15220o == g0Var.b(obj);
    }

    public final void k() {
        C0579H j5 = AbstractC0582K.j();
        for (Z z4 = this.f1521i; z4 != null; z4 = z4.f1488l) {
            j5.a(z4.f1482f.f1495a);
        }
        Z z5 = this.f1522j;
        ((x1.v) this.f1516d).c(new b0(this, j5, z5 == null ? null : z5.f1482f.f1495a, 0));
    }

    public final boolean l(Z z4) {
        x1.c.j(z4);
        boolean z5 = false;
        if (z4.equals(this.f1523k)) {
            return false;
        }
        this.f1523k = z4;
        while (true) {
            z4 = z4.f1488l;
            if (z4 == null) {
                break;
            }
            if (z4 == this.f1522j) {
                this.f1522j = this.f1521i;
                z5 = true;
            }
            z4.g();
            this.f1524l--;
        }
        Z z6 = this.f1523k;
        z6.getClass();
        if (z6.f1488l != null) {
            z6.b();
            z6.f1488l = null;
            z6.c();
        }
        k();
        return z5;
    }

    public final K1.A n(u1.g0 g0Var, Object obj, long j5) {
        long o5;
        int b5;
        Object obj2 = obj;
        u1.d0 d0Var = this.f1513a;
        int i5 = g0Var.h(obj2, d0Var).f15169c;
        Object obj3 = this.f1525m;
        if (obj3 == null || (b5 = g0Var.b(obj3)) == -1 || g0Var.g(b5, d0Var, false).f15169c != i5) {
            Z z4 = this.f1521i;
            while (true) {
                if (z4 == null) {
                    Z z5 = this.f1521i;
                    while (true) {
                        if (z5 != null) {
                            int b6 = g0Var.b(z5.f1478b);
                            if (b6 != -1 && g0Var.g(b6, d0Var, false).f15169c == i5) {
                                o5 = z5.f1482f.f1495a.f4335d;
                                break;
                            }
                            z5 = z5.f1488l;
                        } else {
                            o5 = o(obj2);
                            if (o5 == -1) {
                                o5 = this.f1518f;
                                this.f1518f = 1 + o5;
                                if (this.f1521i == null) {
                                    this.f1525m = obj2;
                                    this.f1526n = o5;
                                }
                            }
                        }
                    }
                } else {
                    if (z4.f1478b.equals(obj2)) {
                        o5 = z4.f1482f.f1495a.f4335d;
                        break;
                    }
                    z4 = z4.f1488l;
                }
            }
        } else {
            o5 = this.f1526n;
        }
        long j6 = o5;
        g0Var.h(obj2, d0Var);
        int i6 = d0Var.f15169c;
        u1.f0 f0Var = this.f1514b;
        g0Var.o(i6, f0Var);
        boolean z6 = false;
        for (int b7 = g0Var.b(obj); b7 >= f0Var.f15219n; b7--) {
            g0Var.g(b7, d0Var, true);
            boolean z7 = d0Var.f15173g.f15153b > 0;
            z6 |= z7;
            if (d0Var.c(d0Var.f15170d) != -1) {
                obj2 = d0Var.f15168b;
                obj2.getClass();
            }
            if (z6 && (!z7 || d0Var.f15170d != 0)) {
                break;
            }
        }
        return m(g0Var, obj2, j5, j6, this.f1514b, this.f1513a);
    }

    public final long o(Object obj) {
        for (int i5 = 0; i5 < this.f1527o.size(); i5++) {
            Z z4 = (Z) this.f1527o.get(i5);
            if (z4.f1478b.equals(obj)) {
                return z4.f1482f.f1495a.f4335d;
            }
        }
        return -1L;
    }

    public final boolean p(u1.g0 g0Var) {
        Z z4;
        Z z5 = this.f1521i;
        if (z5 == null) {
            return true;
        }
        int b5 = g0Var.b(z5.f1478b);
        while (true) {
            b5 = g0Var.d(b5, this.f1513a, this.f1514b, this.f1519g, this.f1520h);
            while (true) {
                z5.getClass();
                z4 = z5.f1488l;
                if (z4 == null || z5.f1482f.f1501g) {
                    break;
                }
                z5 = z4;
            }
            if (b5 == -1 || z4 == null || g0Var.b(z4.f1478b) != b5) {
                break;
            }
            z5 = z4;
        }
        boolean l5 = l(z5);
        z5.f1482f = h(g0Var, z5.f1482f);
        return !l5;
    }

    public final boolean q(u1.g0 g0Var, long j5, long j6) {
        a0 a0Var;
        Z z4 = this.f1521i;
        Z z5 = null;
        while (z4 != null) {
            a0 a0Var2 = z4.f1482f;
            if (z5 == null) {
                a0Var = h(g0Var, a0Var2);
            } else {
                a0 d5 = d(g0Var, z5, j5);
                if (d5 == null) {
                    return !l(z5);
                }
                if (a0Var2.f1496b != d5.f1496b || !a0Var2.f1495a.equals(d5.f1495a)) {
                    return !l(z5);
                }
                a0Var = d5;
            }
            z4.f1482f = a0Var.a(a0Var2.f1497c);
            long j7 = a0Var2.f1499e;
            if (j7 != -9223372036854775807L) {
                long j8 = a0Var.f1499e;
                if (j7 != j8) {
                    z4.i();
                    return (l(z4) || (z4 == this.f1522j && !z4.f1482f.f1500f && ((j6 > Long.MIN_VALUE ? 1 : (j6 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j6 > ((j8 > (-9223372036854775807L) ? 1 : (j8 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : z4.f1491o + j8) ? 1 : (j6 == ((j8 > (-9223372036854775807L) ? 1 : (j8 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : z4.f1491o + j8) ? 0 : -1)) >= 0))) ? false : true;
                }
            }
            z5 = z4;
            z4 = z4.f1488l;
        }
        return true;
    }
}
