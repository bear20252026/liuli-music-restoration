package H3;

/* loaded from: classes.dex */
public final class d extends b {

    /* renamed from: q, reason: collision with root package name */
    public static final d f3031q = new b(1, 0, 1);

    @Override // H3.b
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.f3024n == dVar.f3024n) {
                    if (this.f3025o == dVar.f3025o) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // H3.b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f3024n * 31) + this.f3025o;
    }

    @Override // H3.b
    public final boolean isEmpty() {
        return this.f3024n > this.f3025o;
    }

    @Override // H3.b
    public final String toString() {
        return this.f3024n + ".." + this.f3025o;
    }
}
