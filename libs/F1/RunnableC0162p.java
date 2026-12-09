package F1;

/* renamed from: F1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0162p implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2455n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0167v f2456o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ W f2457p;

    public /* synthetic */ RunnableC0162p(C0167v c0167v, W w4, int i5) {
        this.f2455n = i5;
        this.f2456o = c0167v;
        this.f2457p = w4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W w4 = this.f2457p;
        C0167v c0167v = this.f2456o;
        int i5 = this.f2455n;
        c0167v.getClass();
        switch (i5) {
            case 0:
                int i6 = x1.y.f16720a;
                E1.f fVar = c0167v.f2476b.f1342a.f1392q;
                E1.a Z4 = fVar.Z();
                fVar.a0(Z4, 1031, new E1.d(Z4, w4, 22));
                return;
            default:
                int i7 = x1.y.f16720a;
                E1.f fVar2 = c0167v.f2476b.f1342a.f1392q;
                E1.a Z5 = fVar2.Z();
                fVar2.a0(Z5, 1032, new E1.d(Z5, w4, 25));
                return;
        }
    }
}
