package b4;

import L2.C0337c;
import a.AbstractC0474a;

/* loaded from: classes.dex */
public final class v implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final v f8749a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y3.h f8750b = m4.d.h("kotlinx.serialization.json.JsonNull", Y3.j.f7897n, new Y3.g[0], new C0337c(4));

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        AbstractC0474a.l(cVar);
        if (cVar.j()) {
            throw new IllegalArgumentException("Expected 'null' literal");
        }
        return u.INSTANCE;
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8750b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        C3.l.f((u) obj, "value");
        AbstractC0474a.k(dVar);
        dVar.d();
    }
}
