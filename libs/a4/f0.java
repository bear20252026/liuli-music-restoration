package a4;

/* loaded from: classes.dex */
public final class f0 implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f8120a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8121b = new Y("kotlin.String", Y3.e.f7880u);

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return cVar.x();
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8121b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        String str = (String) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(str, "value");
        dVar.r(str);
    }
}
