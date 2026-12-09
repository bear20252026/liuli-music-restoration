package z2;

/* renamed from: z2.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1868J implements x1.k, T {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17837n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ V f17838o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f17839p;

    public /* synthetic */ C1868J(V v4, boolean z4, int i5) {
        this.f17837n = i5;
        this.f17838o = v4;
        this.f17839p = z4;
    }

    @Override // z2.T
    public void d(InterfaceC1906p interfaceC1906p, int i5) {
        switch (this.f17837n) {
            case 1:
                interfaceC1906p.a0(this.f17838o.f17914c, i5, this.f17839p);
                return;
            case 2:
                interfaceC1906p.M0(this.f17838o.f17914c, i5, this.f17839p);
                return;
            default:
                interfaceC1906p.w(this.f17838o.f17914c, i5, this.f17839p);
                return;
        }
    }

    @Override // x1.k
    public void invoke(Object obj) {
        u1.V v4 = (u1.V) obj;
        switch (this.f17837n) {
            case 0:
                v4.V(this.f17838o.f17925n.f18190r, this.f17839p);
                return;
            default:
                v4.V(this.f17838o.f17925n.f18190r, this.f17839p);
                return;
        }
    }
}
