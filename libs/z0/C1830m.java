package z0;

/* renamed from: z0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1830m extends C3.m implements B3.c {

    /* renamed from: p, reason: collision with root package name */
    public static final C1830m f17577p = new C1830m(1, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1830m f17578q = new C1830m(1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C1830m f17579r = new C1830m(1, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C1830m f17580s = new C1830m(1, 3);

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17581o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1830m(int i5, int i6) {
        super(i5);
        this.f17581o = i6;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f17581o) {
            case 0:
                return o3.z.f13166a;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            default:
                return Boolean.valueOf(AbstractC1798K.l(obj));
        }
    }
}
