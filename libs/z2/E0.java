package z2;

/* loaded from: classes.dex */
public final /* synthetic */ class E0 implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f17812n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ L0 f17813o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r1 f17814p;

    public /* synthetic */ E0(L0 l02, r1 r1Var, int i5) {
        this.f17812n = i5;
        this.f17813o = l02;
        this.f17814p = r1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17812n) {
            case 0:
                L0 l02 = this.f17813o;
                l02.getClass();
                r1 r1Var = this.f17814p;
                l02.f17856k.b(r1Var.S0());
                l02.f17854i.A(r1Var.z().a(17) ? r1Var.p0() : u1.g0.f15224a);
                return;
            default:
                L0 l03 = this.f17813o;
                l03.getClass();
                l03.f17856k.b(this.f17814p.S0());
                return;
        }
    }
}
