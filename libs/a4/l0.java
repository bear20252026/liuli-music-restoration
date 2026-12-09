package a4;

/* loaded from: classes.dex */
public final class l0 implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f8138a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final B f8139b = S.a("kotlin.UInt", F.f8066a);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return new o3.s(cVar.C(f8139b).s());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8139b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        int i5 = ((o3.s) obj).f13159n;
        C3.l.f(dVar, "encoder");
        dVar.j(f8139b).m(i5);
    }
}
