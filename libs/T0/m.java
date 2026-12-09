package T0;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final n[] f7209b = {new n(0), new n(4294967296L), new n(8589934592L)};

    /* renamed from: c, reason: collision with root package name */
    public static final long f7210c = E3.a.d0(Float.NaN, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f7211a;

    public /* synthetic */ m(long j5) {
        this.f7211a = j5;
    }

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static final long b(long j5) {
        return f7209b[(int) ((j5 & 1095216660480L) >>> 32)].f7212a;
    }

    public static final float c(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static String d(long j5) {
        long b5 = b(j5);
        if (n.a(b5, 0L)) {
            return "Unspecified";
        }
        if (n.a(b5, 4294967296L)) {
            return c(j5) + ".sp";
        }
        if (!n.a(b5, 8589934592L)) {
            return "Invalid";
        }
        return c(j5) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f7211a == ((m) obj).f7211a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7211a);
    }

    public final String toString() {
        return d(this.f7211a);
    }
}
