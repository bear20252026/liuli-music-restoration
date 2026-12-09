package S;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class e extends AbstractMap implements Q.d, Map, D3.e {

    /* renamed from: n, reason: collision with root package name */
    public c f7029n;

    /* renamed from: o, reason: collision with root package name */
    public U.b f7030o = new Object();

    /* renamed from: p, reason: collision with root package name */
    public n f7031p;

    /* renamed from: q, reason: collision with root package name */
    public Object f7032q;

    /* renamed from: r, reason: collision with root package name */
    public int f7033r;

    /* renamed from: s, reason: collision with root package name */
    public int f7034s;

    /* JADX WARN: Type inference failed for: r0v0, types: [U.b, java.lang.Object] */
    public e(c cVar) {
        this.f7029n = cVar;
        this.f7031p = cVar.f7024n;
        cVar.getClass();
        this.f7034s = cVar.f7025o;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [U.b, java.lang.Object] */
    @Override // Q.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c c() {
        n nVar = this.f7031p;
        c cVar = this.f7029n;
        if (nVar != cVar.f7024n) {
            this.f7030o = new Object();
            cVar = new c(this.f7031p, this.f7034s);
        }
        this.f7029n = cVar;
        return cVar;
    }

    public final void b(int i5) {
        this.f7034s = i5;
        this.f7033r++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f7031p = n.f7048e;
        b(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f7031p.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new g(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f7031p.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new g(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f7032q = null;
        this.f7031p = this.f7031p.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f7032q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [U.a, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        c cVar = null;
        c cVar2 = map instanceof c ? (c) map : null;
        if (cVar2 == null) {
            e eVar = map instanceof e ? (e) map : null;
            if (eVar != null) {
                cVar = eVar.c();
            }
        } else {
            cVar = cVar2;
        }
        if (cVar == null) {
            super.putAll(map);
            return;
        }
        ?? obj = new Object();
        obj.f7242a = 0;
        int i5 = this.f7034s;
        n nVar = this.f7031p;
        n nVar2 = cVar.f7024n;
        C3.l.d(nVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f7031p = nVar.m(nVar2, 0, obj, this);
        int i6 = (cVar.f7025o + i5) - obj.f7242a;
        if (i5 != i6) {
            b(i6);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i5 = this.f7034s;
        n o5 = this.f7031p.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (o5 == null) {
            o5 = n.f7048e;
        }
        this.f7031p = o5;
        return i5 != this.f7034s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f7034s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f7032q = null;
        n n5 = this.f7031p.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (n5 == null) {
            n5 = n.f7048e;
        }
        this.f7031p = n5;
        return this.f7032q;
    }
}
