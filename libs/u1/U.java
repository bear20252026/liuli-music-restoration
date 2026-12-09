package u1;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public final C1527n f15100a;

    public U(C1527n c1527n) {
        this.f15100a = c1527n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof U) {
            return this.f15100a.equals(((U) obj).f15100a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f15100a.hashCode();
    }
}
