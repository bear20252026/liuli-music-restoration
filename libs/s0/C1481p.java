package s0;

/* renamed from: s0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1481p {

    /* renamed from: a, reason: collision with root package name */
    public final long f14637a;

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static String b(long j5) {
        return "PointerId(value=" + j5 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1481p) {
            return this.f14637a == ((C1481p) obj).f14637a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14637a);
    }

    public final String toString() {
        return b(this.f14637a);
    }
}
