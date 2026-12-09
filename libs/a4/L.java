package a4;

/* loaded from: classes.dex */
public final class L implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final L f8078a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8079b = new Y("kotlin.Long", Y3.e.f7878s);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Long.valueOf(cVar.f());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8079b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        long longValue = ((Number) obj).longValue();
        C3.l.f(dVar, "encoder");
        dVar.p(longValue);
    }
}
