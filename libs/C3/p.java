package C3;

/* loaded from: classes.dex */
public final class p implements e {

    /* renamed from: a, reason: collision with root package name */
    public final Class f1295a;

    public p(Class cls) {
        l.f(cls, "jClass");
        this.f1295a = cls;
    }

    @Override // C3.e
    public final Class a() {
        return this.f1295a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            if (l.a(this.f1295a, ((p) obj).f1295a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1295a.hashCode();
    }

    public final String toString() {
        return this.f1295a.toString() + " (Kotlin reflection is not available)";
    }
}
