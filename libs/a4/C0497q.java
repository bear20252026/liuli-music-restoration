package a4;

/* renamed from: a4.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0497q implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0497q f8153a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8154b = new Y("kotlin.Double", Y3.e.f7875p);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Double.valueOf(cVar.B());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8154b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        C3.l.f(dVar, "encoder");
        dVar.h(doubleValue);
    }
}
