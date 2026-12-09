package a4;

/* renamed from: a4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0493m implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0493m f8140a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8141b = new Y("kotlin.Char", Y3.e.f7874o);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Character.valueOf(cVar.k());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8141b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        char charValue = ((Character) obj).charValue();
        C3.l.f(dVar, "encoder");
        dVar.q(charValue);
    }
}
