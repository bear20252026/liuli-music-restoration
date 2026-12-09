package a4;

/* loaded from: classes.dex */
public final class i0 implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f8130a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final B f8131b = S.a("kotlin.UByte", C0489i.f8128a);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return new o3.q(cVar.C(f8131b).v());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8131b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        byte b5 = ((o3.q) obj).f13157n;
        C3.l.f(dVar, "encoder");
        dVar.j(f8131b).k(b5);
    }
}
