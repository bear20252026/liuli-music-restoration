package K1;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final int f4381a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4382b;

    public M(int i5, boolean z4) {
        this.f4381a = i5;
        this.f4382b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M.class != obj.getClass()) {
            return false;
        }
        M m2 = (M) obj;
        return this.f4381a == m2.f4381a && this.f4382b == m2.f4382b;
    }

    public final int hashCode() {
        return (this.f4381a * 31) + (this.f4382b ? 1 : 0);
    }
}
