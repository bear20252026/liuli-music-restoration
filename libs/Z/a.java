package Z;

import C.C0093p0;
import N.C0372q;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final d f7902a = new d(-1.0f);

    /* renamed from: b, reason: collision with root package name */
    public static final d f7903b = new d(1.0f);

    /* renamed from: c, reason: collision with root package name */
    public static final StackTraceElement[] f7904c = new StackTraceElement[0];

    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static final o b(o oVar, B3.f fVar) {
        return oVar.i(new j(fVar));
    }

    public static final o c(C0372q c0372q, o oVar) {
        if (oVar.d(k.f7931o)) {
            return oVar;
        }
        c0372q.Y(1219399079);
        o oVar2 = (o) oVar.a(l.f7932b, new C0093p0(7, c0372q));
        c0372q.q(false);
        return oVar2;
    }

    public static final o d(C0372q c0372q, o oVar) {
        c0372q.X(439770924);
        o c5 = c(c0372q, oVar);
        c0372q.q(false);
        return c5;
    }
}
