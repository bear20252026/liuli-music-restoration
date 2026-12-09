package z2;

/* renamed from: z2.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1866H implements T, K0 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17830n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f17831o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f17832p;

    public /* synthetic */ C1866H(Object obj, float f5, int i5) {
        this.f17830n = i5;
        this.f17831o = obj;
        this.f17832p = f5;
    }

    @Override // z2.K0
    public void a(C1912s0 c1912s0) {
        ((L0) this.f17831o).f17852g.f17759s.l(this.f17832p);
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f17830n) {
            case 0:
                interfaceC1906p.S0(((V) this.f17831o).f17914c, i5, this.f17832p);
                return;
            default:
                interfaceC1906p.y(((V) this.f17831o).f17914c, i5, this.f17832p);
                return;
        }
    }
}
