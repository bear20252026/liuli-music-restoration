package T0;

import B1.s;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final long f7198a;

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static final long b(long j5, long j6) {
        return ((((int) (j5 >> 32)) - ((int) (j6 >> 32))) << 32) | ((((int) (j5 & 4294967295L)) - ((int) (j6 & 4294967295L))) & 4294967295L);
    }

    public static final long c(long j5, long j6) {
        return ((((int) (j5 >> 32)) + ((int) (j6 >> 32))) << 32) | ((((int) (j5 & 4294967295L)) + ((int) (j6 & 4294967295L))) & 4294967295L);
    }

    public static String d(long j5) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j5 >> 32));
        sb.append(", ");
        return s.j(sb, (int) (j5 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f7198a == ((h) obj).f7198a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7198a);
    }

    public final String toString() {
        return d(this.f7198a);
    }
}
