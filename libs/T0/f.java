package T0;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f7196a;

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f7196a == ((f) obj).f7196a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7196a);
    }

    public final String toString() {
        long j5 = this.f7196a;
        if (j5 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) e.b(Float.intBitsToFloat((int) (j5 >> 32)))) + ", " + ((Object) e.b(Float.intBitsToFloat((int) (j5 & 4294967295L)))) + ')';
    }
}
