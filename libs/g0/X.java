package g0;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: b, reason: collision with root package name */
    public static final long f9651b = L.i(0.5f, 0.5f);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f9652c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f9653a;

    public static final boolean a(long j5, long j6) {
        return j5 == j6;
    }

    public static final float b(long j5) {
        return Float.intBitsToFloat((int) (j5 >> 32));
    }

    public static final float c(long j5) {
        return Float.intBitsToFloat((int) (j5 & 4294967295L));
    }

    public static String d(long j5) {
        return "TransformOrigin(packedValue=" + j5 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof X) {
            return this.f9653a == ((X) obj).f9653a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9653a);
    }

    public final String toString() {
        return d(this.f9653a);
    }
}
