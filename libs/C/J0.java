package C;

/* loaded from: classes.dex */
public final class J0 extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f750o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ N0 f751p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J0(N0 n02, int i5) {
        super(0);
        this.f750o = i5;
        this.f751p = n02;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f750o) {
            case 0:
                return Boolean.valueOf(this.f751p.a() > 0.0f);
            default:
                N0 n02 = this.f751p;
                return Boolean.valueOf(n02.f774a.j() < n02.f775b.j());
        }
    }
}
