package a4;

/* loaded from: classes.dex */
public final class e0 implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f8116a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8117b = new Y("kotlin.Short", Y3.e.f7879t);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Short.valueOf(cVar.w());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8117b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        short shortValue = ((Number) obj).shortValue();
        C3.l.f(dVar, "encoder");
        dVar.i(shortValue);
    }
}
