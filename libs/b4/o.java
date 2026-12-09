package b4;

import L2.C0337c;
import a.AbstractC0474a;

/* loaded from: classes.dex */
public final class o implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final o f8741a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y3.h f8742b = m4.d.h("kotlinx.serialization.json.JsonElement", Y3.c.f7871n, new Y3.g[0], new C0337c(5));

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return AbstractC0474a.l(cVar).o0();
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8742b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        m mVar = (m) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(mVar, "value");
        AbstractC0474a.k(dVar);
        if (mVar instanceof C) {
            dVar.e(D.f8691a, mVar);
        } else if (mVar instanceof x) {
            dVar.e(A.f8689a, mVar);
        } else {
            if (!(mVar instanceof e)) {
                throw new RuntimeException();
            }
            dVar.e(h.f8705a, mVar);
        }
    }
}
