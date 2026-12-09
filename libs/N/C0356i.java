package N;

/* renamed from: N.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0356i extends C3.m implements B3.e {

    /* renamed from: p, reason: collision with root package name */
    public static final C0356i f5630p = new C0356i(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0356i f5631q = new C0356i(2, 1);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f5632o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0356i(int i5, int i6) {
        super(i5);
        this.f5632o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5632o) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                }
                return o3.z.f13166a;
            default:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                }
                return o3.z.f13166a;
        }
    }
}
