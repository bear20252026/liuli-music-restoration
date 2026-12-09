package B2;

import java.util.ArrayList;
import java.util.Iterator;
import m.C0994H;

/* loaded from: classes.dex */
public final class J extends G {

    /* renamed from: g, reason: collision with root package name */
    public final d0 f484g;

    /* renamed from: h, reason: collision with root package name */
    public final String f485h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f486i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(d0 d0Var, String str) {
        super(d0Var.b(m4.l.w(L.class)), str);
        C3.l.f(d0Var, "provider");
        this.f486i = new ArrayList();
        this.f484g = d0Var;
        this.f485h = "home";
    }

    public final I c() {
        I i5 = (I) super.a();
        ArrayList arrayList = this.f486i;
        C3.l.f(arrayList, "nodes");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            F f5 = (F) it.next();
            if (f5 != null) {
                int i6 = f5.f467t;
                String str = f5.f468u;
                if (i6 == 0 && str == null) {
                    throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
                }
                if (i5.f468u != null && !(!C3.l.a(str, r5))) {
                    throw new IllegalArgumentException(("Destination " + f5 + " cannot have the same route as graph " + i5).toString());
                }
                if (i6 == i5.f467t) {
                    throw new IllegalArgumentException(("Destination " + f5 + " cannot have the same id as graph " + i5).toString());
                }
                C0994H c0994h = i5.f481x;
                F f6 = (F) c0994h.c(i6);
                if (f6 == f5) {
                    continue;
                } else {
                    if (f5.f462o != null) {
                        throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
                    }
                    if (f6 != null) {
                        f6.f462o = null;
                    }
                    f5.f462o = i5;
                    c0994h.e(f5.f467t, f5);
                }
            }
        }
        String str2 = this.f485h;
        if (str2 != null) {
            i5.k(str2);
            return i5;
        }
        if (this.f472c != null) {
            throw new IllegalStateException("You must set a start destination route");
        }
        throw new IllegalStateException("You must set a start destination id");
    }
}
