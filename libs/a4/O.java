package a4;

/* loaded from: classes.dex */
public final class O implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final O f8081a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final N f8082b = N.f8080a;

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        throw new IllegalArgumentException("'kotlin.Nothing' does not have instances");
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8082b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        C3.l.f((Void) obj, "value");
        throw new IllegalArgumentException("'kotlin.Nothing' cannot be serialized");
    }
}
