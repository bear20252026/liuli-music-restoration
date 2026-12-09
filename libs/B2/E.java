package B2;

/* loaded from: classes.dex */
public final class E extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f458o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B f459p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(B b5, int i5) {
        super(1);
        this.f458o = i5;
        this.f459p = b5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f458o) {
            case 0:
                C3.l.f((String) obj, "key");
                return Boolean.valueOf(!this.f459p.c().contains(r2));
            default:
                C3.l.f((String) obj, "key");
                return Boolean.valueOf(!this.f459p.c().contains(r2));
        }
    }
}
