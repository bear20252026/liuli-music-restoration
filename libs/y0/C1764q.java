package y0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* renamed from: y0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1764q implements List, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final int f17189n;

    /* renamed from: o, reason: collision with root package name */
    public final int f17190o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r f17191p;

    public C1764q(r rVar, int i5, int i6) {
        this.f17191p = rVar;
        this.f17189n = i5;
        this.f17190o = i6;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i5, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof Z.n) && indexOf((Z.n) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((Z.n) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        Object obj = this.f17191p.f17195n[i5 + this.f17189n];
        C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (Z.n) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Z.n)) {
            return -1;
        }
        Z.n nVar = (Z.n) obj;
        int i5 = this.f17189n;
        int i6 = this.f17190o;
        if (i5 > i6) {
            return -1;
        }
        int i7 = i5;
        while (!C3.l.a(this.f17191p.f17195n[i7], nVar)) {
            if (i7 == i6) {
                return -1;
            }
            i7++;
        }
        return i7 - i5;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i5 = this.f17189n;
        return new X.y(this.f17191p, i5, i5, this.f17190o);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Z.n)) {
            return -1;
        }
        Z.n nVar = (Z.n) obj;
        int i5 = this.f17190o;
        int i6 = this.f17189n;
        if (i6 > i5) {
            return -1;
        }
        while (!C3.l.a(this.f17191p.f17195n[i5], nVar)) {
            if (i5 == i6) {
                return -1;
            }
            i5--;
        }
        return i5 - i6;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i5 = this.f17189n;
        return new X.y(this.f17191p, i5, i5, this.f17190o);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i5) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i5, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f17190o - this.f17189n;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        int i7 = this.f17189n;
        return new C1764q(this.f17191p, i5 + i7, i7 + i6);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        int i6 = this.f17189n;
        int i7 = this.f17190o;
        return new X.y(this.f17191p, i5 + i6, i6, i7);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return C3.k.b(this, objArr);
    }
}
