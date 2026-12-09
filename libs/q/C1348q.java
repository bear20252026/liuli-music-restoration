package q;

/* renamed from: q.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1348q extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C1348q f13869p = new C1348q(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1348q f13870q = new C1348q(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C1348q f13871r = new C1348q(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C1348q f13872s = new C1348q(1, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C1348q f13873t = new C1348q(1, 4);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13874o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1348q(int i5, int i6) {
        super(i5);
        this.f13874o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f13874o) {
            case 0:
                ((y0.F) obj).b();
                return o3.z.f13166a;
            case 1:
                return o3.z.f13166a;
            case 2:
                ((Number) obj).longValue();
                return o3.z.f13166a;
            case 3:
                F0.s.e((F0.i) obj, F0.e.f2118d);
                return o3.z.f13166a;
            default:
                return new H0(((Number) obj).intValue());
        }
    }
}
