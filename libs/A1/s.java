package A1;

import c3.AbstractC0614r;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class s extends AbstractC0614r implements Map {

    /* renamed from: o, reason: collision with root package name */
    public final Map f110o;

    public s(Map map) {
        super(2);
        this.f110o = map;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f110o.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.f110o.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return y(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return AbstractC0614r.l(this.f110o.entrySet(), new r(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && AbstractC0614r.j(obj, this);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f110o.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return AbstractC0614r.n(entrySet());
    }

    @Override // c3.AbstractC0614r
    public final Object i() {
        return this.f110o;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.f110o;
        if (map.isEmpty()) {
            return true;
        }
        return map.size() == 1 && map.containsKey(null);
    }

    @Override // java.util.Map
    public final Set keySet() {
        return AbstractC0614r.l(this.f110o.keySet(), new r(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f110o.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f110o.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f110o.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.f110o;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f110o.values();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (r1.hasNext() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r4.equals(r1.next()) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x000e, code lost:
    
        if (r4 == null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if (r1.hasNext() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (r1.next() != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:?, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y(java.lang.Object r4) {
        /*
            r3 = this;
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r0 = r0.iterator()
            c3.W r1 = new c3.W
            r1.<init>(r0)
            r0 = 1
            if (r4 != 0) goto L1d
        L10:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L2e
            java.lang.Object r4 = r1.next()
            if (r4 != 0) goto L10
            goto L2f
        L1d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r1.next()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1d
            goto L2f
        L2e:
            r0 = 0
        L2f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: A1.s.y(java.lang.Object):boolean");
    }
}
