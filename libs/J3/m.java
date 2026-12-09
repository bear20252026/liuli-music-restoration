package J3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p3.C1314v;

/* loaded from: classes.dex */
public abstract class m extends n {
    public static k t0(Iterator it) {
        C3.l.f(it, "<this>");
        return new a(new o(0, it));
    }

    public static Object u0(h hVar) {
        g gVar = new g(hVar);
        if (gVar.hasNext()) {
            return gVar.next();
        }
        return null;
    }

    public static k v0(Object obj, B3.c cVar) {
        C3.l.f(cVar, "nextFunction");
        return obj == null ? f.f3395a : new j(new A.b(13, obj), cVar);
    }

    public static h w0(k kVar, B3.c cVar) {
        return new h(new r(kVar, cVar, 1), false, q.f3418o);
    }

    public static List x0(k kVar) {
        Iterator it = kVar.iterator();
        if (!it.hasNext()) {
            return C1314v.f13647n;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return e4.l.G(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
