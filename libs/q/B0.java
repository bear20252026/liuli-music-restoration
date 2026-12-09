package q;

/* loaded from: classes.dex */
public final class B0 extends C3.m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f13659o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ H3.a f13660p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f13661q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(float f5, H3.a aVar, int i5) {
        super(1);
        this.f13659o = f5;
        this.f13660p = aVar;
        this.f13661q = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        Float valueOf = Float.valueOf(this.f13659o);
        H3.a aVar = this.f13660p;
        F0.s.e((F0.i) obj, new F0.e(((Number) m4.d.t(valueOf, aVar)).floatValue(), aVar, this.f13661q));
        return o3.z.f13166a;
    }
}
