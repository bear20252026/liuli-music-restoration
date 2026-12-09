package z2;

/* renamed from: z2.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1864F implements T {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17815n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V f17816o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f17817p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f17818q;

    public /* synthetic */ C1864F(V v4, int i5, int i6, int i7) {
        this.f17815n = i7;
        this.f17816o = v4;
        this.f17817p = i5;
        this.f17818q = i6;
    }

    @Override // z2.T
    public final void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f17815n) {
            case 0:
                interfaceC1906p.t0(this.f17816o.f17914c, i5, this.f17817p, this.f17818q);
                return;
            case 1:
                interfaceC1906p.a1(this.f17816o.f17914c, i5, this.f17817p, this.f17818q);
                return;
            default:
                interfaceC1906p.y0(this.f17816o.f17914c, i5, this.f17817p, this.f17818q);
                return;
        }
    }
}
