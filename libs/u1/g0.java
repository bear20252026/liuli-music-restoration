package u1;

import android.util.Pair;

/* loaded from: classes.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f15224a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final String f15225b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f15226c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f15227d;

    /* JADX WARN: Type inference failed for: r0v0, types: [u1.c0, java.lang.Object] */
    static {
        int i5 = x1.y.f16720a;
        f15225b = Integer.toString(0, 36);
        f15226c = Integer.toString(1, 36);
        f15227d = Integer.toString(2, 36);
    }

    public int a(boolean z4) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z4) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i5, d0 d0Var, f0 f0Var, int i6, boolean z4) {
        int i7 = g(i5, d0Var, false).f15169c;
        if (n(i7, f0Var, 0L).f15220o != i5) {
            return i5 + 1;
        }
        int e5 = e(i7, i6, z4);
        if (e5 == -1) {
            return -1;
        }
        return n(e5, f0Var, 0L).f15219n;
    }

    public int e(int i5, int i6, boolean z4) {
        if (i6 == 0) {
            if (i5 == c(z4)) {
                return -1;
            }
            return i5 + 1;
        }
        if (i6 == 1) {
            return i5;
        }
        if (i6 == 2) {
            return i5 == c(z4) ? a(z4) : i5 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int c5;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (g0Var.p() != p() || g0Var.i() != i()) {
            return false;
        }
        f0 f0Var = new f0();
        d0 d0Var = new d0();
        f0 f0Var2 = new f0();
        d0 d0Var2 = new d0();
        for (int i5 = 0; i5 < p(); i5++) {
            if (!n(i5, f0Var, 0L).equals(g0Var.n(i5, f0Var2, 0L))) {
                return false;
            }
        }
        for (int i6 = 0; i6 < i(); i6++) {
            if (!g(i6, d0Var, true).equals(g0Var.g(i6, d0Var2, true))) {
                return false;
            }
        }
        int a5 = a(true);
        if (a5 != g0Var.a(true) || (c5 = c(true)) != g0Var.c(true)) {
            return false;
        }
        while (a5 != c5) {
            int e5 = e(a5, 0, true);
            if (e5 != g0Var.e(a5, 0, true)) {
                return false;
            }
            a5 = e5;
        }
        return true;
    }

    public final d0 f(int i5, d0 d0Var) {
        return g(i5, d0Var, false);
    }

    public abstract d0 g(int i5, d0 d0Var, boolean z4);

    public d0 h(Object obj, d0 d0Var) {
        return g(b(obj), d0Var, true);
    }

    public int hashCode() {
        f0 f0Var = new f0();
        d0 d0Var = new d0();
        int p4 = p() + 217;
        for (int i5 = 0; i5 < p(); i5++) {
            p4 = (p4 * 31) + n(i5, f0Var, 0L).hashCode();
        }
        int i6 = i() + (p4 * 31);
        for (int i7 = 0; i7 < i(); i7++) {
            i6 = (i6 * 31) + g(i7, d0Var, true).hashCode();
        }
        int a5 = a(true);
        while (a5 != -1) {
            i6 = (i6 * 31) + a5;
            a5 = e(a5, 0, true);
        }
        return i6;
    }

    public abstract int i();

    public final Pair j(f0 f0Var, d0 d0Var, int i5, long j5) {
        Pair k5 = k(f0Var, d0Var, i5, j5, 0L);
        k5.getClass();
        return k5;
    }

    public final Pair k(f0 f0Var, d0 d0Var, int i5, long j5, long j6) {
        x1.c.f(i5, p());
        n(i5, f0Var, j6);
        if (j5 == -9223372036854775807L) {
            j5 = f0Var.f15217l;
            if (j5 == -9223372036854775807L) {
                return null;
            }
        }
        int i6 = f0Var.f15219n;
        g(i6, d0Var, false);
        while (i6 < f0Var.f15220o && d0Var.f15171e != j5) {
            int i7 = i6 + 1;
            if (g(i7, d0Var, false).f15171e > j5) {
                break;
            }
            i6 = i7;
        }
        g(i6, d0Var, true);
        long j7 = j5 - d0Var.f15171e;
        long j8 = d0Var.f15170d;
        if (j8 != -9223372036854775807L) {
            j7 = Math.min(j7, j8 - 1);
        }
        long max = Math.max(0L, j7);
        Object obj = d0Var.f15168b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int l(int i5, int i6, boolean z4) {
        if (i6 == 0) {
            if (i5 == a(z4)) {
                return -1;
            }
            return i5 - 1;
        }
        if (i6 == 1) {
            return i5;
        }
        if (i6 == 2) {
            return i5 == a(z4) ? c(z4) : i5 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i5);

    public abstract f0 n(int i5, f0 f0Var, long j5);

    public final void o(int i5, f0 f0Var) {
        n(i5, f0Var, 0L);
    }

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }
}
