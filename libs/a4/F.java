package a4;

/* loaded from: classes.dex */
public final class F implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final F f8066a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8067b = new Y("kotlin.Int", Y3.e.f7877r);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return Integer.valueOf(cVar.s());
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8067b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        int intValue = ((Number) obj).intValue();
        C3.l.f(dVar, "encoder");
        dVar.m(intValue);
    }
}
