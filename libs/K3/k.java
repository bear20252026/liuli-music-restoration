package K3;

/* loaded from: classes.dex */
public final class k extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ m f4693o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ CharSequence f4694p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f4695q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, CharSequence charSequence, int i5) {
        super(0);
        this.f4693o = mVar;
        this.f4694p = charSequence;
        this.f4695q = i5;
    }

    @Override // B3.a
    public final Object a() {
        return this.f4693o.b(this.f4694p, this.f4695q);
    }
}
