package P;

import C3.k;
import C3.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class b implements List, D3.c {

    /* renamed from: n, reason: collision with root package name */
    public final List f6360n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6361o;

    /* renamed from: p, reason: collision with root package name */
    public int f6362p;

    public b(int i5, int i6, List list) {
        this.f6360n = list;
        this.f6361o = i5;
        this.f6362p = i6;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i5 = this.f6362p;
        this.f6362p = i5 + 1;
        this.f6360n.add(i5, obj);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        this.f6360n.addAll(i5 + this.f6361o, collection);
        this.f6362p = collection.size() + this.f6362p;
        return collection.size() > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i5 = this.f6362p - 1;
        int i6 = this.f6361o;
        if (i6 <= i5) {
            while (true) {
                this.f6360n.remove(i5);
                if (i5 == i6) {
                    break;
                } else {
                    i5--;
                }
            }
        }
        this.f6362p = i6;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i5 = this.f6362p;
        for (int i6 = this.f6361o; i6 < i5; i6++) {
            if (l.a(this.f6360n.get(i6), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        m4.l.d(i5, this);
        return this.f6360n.get(i5 + this.f6361o);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i5 = this.f6362p;
        int i6 = this.f6361o;
        for (int i7 = i6; i7 < i5; i7++) {
            if (l.a(this.f6360n.get(i7), obj)) {
                return i7 - i6;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f6362p == this.f6361o;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i5 = this.f6362p - 1;
        int i6 = this.f6361o;
        if (i6 > i5) {
            return -1;
        }
        while (!l.a(this.f6360n.get(i5), obj)) {
            if (i5 == i6) {
                return -1;
            }
            i5--;
        }
        return i5 - i6;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i5 = this.f6362p;
        for (int i6 = this.f6361o; i6 < i5; i6++) {
            List list = this.f6360n;
            if (l.a(list.get(i6), obj)) {
                list.remove(i6);
                this.f6362p--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i5 = this.f6362p;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i5 != this.f6362p;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i5 = this.f6362p;
        int i6 = i5 - 1;
        int i7 = this.f6361o;
        if (i7 <= i6) {
            while (true) {
                List list = this.f6360n;
                if (!collection.contains(list.get(i6))) {
                    list.remove(i6);
                    this.f6362p--;
                }
                if (i6 == i7) {
                    break;
                }
                i6--;
            }
        }
        return i5 != this.f6362p;
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        m4.l.d(i5, this);
        return this.f6360n.set(i5 + this.f6361o, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f6362p - this.f6361o;
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        m4.l.e(i5, i6, this);
        return new b(i5, i6, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return k.a(this);
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        this.f6360n.add(i5 + this.f6361o, obj);
        this.f6362p++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        return new c(i5, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return k.b(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f6360n.addAll(this.f6362p, collection);
        this.f6362p = collection.size() + this.f6362p;
        return collection.size() > 0;
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        m4.l.d(i5, this);
        this.f6362p--;
        return this.f6360n.remove(i5 + this.f6361o);
    }
}
