package a4;

/* renamed from: a4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0489i implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0489i f8128a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8129b = new Y("kotlin.Byte", Y3.e.f7873n);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Byte.valueOf(cVar.v());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8129b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        byte byteValue = ((Number) obj).byteValue();
        C3.l.f(dVar, "encoder");
        dVar.k(byteValue);
    }
}
