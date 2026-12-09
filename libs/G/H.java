package G;

/* loaded from: classes.dex */
public final class H extends C3.m implements B3.a {

    /* renamed from: p, reason: collision with root package name */
    public static final H f2530p = new H(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final H f2531q = new H(0, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2532o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H(int i5, int i6) {
        super(i5);
        this.f2532o = i6;
    }

    @Override // B3.a
    public final Object a() {
        switch (this.f2532o) {
            case 0:
                return null;
            default:
                return Y.f2592b;
        }
    }
}
