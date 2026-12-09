package q;

/* loaded from: classes.dex */
public final class D0 extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13668o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ E0 f13669p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D0(E0 e02, int i5) {
        super(0);
        this.f13668o = i5;
        this.f13669p = e02;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f13668o) {
            case 0:
                return Float.valueOf(this.f13669p.f13681A.f());
            default:
                return Float.valueOf(this.f13669p.f13681A.f13696d.j());
        }
    }
}
