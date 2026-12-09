package u1;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f15270d = new k0(new j0());

    /* renamed from: e, reason: collision with root package name */
    public static final String f15271e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f15272f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f15273g;

    /* renamed from: a, reason: collision with root package name */
    public final int f15274a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15275b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15276c;

    static {
        int i5 = x1.y.f16720a;
        f15271e = Integer.toString(1, 36);
        f15272f = Integer.toString(2, 36);
        f15273g = Integer.toString(3, 36);
    }

    public k0(j0 j0Var) {
        this.f15274a = j0Var.f15258a;
        this.f15275b = j0Var.f15259b;
        this.f15276c = j0Var.f15260c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k0.class != obj.getClass()) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f15274a == k0Var.f15274a && this.f15275b == k0Var.f15275b && this.f15276c == k0Var.f15276c;
    }

    public final int hashCode() {
        return ((((this.f15274a + 31) * 31) + (this.f15275b ? 1 : 0)) * 31) + (this.f15276c ? 1 : 0);
    }
}
