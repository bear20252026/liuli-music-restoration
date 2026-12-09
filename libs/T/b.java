package T;

import J3.i;
import Q.f;
import S.c;
import java.util.Iterator;
import p3.AbstractC1301i;

/* loaded from: classes.dex */
public final class b extends AbstractC1301i implements f {

    /* renamed from: q, reason: collision with root package name */
    public static final b f7185q;

    /* renamed from: n, reason: collision with root package name */
    public final Object f7186n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f7187o;

    /* renamed from: p, reason: collision with root package name */
    public final c f7188p;

    static {
        U.b bVar = U.b.f7243a;
        f7185q = new b(bVar, bVar, c.f7023p);
    }

    public b(Object obj, Object obj2, c cVar) {
        this.f7186n = obj;
        this.f7187o = obj2;
        this.f7188p = cVar;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        c cVar = this.f7188p;
        cVar.getClass();
        return cVar.f7025o;
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f7188p.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new i(this.f7186n, this.f7188p);
    }
}
