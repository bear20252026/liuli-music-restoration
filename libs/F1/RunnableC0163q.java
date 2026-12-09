package F1;

/* renamed from: F1.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0163q implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2458n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0167v f2459o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Exception f2460p;

    public /* synthetic */ RunnableC0163q(C0167v c0167v, Exception exc, int i5) {
        this.f2458n = i5;
        this.f2459o = c0167v;
        this.f2460p = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception exc = this.f2460p;
        C0167v c0167v = this.f2459o;
        int i5 = this.f2458n;
        c0167v.getClass();
        switch (i5) {
            case 0:
                int i6 = x1.y.f16720a;
                E1.f fVar = c0167v.f2476b.f1342a.f1392q;
                E1.a Z4 = fVar.Z();
                fVar.a0(Z4, 1029, new E1.d(Z4, exc, 3));
                return;
            default:
                int i7 = x1.y.f16720a;
                E1.f fVar2 = c0167v.f2476b.f1342a.f1392q;
                E1.a Z5 = fVar2.Z();
                fVar2.a0(Z5, 1014, new E1.d(Z5, exc, 5));
                return;
        }
    }
}
