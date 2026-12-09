package c3;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: c3.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0582K extends AbstractC0577F implements List, RandomAccess {

    /* renamed from: o, reason: collision with root package name */
    public static final C0580I f8806o = new C0580I(f0.f8859r, 0);

    public static f0 i(int i5, Object[] objArr) {
        return i5 == 0 ? f0.f8859r : new f0(i5, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c3.H, c3.E] */
    public static C0579H j() {
        return new AbstractC0576E(4);
    }

    public static AbstractC0582K k(Collection collection) {
        if (!(collection instanceof AbstractC0577F)) {
            Object[] array = collection.toArray();
            AbstractC0614r.d(array.length, array);
            return i(array.length, array);
        }
        AbstractC0582K a5 = ((AbstractC0577F) collection).a();
        if (!a5.g()) {
            return a5;
        }
        Object[] array2 = a5.toArray(AbstractC0577F.f8797n);
        return i(array2.length, array2);
    }

    public static f0 l(Object[] objArr) {
        if (objArr.length == 0) {
            return f0.f8859r;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        AbstractC0614r.d(objArr2.length, objArr2);
        return i(objArr2.length, objArr2);
    }

    public static f0 n() {
        return f0.f8859r;
    }

    public static f0 o(Long l5, Long l6, Long l7, Long l8, Long l9) {
        Object[] objArr = {l5, l6, l7, l8, l9};
        AbstractC0614r.d(5, objArr);
        return i(5, objArr);
    }

    public static f0 p(Object obj) {
        Object[] objArr = {obj};
        AbstractC0614r.d(1, objArr);
        return i(1, objArr);
    }

    public static f0 q(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        AbstractC0614r.d(2, objArr);
        return i(2, objArr);
    }

    public static f0 r(d0 d0Var, AbstractCollection abstractCollection) {
        d0Var.getClass();
        if (!(abstractCollection instanceof Collection)) {
            abstractCollection = AbstractC0614r.q(abstractCollection.iterator());
        }
        Object[] array = abstractCollection.toArray();
        AbstractC0614r.d(array.length, array);
        Arrays.sort(array, d0Var);
        return i(array.length, array);
    }

    @Override // c3.AbstractC0577F
    public final AbstractC0582K a() {
        return this;
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // c3.AbstractC0577F
    public int c(int i5, Object[] objArr) {
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            objArr[i5 + i6] = get(i6);
        }
        return i5 + size;
    }

    @Override // c3.AbstractC0577F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i5 = 0; i5 < size; i5++) {
                        if (m4.d.y(get(i5), list.get(i5))) {
                        }
                    }
                    return true;
                }
                Iterator it = iterator();
                Iterator it2 = list.iterator();
                while (it.hasNext()) {
                    if (it2.hasNext() && m4.d.y(it.next(), it2.next())) {
                    }
                }
                return !it2.hasNext();
            }
        }
        return false;
    }

    @Override // c3.AbstractC0577F
    /* renamed from: h */
    public final u0 iterator() {
        return listIterator(0);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i5 = 1;
        for (int i6 = 0; i6 < size; i6++) {
            i5 = ~(~(get(i6).hashCode() + (i5 * 31)));
        }
        return i5;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (obj.equals(get(i5))) {
                return i5;
            }
        }
        return -1;
    }

    @Override // c3.AbstractC0577F, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final C0580I listIterator(int i5) {
        m4.l.n(i5, size());
        return isEmpty() ? f8806o : new C0580I(this, i5);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public AbstractC0582K subList(int i5, int i6) {
        m4.l.o(i5, i6, size());
        int i7 = i6 - i5;
        return i7 == size() ? this : i7 == 0 ? f0.f8859r : new C0581J(this, i5, i7);
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
