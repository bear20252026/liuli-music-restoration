package T0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f7197a;

    public static final float a(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static final float b(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f7197a == ((g) obj).f7197a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7197a);
    }

    public final String toString() {
        long j5 = this.f7197a;
        if (j5 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) e.b(b(j5))) + " x " + ((Object) e.b(a(j5)));
    }
}
