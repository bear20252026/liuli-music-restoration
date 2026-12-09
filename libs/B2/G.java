package B2;

import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p3.AbstractC1291E;

/* loaded from: classes.dex */
public abstract class G {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f470a;

    /* renamed from: c, reason: collision with root package name */
    public final String f472c;

    /* renamed from: b, reason: collision with root package name */
    public final int f471b = -1;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f473d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f474e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f475f = new LinkedHashMap();

    public G(c0 c0Var, String str) {
        this.f470a = c0Var;
        this.f472c = str;
    }

    public F a() {
        LinkedHashMap linkedHashMap;
        F b5 = b();
        b5.f463p = null;
        Iterator it = this.f473d.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = b5.f466s;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            C0043g c0043g = (C0043g) entry.getValue();
            C3.l.f(str, "argumentName");
            C3.l.f(c0043g, "argument");
            linkedHashMap.put(str, c0043g);
        }
        Iterator it2 = this.f474e.iterator();
        while (it2.hasNext()) {
            B b6 = (B) it2.next();
            C3.l.f(b6, "navDeepLink");
            ArrayList c02 = E3.a.c0(linkedHashMap, new E(b6, 0));
            if (!c02.isEmpty()) {
                throw new IllegalArgumentException(("Deep link " + b6.f437a + " can't be used to open destination " + b5 + ".\nFollowing required arguments are missing: " + c02).toString());
            }
            b5.f464q.add(b6);
        }
        Iterator it3 = this.f475f.entrySet().iterator();
        if (it3.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it3.next();
            ((Number) entry2.getKey()).intValue();
            AbstractC0703a.p(entry2.getValue());
            C3.l.f(null, "action");
            throw null;
        }
        String str2 = this.f472c;
        if (str2 != null) {
            if (!(!K3.o.u0(str2))) {
                throw new IllegalArgumentException("Cannot have an empty route".toString());
            }
            int i5 = F.f460w;
            String concat = "android-app://androidx.navigation/".concat(str2);
            C3.l.f(concat, "uriPattern");
            ArrayList c03 = E3.a.c0(linkedHashMap, new E(new B(concat), 1));
            if (!c03.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str2 + "\" for destination " + b5 + ". Following required arguments are missing: " + c03).toString());
            }
            b5.f469v = AbstractC1291E.u(new A.b(2, concat));
            b5.f467t = concat.hashCode();
            b5.f468u = str2;
        }
        int i6 = this.f471b;
        if (i6 != -1) {
            b5.f467t = i6;
        }
        return b5;
    }

    public F b() {
        return this.f470a.a();
    }
}
