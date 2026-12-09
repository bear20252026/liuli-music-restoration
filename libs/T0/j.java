package T0;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f7204a;

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static final int b(long j5) {
        return (int) (j5 & 4294967295L);
    }

    public static final int c(long j5) {
        return (int) (j5 >> 32);
    }

    public static String d(long j5) {
        return ((int) (j5 >> 32)) + " x " + ((int) (j5 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f7204a == ((j) obj).f7204a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7204a);
    }

    public final String toString() {
        return d(this.f7204a);
    }
}
