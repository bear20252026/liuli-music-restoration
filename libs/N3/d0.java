package N3;

/* loaded from: classes.dex */
public final class d0 extends b0 {

    /* renamed from: r, reason: collision with root package name */
    public final f0 f6054r;

    /* renamed from: s, reason: collision with root package name */
    public final e0 f6055s;

    /* renamed from: t, reason: collision with root package name */
    public final C0407l f6056t;

    /* renamed from: u, reason: collision with root package name */
    public final Object f6057u;

    public d0(f0 f0Var, e0 e0Var, C0407l c0407l, Object obj) {
        this.f6054r = f0Var;
        this.f6055s = e0Var;
        this.f6056t = c0407l;
        this.f6057u = obj;
    }

    @Override // N3.b0
    public final boolean k() {
        return false;
    }

    @Override // N3.b0
    public final void l(Throwable th) {
        f0 f0Var = this.f6054r;
        f0Var.getClass();
        C0407l c0407l = this.f6056t;
        C0407l Y4 = f0.Y(c0407l);
        e0 e0Var = this.f6055s;
        Object obj = this.f6057u;
        if (Y4 == null || !f0Var.h0(e0Var, Y4, obj)) {
            h0 h0Var = e0Var.f6063n;
            h0Var.getClass();
            h0Var.e(new S3.h(2), 2);
            C0407l Y5 = f0.Y(c0407l);
            if (Y5 == null || !f0Var.h0(e0Var, Y5, obj)) {
                f0Var.s(f0Var.K(e0Var, obj));
            }
        }
    }
}
