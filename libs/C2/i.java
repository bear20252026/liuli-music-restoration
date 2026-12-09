package C2;

import B2.C0049m;
import B2.C0052p;
import B2.P;
import B2.a0;
import B2.c0;
import N.C0346d;
import N.C0357i0;
import N.V;
import Q3.T;
import androidx.lifecycle.EnumC0520o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p3.AbstractC1291E;
import p3.AbstractC1306n;

@a0("composable")
/* loaded from: classes.dex */
public final class i extends c0 {

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f1203c = C0346d.Q(Boolean.FALSE, V.f5595s);

    @Override // B2.c0
    public final B2.F a() {
        return new C0115h(this, AbstractC0110c.f1194a);
    }

    @Override // B2.c0
    public final void d(List list, P p4) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0049m c0049m = (C0049m) it.next();
            C0052p b5 = b();
            C3.l.f(c0049m, "backStackEntry");
            T t4 = b5.f616c;
            Iterable iterable = (Iterable) t4.getValue();
            boolean z4 = iterable instanceof Collection;
            Q3.B b6 = b5.f618e;
            if (!z4 || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((C0049m) it2.next()) == c0049m) {
                        Iterable iterable2 = (Iterable) b6.f6758n.getValue();
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it3 = iterable2.iterator();
                            while (it3.hasNext()) {
                                if (((C0049m) it3.next()) == c0049m) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            C0049m c0049m2 = (C0049m) AbstractC1306n.u0((List) b6.f6758n.getValue());
            if (c0049m2 != null) {
                t4.m(null, AbstractC1291E.x((Set) t4.getValue(), c0049m2));
            }
            t4.m(null, AbstractC1291E.x((Set) t4.getValue(), c0049m));
            b5.f(c0049m);
        }
        this.f1203c.setValue(Boolean.FALSE);
    }

    @Override // B2.c0
    public final void e(C0049m c0049m, boolean z4) {
        b().e(c0049m, z4);
        this.f1203c.setValue(Boolean.TRUE);
    }

    public final void g(C0049m c0049m) {
        C0052p b5 = b();
        C3.l.f(c0049m, "entry");
        T t4 = b5.f616c;
        t4.m(null, AbstractC1291E.x((Set) t4.getValue(), c0049m));
        if (!b5.f621h.f500g.contains(c0049m)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        c0049m.h(EnumC0520o.f8580q);
    }
}
