package K;

/* loaded from: classes.dex */
public final class C1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3472a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3473b;

    public /* synthetic */ C1(int i5, Object obj) {
        this.f3472a = i5;
        this.f3473b = obj;
    }

    public final void a(float f5) {
        switch (this.f3472a) {
            case 0:
                ((D1) this.f3473b).b(f5);
                return;
            default:
                L.t tVar = (L.t) this.f3473b;
                L.r.a(tVar.f4838n, tVar.f(f5));
                return;
        }
    }
}
