package o3;

/* loaded from: classes.dex */
public final class q implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final byte f13157n;

    public /* synthetic */ q(byte b5) {
        this.f13157n = b5;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return C3.l.g(this.f13157n & 255, ((q) obj).f13157n & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f13157n == ((q) obj).f13157n;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f13157n);
    }

    public final String toString() {
        return String.valueOf(this.f13157n & 255);
    }
}
