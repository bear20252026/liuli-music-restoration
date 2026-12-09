package b4;

import a.AbstractC0474a;
import java.util.List;

/* loaded from: classes.dex */
public final class h implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public static final h f8705a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final g f8706b = g.f8702b;

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        AbstractC0474a.l(cVar);
        return new e((List) AbstractC0474a.c(o.f8741a).deserialize(cVar));
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return f8706b;
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        e eVar = (e) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(eVar, "value");
        AbstractC0474a.k(dVar);
        AbstractC0474a.c(o.f8741a).serialize(dVar, eVar);
    }
}
