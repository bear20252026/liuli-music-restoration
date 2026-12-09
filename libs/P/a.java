package P;

import C3.k;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import m4.l;

/* loaded from: classes.dex */
public final class a implements List, D3.c {

    /* renamed from: n, reason: collision with root package name */
    public final d f6359n;

    public a(d dVar) {
        this.f6359n = dVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f6359n.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        d dVar = this.f6359n;
        return dVar.e(dVar.f6367p, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f6359n.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6359n.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        d dVar = this.f6359n;
        dVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!dVar.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        l.d(i5, this);
        return this.f6359n.f6365n[i5];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.f6359n.j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f6359n.k();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d dVar = this.f6359n;
        int i5 = dVar.f6367p;
        if (i5 > 0) {
            int i6 = i5 - 1;
            Object[] objArr = dVar.f6365n;
            while (!C3.l.a(obj, objArr[i6])) {
                i6--;
                if (i6 < 0) {
                }
            }
            return i6;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f6359n.m(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        d dVar = this.f6359n;
        dVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i5 = dVar.f6367p;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dVar.m(it.next());
        }
        return i5 != dVar.f6367p;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        d dVar = this.f6359n;
        int i5 = dVar.f6367p;
        for (int i6 = i5 - 1; -1 < i6; i6--) {
            if (!collection.contains(dVar.f6365n[i6])) {
                dVar.n(i6);
            }
        }
        return i5 != dVar.f6367p;
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        l.d(i5, this);
        Object[] objArr = this.f6359n.f6365n;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6359n.f6367p;
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        l.e(i5, i6, this);
        return new b(i5, i6, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        this.f6359n.a(i5, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        return new c(i5, this);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        l.d(i5, this);
        return this.f6359n.n(i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return k.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        return this.f6359n.e(i5, collection);
    }
}
