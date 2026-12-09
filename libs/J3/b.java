package J3;

import java.util.HashSet;
import java.util.Iterator;
import p3.AbstractC1294b;

/* loaded from: classes.dex */
public final class b extends AbstractC1294b {

    /* renamed from: p, reason: collision with root package name */
    public final Iterator f3387p;

    /* renamed from: q, reason: collision with root package name */
    public final B3.c f3388q;

    /* renamed from: r, reason: collision with root package name */
    public final HashSet f3389r;

    public b(Iterator it, B3.c cVar) {
        C3.l.f(it, "source");
        C3.l.f(cVar, "keySelector");
        this.f3387p = it;
        this.f3388q = cVar;
        this.f3389r = new HashSet();
    }

    @Override // p3.AbstractC1294b
    public final void a() {
        Object next;
        do {
            Iterator it = this.f3387p;
            if (!it.hasNext()) {
                this.f13632n = 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.f3389r.add(this.f3388q.invoke(next)));
        this.f13633o = next;
        this.f13632n = 1;
    }
}
