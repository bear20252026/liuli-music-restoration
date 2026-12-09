package G1;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2753n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ l f2754o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ m f2755p;

    public /* synthetic */ j(l lVar, m mVar, int i5) {
        this.f2753n = i5;
        this.f2754o = lVar;
        this.f2755p = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2753n) {
            case 0:
                l lVar = this.f2754o;
                this.f2755p.D(lVar.f2758a, lVar.f2759b);
                return;
            case 1:
                l lVar2 = this.f2754o;
                this.f2755p.O(lVar2.f2758a, lVar2.f2759b);
                return;
            case 2:
                l lVar3 = this.f2754o;
                this.f2755p.w(lVar3.f2758a, lVar3.f2759b);
                return;
            default:
                l lVar4 = this.f2754o;
                this.f2755p.S(lVar4.f2758a, lVar4.f2759b);
                return;
        }
    }
}
