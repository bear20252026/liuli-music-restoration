package a4;

import java.util.Iterator;

/* renamed from: a4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0481a implements W3.a {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // W3.a
    public Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        return e(cVar);
    }

    public final Object e(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        Object a5 = a();
        int b5 = b(a5);
        Z3.a c5 = cVar.c(getDescriptor());
        while (true) {
            int t4 = c5.t(getDescriptor());
            if (t4 == -1) {
                c5.a(getDescriptor());
                return h(a5);
            }
            f(c5, t4 + b5, a5, true);
        }
    }

    public abstract void f(Z3.a aVar, int i5, Object obj, boolean z4);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
