package a4;

/* loaded from: classes.dex */
public final class r0 implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f8158a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final B f8159b = S.a("kotlin.UShort", e0.f8116a);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return new o3.x(cVar.C(f8159b).w());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8159b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        short s5 = ((o3.x) obj).f13164n;
        C3.l.f(dVar, "encoder");
        dVar.j(f8159b).i(s5);
    }
}
