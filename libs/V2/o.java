package V2;

import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p3.C1315w;

/* loaded from: classes.dex */
public final class o implements Iterable, D3.a {

    /* renamed from: o, reason: collision with root package name */
    public static final o f7484o = new o(C1315w.f13648n);

    /* renamed from: n, reason: collision with root package name */
    public final Map f7485n;

    public o(Map map) {
        this.f7485n = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            if (C3.l.a(this.f7485n, ((o) obj).f7485n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7485n.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.f7485n;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC0703a.p(entry.getValue());
            arrayList.add(new o3.j(str, null));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return "Parameters(entries=" + this.f7485n + ')';
    }
}
