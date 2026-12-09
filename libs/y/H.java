package y;

/* loaded from: classes.dex */
public final class H extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f16826o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f16827p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ B3.a f16828q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(int i5, float f5, B3.a aVar) {
        super(0);
        this.f16826o = i5;
        this.f16827p = f5;
        this.f16828q = aVar;
    }

    @Override // B3.a
    public final Object a() {
        return new C1739d(this.f16826o, this.f16827p, this.f16828q);
    }
}
