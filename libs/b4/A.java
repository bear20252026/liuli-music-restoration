package b4;

import a.AbstractC0474a;
import a4.H;
import a4.f0;
import java.util.Map;

/* loaded from: classes.dex */
public final class A implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final A f8689a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final z f8690b = z.f8753b;

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        AbstractC0474a.l(cVar);
        f0 f0Var = f0.f8120a;
        return new x((Map) new H(o.f8741a).deserialize(cVar));
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8690b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        x xVar = (x) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(xVar, "value");
        AbstractC0474a.k(dVar);
        f0 f0Var = f0.f8120a;
        new H(o.f8741a).serialize(dVar, xVar);
    }
}
