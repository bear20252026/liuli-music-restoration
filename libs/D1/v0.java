package D1;

/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final v0 f1738c;

    /* renamed from: a, reason: collision with root package name */
    public final long f1739a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1740b;

    static {
        v0 v0Var = new v0(0L, 0L);
        new v0(Long.MAX_VALUE, Long.MAX_VALUE);
        new v0(Long.MAX_VALUE, 0L);
        new v0(0L, Long.MAX_VALUE);
        f1738c = v0Var;
    }

    public v0(long j5, long j6) {
        x1.c.d(j5 >= 0);
        x1.c.d(j6 >= 0);
        this.f1739a = j5;
        this.f1740b = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v0.class != obj.getClass()) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f1739a == v0Var.f1739a && this.f1740b == v0Var.f1740b;
    }

    public final int hashCode() {
        return (((int) this.f1739a) * 31) + ((int) this.f1740b);
    }
}
