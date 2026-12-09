package c3;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* loaded from: classes.dex */
public final class a0 extends AbstractC0612p implements Serializable {

    /* renamed from: q, reason: collision with root package name */
    public transient Map f8837q;

    /* renamed from: r, reason: collision with root package name */
    public transient int f8838r;

    /* renamed from: s, reason: collision with root package name */
    public transient b3.i f8839s;

    @Override // c3.AbstractC0612p
    public final C0600d a() {
        C0600d c0600d = this.f8902p;
        if (c0600d == null) {
            Map map = this.f8837q;
            c0600d = map instanceof NavigableMap ? new C0602f(this, (NavigableMap) map) : map instanceof SortedMap ? new C0605i(this, (SortedMap) map) : new C0600d(this, map);
            this.f8902p = c0600d;
        }
        return c0600d;
    }

    public final void b() {
        Map map = this.f8837q;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.f8838r = 0;
    }

    public final boolean c(Double d5, Integer num) {
        Map map = this.f8837q;
        Collection collection = (Collection) map.get(d5);
        if (collection != null) {
            if (!collection.add(num)) {
                return false;
            }
            this.f8838r++;
            return true;
        }
        List list = (List) this.f8839s.get();
        if (!list.add(num)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f8838r++;
        map.put(d5, list);
        return true;
    }
}
