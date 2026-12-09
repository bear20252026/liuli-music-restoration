package B2;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public C0052p f573a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f574b;

    public abstract F a();

    public final C0052p b() {
        C0052p c0052p = this.f573a;
        if (c0052p != null) {
            return c0052p;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public F c(F f5) {
        return f5;
    }

    public void d(List list, P p4) {
        J3.g gVar = new J3.g(new J3.h(new J3.r(new J3.o(1, list), new b0(this, p4), 1), false, J3.q.f3418o));
        while (gVar.hasNext()) {
            b().f((C0049m) gVar.next());
        }
    }

    public void e(C0049m c0049m, boolean z4) {
        C3.l.f(c0049m, "popUpTo");
        List list = (List) b().f618e.f6758n.getValue();
        if (!list.contains(c0049m)) {
            throw new IllegalStateException(("popBackStack was called with " + c0049m + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C0049m c0049m2 = null;
        while (f()) {
            c0049m2 = (C0049m) listIterator.previous();
            if (C3.l.a(c0049m2, c0049m)) {
                break;
            }
        }
        if (c0049m2 != null) {
            b().c(c0049m2, z4);
        }
    }

    public boolean f() {
        return true;
    }
}
