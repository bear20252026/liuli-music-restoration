package a4;

import f1.AbstractC0703a;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public final class Q implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public final o3.g f8085a = AbstractC1291E.t(o3.h.f13142n, new C0501v(this));

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        Y3.g descriptor = getDescriptor();
        Z3.a c5 = cVar.c(descriptor);
        int t4 = c5.t(getDescriptor());
        if (t4 != -1) {
            throw new IllegalArgumentException(AbstractC0703a.g("Unexpected index ", t4));
        }
        c5.a(descriptor);
        return o3.z.f13166a;
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return (Y3.g) this.f8085a.getValue();
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        C3.l.f(dVar, "encoder");
        C3.l.f(obj, "value");
        dVar.c(getDescriptor()).a(getDescriptor());
    }
}
