package a4;

/* loaded from: classes.dex */
public final class s0 implements W3.a {

    /* renamed from: b, reason: collision with root package name */
    public static final s0 f8165b = new s0();

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q f8166a = new Q();

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        this.f8166a.deserialize(cVar);
        return o3.z.f13166a;
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return this.f8166a.getDescriptor();
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        o3.z zVar = (o3.z) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(zVar, "value");
        this.f8166a.serialize(dVar, zVar);
    }
}
