package o3;

/* loaded from: classes.dex */
public final class s implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final int f13159n;

    public /* synthetic */ s(int i5) {
        this.f13159n = i5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return C3.l.g(this.f13159n ^ Integer.MIN_VALUE, ((s) obj).f13159n ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f13159n == ((s) obj).f13159n;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13159n);
    }

    public final String toString() {
        return String.valueOf(this.f13159n & 4294967295L);
    }
}
