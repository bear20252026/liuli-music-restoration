package w0;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f16051a;

    /* renamed from: b, reason: collision with root package name */
    public C1612F f16052b;

    /* renamed from: c, reason: collision with root package name */
    public final Z f16053c = new Z(this, 2);

    /* renamed from: d, reason: collision with root package name */
    public final Z f16054d = new Z(this, 0);

    /* renamed from: e, reason: collision with root package name */
    public final Z f16055e = new Z(this, 1);

    public a0(d0 d0Var) {
        this.f16051a = d0Var;
    }

    public final C1612F a() {
        C1612F c1612f = this.f16052b;
        if (c1612f != null) {
            return c1612f;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }
}
