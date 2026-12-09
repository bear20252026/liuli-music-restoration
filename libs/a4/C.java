package a4;

/* loaded from: classes.dex */
public final class C implements A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W3.a f8062a;

    public C(W3.a aVar) {
        this.f8062a = aVar;
    }

    @Override // a4.A
    public final W3.a[] childSerializers() {
        return new W3.a[]{this.f8062a};
    }

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // a4.A
    public final W3.a[] typeParametersSerializers() {
        return S.f8087b;
    }
}
