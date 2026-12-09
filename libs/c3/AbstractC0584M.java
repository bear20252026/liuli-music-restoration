package c3;

import G.C0182k;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* renamed from: c3.M, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0584M implements Map, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public transient AbstractC0586O f8810n;

    /* renamed from: o, reason: collision with root package name */
    public transient AbstractC0586O f8811o;

    /* renamed from: p, reason: collision with root package name */
    public transient AbstractC0577F f8812p;

    public static AbstractC0584M a(Map map) {
        if ((map instanceof AbstractC0584M) && !(map instanceof SortedMap)) {
            AbstractC0584M abstractC0584M = (AbstractC0584M) map;
            abstractC0584M.getClass();
            return abstractC0584M;
        }
        Set entrySet = map.entrySet();
        C0182k c0182k = new C0182k(entrySet instanceof Collection ? entrySet.size() : 4);
        c0182k.v(entrySet);
        return c0182k.d();
    }

    public abstract h0 b();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract i0 d();

    public abstract AbstractC0577F e();

    @Override // java.util.Map
    public final Set entrySet() {
        AbstractC0586O abstractC0586O = this.f8810n;
        if (abstractC0586O != null) {
            return abstractC0586O;
        }
        h0 b5 = b();
        this.f8810n = b5;
        return b5;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC0614r.j(obj, this);
    }

    @Override // java.util.Map
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC0577F values() {
        AbstractC0577F abstractC0577F = this.f8812p;
        if (abstractC0577F != null) {
            return abstractC0577F;
        }
        AbstractC0577F e5 = e();
        this.f8812p = e5;
        return e5;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        AbstractC0586O abstractC0586O = this.f8810n;
        if (abstractC0586O == null) {
            abstractC0586O = b();
            this.f8810n = abstractC0586O;
        }
        return AbstractC0614r.n(abstractC0586O);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        AbstractC0586O abstractC0586O = this.f8811o;
        if (abstractC0586O != null) {
            return abstractC0586O;
        }
        i0 d5 = d();
        this.f8811o = d5;
        return d5;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        AbstractC0614r.e(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z4 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z4) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z4 = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
