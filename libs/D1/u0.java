package D1;

/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: c, reason: collision with root package name */
    public static final u0 f1733c = new u0(0, false);

    /* renamed from: a, reason: collision with root package name */
    public final int f1734a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1735b;

    public u0(int i5, boolean z4) {
        this.f1734a = i5;
        this.f1735b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u0.class != obj.getClass()) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f1734a == u0Var.f1734a && this.f1735b == u0Var.f1735b;
    }

    public final int hashCode() {
        return (this.f1734a << 1) + (this.f1735b ? 1 : 0);
    }
}
