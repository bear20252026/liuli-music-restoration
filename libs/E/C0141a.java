package E;

/* renamed from: E.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0141a extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C0141a f1795p = new C0141a(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C0141a f1796q = new C0141a(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C0141a f1797r = new C0141a(1, 2);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f1798o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0141a(int i5, int i6) {
        super(i5);
        this.f1798o = i6;
    }

    @Override // B3.c
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.f1798o) {
            case 0:
                ((Number) obj).longValue();
                return o3.z.f13166a;
            case 1:
                return o3.z.f13166a;
            default:
                int i5 = ((N0.l) obj).f5879a;
                return o3.z.f13166a;
        }
    }
}
