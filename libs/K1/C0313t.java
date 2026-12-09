package K1;

/* renamed from: K1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0313t extends AbstractC0310p {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f4607h = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final Object f4608f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f4609g;

    public C0313t(u1.g0 g0Var, Object obj, Object obj2) {
        super(g0Var);
        this.f4608f = obj;
        this.f4609g = obj2;
    }

    @Override // K1.AbstractC0310p, u1.g0
    public final int b(Object obj) {
        Object obj2;
        if (f4607h.equals(obj) && (obj2 = this.f4609g) != null) {
            obj = obj2;
        }
        return this.f4593e.b(obj);
    }

    @Override // K1.AbstractC0310p, u1.g0
    public final u1.d0 g(int i5, u1.d0 d0Var, boolean z4) {
        this.f4593e.g(i5, d0Var, z4);
        if (x1.y.a(d0Var.f15168b, this.f4609g) && z4) {
            d0Var.f15168b = f4607h;
        }
        return d0Var;
    }

    @Override // K1.AbstractC0310p, u1.g0
    public final Object m(int i5) {
        Object m2 = this.f4593e.m(i5);
        return x1.y.a(m2, this.f4609g) ? f4607h : m2;
    }

    @Override // K1.AbstractC0310p, u1.g0
    public final u1.f0 n(int i5, u1.f0 f0Var, long j5) {
        this.f4593e.n(i5, f0Var, j5);
        if (x1.y.a(f0Var.f15206a, this.f4608f)) {
            f0Var.f15206a = u1.f0.f15196q;
        }
        return f0Var;
    }
}
