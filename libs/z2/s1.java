package z2;

/* loaded from: classes.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final u1.G f18235a;

    /* renamed from: b, reason: collision with root package name */
    public final long f18236b;

    /* renamed from: c, reason: collision with root package name */
    public final long f18237c;

    public s1(u1.G g5, long j5, long j6) {
        this.f18235a = g5;
        this.f18236b = j5;
        this.f18237c = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return this.f18236b == s1Var.f18236b && this.f18235a.equals(s1Var.f18235a) && this.f18237c == s1Var.f18237c;
    }

    public final int hashCode() {
        long j5 = this.f18236b;
        int hashCode = (this.f18235a.hashCode() + ((217 + ((int) (j5 ^ (j5 >>> 32)))) * 31)) * 31;
        long j6 = this.f18237c;
        return hashCode + ((int) ((j6 >>> 32) ^ j6));
    }
}
