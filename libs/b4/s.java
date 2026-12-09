package b4;

import a.AbstractC0474a;
import a4.Y;
import a4.Z;
import a4.o0;
import n1.AbstractC1145c;
import q3.C1363c;

/* loaded from: classes.dex */
public final class s implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final s f8747a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Y f8748b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, b4.s] */
    static {
        Y3.e eVar = Y3.e.f7880u;
        if (!(!K3.o.u0("kotlinx.serialization.json.JsonLiteral"))) {
            throw new IllegalArgumentException("Blank serial names are prohibited".toString());
        }
        Object it = ((S.j) Z.f8105a.values()).iterator();
        while (((AbstractC1145c) it).hasNext()) {
            W3.a aVar = (W3.a) ((C1363c) it).next();
            if ("kotlinx.serialization.json.JsonLiteral".equals(aVar.getDescriptor().b())) {
                throw new IllegalArgumentException(K3.p.V("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists " + C3.x.a(aVar.getClass()).b() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
        f8748b = new Y("kotlinx.serialization.json.JsonLiteral", eVar);
    }

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        m o02 = AbstractC0474a.l(cVar).o0();
        if (o02 instanceof r) {
            return (r) o02;
        }
        throw c4.m.b("Unexpected JSON element, expected JsonLiteral, had " + C3.x.a(o02.getClass()), o02.toString(), -1);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8748b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        r rVar = (r) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(rVar, "value");
        AbstractC0474a.k(dVar);
        boolean z4 = rVar.f8744n;
        String str = rVar.f8746p;
        if (z4) {
            dVar.r(str);
            return;
        }
        Y3.g gVar = rVar.f8745o;
        if (gVar != null) {
            dVar.j(gVar).r(str);
            return;
        }
        Long j02 = K3.v.j0(str);
        if (j02 != null) {
            dVar.p(j02.longValue());
            return;
        }
        o3.u m02 = E3.a.m0(str);
        if (m02 != null) {
            dVar.j(o0.f8149b).p(m02.f13161n);
            return;
        }
        Double X3 = K3.u.X(str);
        if (X3 != null) {
            dVar.h(X3.doubleValue());
            return;
        }
        Boolean bool = str.equals("true") ? Boolean.TRUE : str.equals("false") ? Boolean.FALSE : null;
        if (bool != null) {
            dVar.l(bool.booleanValue());
        } else {
            dVar.r(str);
        }
    }
}
