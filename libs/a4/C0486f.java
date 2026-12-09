package a4;

/* renamed from: a4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0486f implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0486f f8118a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8119b = new Y("kotlin.Boolean", Y3.e.f7872m);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Boolean.valueOf(cVar.i());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8119b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        C3.l.f(dVar, "encoder");
        dVar.l(booleanValue);
    }
}
