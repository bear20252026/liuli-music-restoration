package N;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final m.x f5599a;

    public final boolean equals(Object obj) {
        if (obj instanceof Z) {
            return C3.l.a(this.f5599a, ((Z) obj).f5599a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5599a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f5599a + ')';
    }
}
