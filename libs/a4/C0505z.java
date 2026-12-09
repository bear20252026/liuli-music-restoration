package a4;

/* renamed from: a4.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0505z implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0505z f8183a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8184b = new Y("kotlin.Float", Y3.e.f7876q);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Float.valueOf(cVar.y());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8184b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        float floatValue = ((Number) obj).floatValue();
        C3.l.f(dVar, "encoder");
        dVar.n(floatValue);
    }
}
