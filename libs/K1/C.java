package K1;

import G.C0182k;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4337n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0182k f4338o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ E f4339p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r f4340q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0316w f4341r;

    public /* synthetic */ C(C0182k c0182k, E e5, r rVar, C0316w c0316w, int i5) {
        this.f4337n = i5;
        this.f4338o = c0182k;
        this.f4339p = e5;
        this.f4340q = rVar;
        this.f4341r = c0316w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4337n) {
            case 0:
                C0182k c0182k = this.f4338o;
                this.f4339p.F(c0182k.f2630o, (A) c0182k.f2631p, this.f4340q, this.f4341r);
                return;
            case 1:
                C0182k c0182k2 = this.f4338o;
                this.f4339p.I(c0182k2.f2630o, (A) c0182k2.f2631p, this.f4340q, this.f4341r);
                return;
            default:
                C0182k c0182k3 = this.f4338o;
                this.f4339p.i(c0182k3.f2630o, (A) c0182k3.f2631p, this.f4340q, this.f4341r);
                return;
        }
    }
}
