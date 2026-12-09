package c3;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: c3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0611o extends AbstractCollection {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8896n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8897o;

    public /* synthetic */ C0611o(int i5, Serializable serializable) {
        this.f8896n = i5;
        this.f8897o = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f8896n) {
            case 0:
                ((a0) ((AbstractC0612p) this.f8897o)).b();
                return;
            case 1:
                ((C0619w) this.f8897o).clear();
                return;
            default:
                ((Map) this.f8897o).clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f8896n) {
            case 0:
                Iterator it = ((C0611o) ((AbstractC0612p) this.f8897o).a().values()).iterator();
                while (it.hasNext()) {
                    if (((Collection) it.next()).contains(obj)) {
                        return true;
                    }
                }
                return false;
            case 1:
            default:
                return super.contains(obj);
            case 2:
                return ((Map) this.f8897o).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f8896n) {
            case 2:
                return ((Map) this.f8897o).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f8896n) {
            case 0:
                a0 a0Var = (a0) ((AbstractC0612p) this.f8897o);
                a0Var.getClass();
                return new C0597a(a0Var);
            case 1:
                C0619w c0619w = (C0619w) this.f8897o;
                Map b5 = c0619w.b();
                return b5 != null ? b5.values().iterator() : new C0615s(c0619w, 2);
            default:
                return new t0(((Map) this.f8897o).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f8896n) {
            case 2:
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    Map map = (Map) this.f8897o;
                    for (Map.Entry entry : map.entrySet()) {
                        if (m4.d.y(obj, entry.getValue())) {
                            map.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f8896n) {
            case 2:
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = (Map) this.f8897o;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f8896n) {
            case 2:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    Map map = (Map) this.f8897o;
                    for (Map.Entry entry : map.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return map.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f8896n) {
            case 0:
                return ((a0) ((AbstractC0612p) this.f8897o)).f8838r;
            case 1:
                return ((C0619w) this.f8897o).size();
            default:
                return ((Map) this.f8897o).size();
        }
    }

    public C0611o(Map map) {
        this.f8896n = 2;
        map.getClass();
        this.f8897o = map;
    }
}
