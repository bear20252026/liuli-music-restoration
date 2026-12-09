package a4;

/* loaded from: classes.dex */
public final class o0 implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final o0 f8148a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final B f8149b = S.a("kotlin.ULong", L.f8078a);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return new o3.u(cVar.C(f8149b).f());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8149b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        long j5 = ((o3.u) obj).f13161n;
        C3.l.f(dVar, "encoder");
        dVar.j(f8149b).p(j5);
    }
}
