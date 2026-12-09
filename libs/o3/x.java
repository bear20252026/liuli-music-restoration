package o3;

/* loaded from: classes.dex */
public final class x implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public final short f13164n;

    public /* synthetic */ x(short s5) {
        this.f13164n = s5;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return C3.l.g(this.f13164n & 65535, ((x) obj).f13164n & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f13164n == ((x) obj).f13164n;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.f13164n);
    }

    public final String toString() {
        return String.valueOf(65535 & this.f13164n);
    }
}
