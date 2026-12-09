package H0;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final String f2854a;

    public L(String str) {
        this.f2854a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            return C3.l.a(this.f2854a, ((L) obj).f2854a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2854a.hashCode();
    }

    public final String toString() {
        return B1.s.k(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f2854a, ')');
    }
}
