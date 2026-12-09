package c3;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

/* renamed from: c3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0600d extends AbstractMap {

    /* renamed from: n, reason: collision with root package name */
    public transient C0598b f8846n;

    /* renamed from: o, reason: collision with root package name */
    public transient C0611o f8847o;

    /* renamed from: p, reason: collision with root package name */
    public final transient Map f8848p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ a0 f8849q;

    public C0600d(a0 a0Var, Map map) {
        this.f8849q = a0Var;
        this.f8848p = map;
    }

    public final C0578G a(Map.Entry entry) {
        Object key = entry.getKey();
        Collection collection = (Collection) entry.getValue();
        a0 a0Var = this.f8849q;
        a0Var.getClass();
        List list = (List) collection;
        return new C0578G(key, list instanceof RandomAccess ? new C0609m(a0Var, key, list, null) : new C0609m(a0Var, key, list, null));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        a0 a0Var = this.f8849q;
        if (this.f8848p == a0Var.f8837q) {
            a0Var.b();
            return;
        }
        C0599c c0599c = new C0599c(this);
        while (c0599c.hasNext()) {
            c0599c.next();
            c0599c.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.f8848p;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C0598b c0598b = this.f8846n;
        if (c0598b != null) {
            return c0598b;
        }
        C0598b c0598b2 = new C0598b(this);
        this.f8846n = c0598b2;
        return c0598b2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.f8848p.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.f8848p;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        a0 a0Var = this.f8849q;
        a0Var.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new C0609m(a0Var, obj, list, null) : new C0609m(a0Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f8848p.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set keySet() {
        a0 a0Var = this.f8849q;
        C0601e c0601e = a0Var.f8900n;
        if (c0601e == null) {
            Map map = a0Var.f8837q;
            c0601e = map instanceof NavigableMap ? new C0603g(a0Var, (NavigableMap) map) : map instanceof SortedMap ? new C0606j(a0Var, (SortedMap) map) : new C0601e(a0Var, map);
            a0Var.f8900n = c0601e;
        }
        return c0601e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Collection collection = (Collection) this.f8848p.remove(obj);
        if (collection == null) {
            return null;
        }
        a0 a0Var = this.f8849q;
        List list = (List) a0Var.f8839s.get();
        list.addAll(collection);
        a0Var.f8838r -= collection.size();
        collection.clear();
        return list;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f8848p.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f8848p.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C0611o c0611o = this.f8847o;
        if (c0611o != null) {
            return c0611o;
        }
        C0611o c0611o2 = new C0611o(this);
        this.f8847o = c0611o2;
        return c0611o2;
    }
}
