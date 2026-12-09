package N;

/* renamed from: N.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0370p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5663a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5664b;

    public /* synthetic */ C0370p(int i5, Object obj) {
        this.f5663a = i5;
        this.f5664b = obj;
    }

    public final void a() {
        switch (this.f5663a) {
            case 0:
                C0372q c0372q = (C0372q) this.f5664b;
                c0372q.f5705z--;
                return;
            default:
                X.w wVar = (X.w) this.f5664b;
                wVar.f7785j--;
                return;
        }
    }

    public final void b() {
        switch (this.f5663a) {
            case 0:
                ((C0372q) this.f5664b).f5705z++;
                return;
            default:
                ((X.w) this.f5664b).f7785j++;
                return;
        }
    }
}
