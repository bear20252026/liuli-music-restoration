package N;

/* renamed from: N.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0345c0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f5609a;

    public C0345c0(String str) {
        this.f5609a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0345c0) && C3.l.a(this.f5609a, ((C0345c0) obj).f5609a);
    }

    public final int hashCode() {
        return this.f5609a.hashCode();
    }

    public final String toString() {
        return B1.s.k(new StringBuilder("OpaqueKey(key="), this.f5609a, ')');
    }
}
