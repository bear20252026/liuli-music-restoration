package x;

/* renamed from: x.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1689J extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16543o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C1692M f16544p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1689J(C1692M c1692m, int i5) {
        super(0);
        this.f16543o = i5;
        this.f16544p = c1692m;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f16543o) {
            case 0:
                C1692M c1692m = this.f16544p;
                return Float.valueOf(c1692m.f16551B.e() - c1692m.f16551B.b());
            case 1:
                return Float.valueOf(this.f16544p.f16551B.d());
            default:
                return Float.valueOf(this.f16544p.f16551B.c());
        }
    }
}
