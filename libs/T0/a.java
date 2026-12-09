package T0;

import B1.s;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f7189a;

    public /* synthetic */ a(long j5) {
        this.f7189a = j5;
    }

    public static long a(long j5, int i5, int i6, int i7, int i8, int i9) {
        if ((i9 & 1) != 0) {
            i5 = j(j5);
        }
        if ((i9 & 2) != 0) {
            i6 = h(j5);
        }
        if ((i9 & 4) != 0) {
            i7 = i(j5);
        }
        if ((i9 & 8) != 0) {
            i8 = g(j5);
        }
        if (!(i7 >= 0 && i5 >= 0)) {
            m4.d.Q("minHeight(" + i7 + ") and minWidth(" + i5 + ") must be >= 0");
            throw null;
        }
        if (!(i6 >= i5)) {
            m4.d.Q("maxWidth(" + i6 + ") must be >= minWidth(" + i5 + ')');
            throw null;
        }
        if (i8 >= i7) {
            return J2.a.O(i5, i6, i7, i8);
        }
        m4.d.Q("maxHeight(" + i8 + ") must be >= minHeight(" + i7 + ')');
        throw null;
    }

    public static final boolean b(long j5, long j6) {
        return j5 == j6;
    }

    public static final boolean c(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1);
        return (((int) (j5 >> (i6 + 46))) & ((1 << (18 - i6)) - 1)) != 0;
    }

    public static final boolean d(long j5) {
        int i5 = (int) (3 & j5);
        return (((int) (j5 >> 33)) & ((1 << (((((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1)) + 13)) - 1)) != 0;
    }

    public static final boolean e(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1);
        int i7 = (1 << (18 - i6)) - 1;
        int i8 = ((int) (j5 >> (i6 + 15))) & i7;
        int i9 = ((int) (j5 >> (i6 + 46))) & i7;
        return i8 == (i9 == 0 ? Integer.MAX_VALUE : i9 - 1);
    }

    public static final boolean f(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (1 << (((((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1)) + 13)) - 1;
        int i7 = ((int) (j5 >> 2)) & i6;
        int i8 = ((int) (j5 >> 33)) & i6;
        return i7 == (i8 == 0 ? Integer.MAX_VALUE : i8 - 1);
    }

    public static final int g(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1);
        int i7 = ((int) (j5 >> (i6 + 46))) & ((1 << (18 - i6)) - 1);
        if (i7 == 0) {
            return Integer.MAX_VALUE;
        }
        return i7 - 1;
    }

    public static final int h(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (int) (j5 >> 33);
        int i7 = i6 & ((1 << (((((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1)) + 13)) - 1);
        if (i7 == 0) {
            return Integer.MAX_VALUE;
        }
        return i7 - 1;
    }

    public static final int i(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1);
        return ((int) (j5 >> (i6 + 15))) & ((1 << (18 - i6)) - 1);
    }

    public static final int j(long j5) {
        int i5 = (int) (3 & j5);
        return ((int) (j5 >> 2)) & ((1 << (((((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1)) + 13)) - 1);
    }

    public static final boolean k(long j5) {
        int i5 = (int) (3 & j5);
        int i6 = (((i5 & 2) >> 1) * 3) + ((i5 & 1) << 1);
        return (((int) (j5 >> 33)) & ((1 << (i6 + 13)) - 1)) - 1 == 0 || (((int) (j5 >> (i6 + 46))) & ((1 << (18 - i6)) - 1)) - 1 == 0;
    }

    public static String l(long j5) {
        int h5 = h(j5);
        String valueOf = h5 == Integer.MAX_VALUE ? "Infinity" : String.valueOf(h5);
        int g5 = g(j5);
        String valueOf2 = g5 != Integer.MAX_VALUE ? String.valueOf(g5) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(j(j5));
        sb.append(", maxWidth = ");
        sb.append(valueOf);
        sb.append(", minHeight = ");
        sb.append(i(j5));
        sb.append(", maxHeight = ");
        return s.k(sb, valueOf2, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f7189a == ((a) obj).f7189a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7189a);
    }

    public final String toString() {
        return l(this.f7189a);
    }
}
