package o3;

/* loaded from: classes.dex */
public final class u implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final long f13161n;

    public /* synthetic */ u(long j5) {
        this.f13161n = j5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j5 = ((u) obj).f13161n;
        long j6 = this.f13161n ^ Long.MIN_VALUE;
        long j7 = j5 ^ Long.MIN_VALUE;
        if (j6 < j7) {
            return -1;
        }
        return j6 == j7 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f13161n == ((u) obj).f13161n;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f13161n);
    }

    public final String toString() {
        long j5 = this.f13161n;
        if (j5 >= 0) {
            android.support.v4.media.session.b.h(10);
            String l5 = Long.toString(j5, 10);
            C3.l.e(l5, "toString(...)");
            return l5;
        }
        long j6 = 10;
        long j7 = ((j5 >>> 1) / j6) << 1;
        long j8 = j5 - (j7 * j6);
        if (j8 >= j6) {
            j8 -= j6;
            j7++;
        }
        android.support.v4.media.session.b.h(10);
        String l6 = Long.toString(j7, 10);
        C3.l.e(l6, "toString(...)");
        android.support.v4.media.session.b.h(10);
        String l7 = Long.toString(j8, 10);
        C3.l.e(l7, "toString(...)");
        return l6.concat(l7);
    }
}
