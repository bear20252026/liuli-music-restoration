package b4;

import L2.C0337c;
import a.AbstractC0474a;

/* loaded from: classes.dex */
public final class D implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final D f8691a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y3.h f8692b = m4.d.h("kotlinx.serialization.json.JsonPrimitive", Y3.e.f7880u, new Y3.g[0], new C0337c(4));

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        m o02 = AbstractC0474a.l(cVar).o0();
        if (o02 instanceof C) {
            return (C) o02;
        }
        throw c4.m.b("Unexpected JSON element, expected JsonPrimitive, had " + C3.x.a(o02.getClass()), o02.toString(), -1);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8692b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C c5 = (C) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(c5, "value");
        AbstractC0474a.k(dVar);
        if (c5 instanceof u) {
            dVar.e(v.f8749a, u.INSTANCE);
        } else {
            dVar.e(s.f8747a, (r) c5);
        }
    }
}
