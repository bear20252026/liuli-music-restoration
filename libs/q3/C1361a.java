package q3;

import B1.s;
import C3.l;
import X.y;
import e3.g;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p3.AbstractC1299g;
import p3.AbstractC1304l;

/* renamed from: q3.a */
/* loaded from: classes.dex */
public final class C1361a extends AbstractC1299g implements RandomAccess, Serializable {

    /* renamed from: n */
    public Object[] f13969n;

    /* renamed from: o */
    public final int f13970o;

    /* renamed from: p */
    public int f13971p;

    /* renamed from: q */
    public final C1361a f13972q;

    /* renamed from: r */
    public final C1362b f13973r;

    public C1361a(Object[] objArr, int i5, int i6, C1361a c1361a, C1362b c1362b) {
        int i7;
        l.f(objArr, "backing");
        l.f(c1362b, "root");
        this.f13969n = objArr;
        this.f13970o = i5;
        this.f13971p = i6;
        this.f13972q = c1361a;
        this.f13973r = c1362b;
        i7 = ((AbstractList) c1362b).modCount;
        ((AbstractList) this).modCount = i7;
    }

    @Override // p3.AbstractC1299g
    public final int a() {
        i();
        return this.f13971p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        j();
        i();
        h(this.f13970o + this.f13971p, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        l.f(collection, "elements");
        j();
        i();
        int size = collection.size();
        g(this.f13970o + this.f13971p, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        j();
        i();
        l(this.f13970o, this.f13971p);
    }

    @Override // p3.AbstractC1299g
    public final Object d(int i5) {
        j();
        i();
        int i6 = this.f13971p;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
        }
        return k(this.f13970o + i5);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        i();
        if (obj != this) {
            if (obj instanceof List) {
                if (e3.f.k(this.f13969n, this.f13970o, this.f13971p, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void g(int i5, Collection collection, int i6) {
        ((AbstractList) this).modCount++;
        C1362b c1362b = this.f13973r;
        C1361a c1361a = this.f13972q;
        if (c1361a != null) {
            c1361a.g(i5, collection, i6);
        } else {
            C1362b c1362b2 = C1362b.f13974q;
            c1362b.g(i5, collection, i6);
        }
        this.f13969n = c1362b.f13975n;
        this.f13971p += i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        i();
        int i6 = this.f13971p;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
        }
        return this.f13969n[this.f13970o + i5];
    }

    public final void h(int i5, Object obj) {
        ((AbstractList) this).modCount++;
        C1362b c1362b = this.f13973r;
        C1361a c1361a = this.f13972q;
        if (c1361a != null) {
            c1361a.h(i5, obj);
        } else {
            C1362b c1362b2 = C1362b.f13974q;
            c1362b.h(i5, obj);
        }
        this.f13969n = c1362b.f13975n;
        this.f13971p++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        i();
        Object[] objArr = this.f13969n;
        int i5 = this.f13971p;
        int i6 = 1;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[this.f13970o + i7];
            i6 = (i6 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i6;
    }

    public final void i() {
        int i5;
        i5 = ((AbstractList) this.f13973r).modCount;
        if (i5 != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        i();
        for (int i5 = 0; i5 < this.f13971p; i5++) {
            if (l.a(this.f13969n[this.f13970o + i5], obj)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        i();
        return this.f13971p == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.f13973r.f13977p) {
            throw new UnsupportedOperationException();
        }
    }

    public final Object k(int i5) {
        Object k5;
        ((AbstractList) this).modCount++;
        C1361a c1361a = this.f13972q;
        if (c1361a != null) {
            k5 = c1361a.k(i5);
        } else {
            C1362b c1362b = C1362b.f13974q;
            k5 = this.f13973r.k(i5);
        }
        this.f13971p--;
        return k5;
    }

    public final void l(int i5, int i6) {
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        C1361a c1361a = this.f13972q;
        if (c1361a != null) {
            c1361a.l(i5, i6);
        } else {
            C1362b c1362b = C1362b.f13974q;
            this.f13973r.l(i5, i6);
        }
        this.f13971p -= i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        i();
        for (int i5 = this.f13971p - 1; i5 >= 0; i5--) {
            if (l.a(this.f13969n[this.f13970o + i5], obj)) {
                return i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final int m(int i5, int i6, Collection collection, boolean z4) {
        int m2;
        C1361a c1361a = this.f13972q;
        if (c1361a != null) {
            m2 = c1361a.m(i5, i6, collection, z4);
        } else {
            C1362b c1362b = C1362b.f13974q;
            m2 = this.f13973r.m(i5, i6, collection, z4);
        }
        if (m2 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f13971p -= m2;
        return m2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        j();
        i();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            d(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        l.f(collection, "elements");
        j();
        i();
        return m(this.f13970o, this.f13971p, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        l.f(collection, "elements");
        j();
        i();
        return m(this.f13970o, this.f13971p, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        j();
        i();
        int i6 = this.f13971p;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
        }
        Object[] objArr = this.f13969n;
        int i7 = this.f13970o;
        Object obj2 = objArr[i7 + i5];
        objArr[i7 + i5] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i5, int i6) {
        g.v(i5, i6, this.f13971p);
        return new C1361a(this.f13969n, this.f13970o + i5, i6 - i5, this, this.f13973r);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        l.f(objArr, "array");
        i();
        int length = objArr.length;
        int i5 = this.f13971p;
        int i6 = this.f13970o;
        if (length < i5) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f13969n, i6, i5 + i6, objArr.getClass());
            l.e(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        AbstractC1304l.I(0, i6, i5 + i6, this.f13969n, objArr);
        e4.l.O(this.f13971p, objArr);
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        i();
        return e3.f.l(this.f13969n, this.f13970o, this.f13971p, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        i();
        int i6 = this.f13971p;
        if (i5 >= 0 && i5 <= i6) {
            return new y(this, i5);
        }
        throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        j();
        i();
        int i6 = this.f13971p;
        if (i5 >= 0 && i5 <= i6) {
            h(this.f13970o + i5, obj);
            return;
        }
        throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection collection) {
        l.f(collection, "elements");
        j();
        i();
        int i6 = this.f13971p;
        if (i5 >= 0 && i5 <= i6) {
            int size = collection.size();
            g(this.f13970o + i5, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(s.e(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        i();
        Object[] objArr = this.f13969n;
        int i5 = this.f13971p;
        int i6 = this.f13970o;
        return AbstractC1304l.N(objArr, i6, i5 + i6);
    }
}
