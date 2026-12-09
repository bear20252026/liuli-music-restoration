package W3;

import C3.l;
import L2.j;
import f1.AbstractC0703a;
import o3.h;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final I3.b f7676a;

    /* renamed from: b, reason: collision with root package name */
    public final o3.g f7677b = AbstractC1291E.t(h.f13142n, new j(2, this));

    public d(C3.f fVar) {
        this.f7676a = fVar;
    }

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        l.f(cVar, "decoder");
        Z3.a c5 = cVar.c(getDescriptor());
        String str = null;
        while (true) {
            int t4 = c5.t(getDescriptor());
            if (t4 == -1) {
                throw new IllegalArgumentException(AbstractC0703a.h("Polymorphic value has not been read for class ", str).toString());
            }
            if (t4 != 0) {
                if (t4 == 1) {
                    if (str == null) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                    }
                    q0.c.w(this, c5, str);
                    throw null;
                }
                StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                if (str == null) {
                    str = "unknown class";
                }
                sb.append(str);
                sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                sb.append(t4);
                throw new IllegalArgumentException(sb.toString());
            }
            str = c5.m(getDescriptor(), t4);
        }
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return (Y3.g) this.f7677b.getValue();
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        l.f(dVar, "encoder");
        l.f(obj, "value");
        q0.c.x(this, dVar, obj);
        throw null;
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f7676a + ')';
    }
}
