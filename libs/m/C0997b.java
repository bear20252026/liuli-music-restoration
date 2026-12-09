package m;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: m.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0997b implements Set {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1000e f11556n;

    public C0997b(C1000e c1000e) {
        this.f11556n = c1000e;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f11556n.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11556n.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f11556n.k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C1000e c1000e = this.f11556n;
        int i5 = 0;
        for (int i6 = c1000e.f11544p - 1; i6 >= 0; i6--) {
            Object g5 = c1000e.g(i6);
            i5 += g5 == null ? 0 : g5.hashCode();
        }
        return i5;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f11556n.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0996a(this.f11556n, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C1000e c1000e = this.f11556n;
        int d5 = c1000e.d(obj);
        if (d5 < 0) {
            return false;
        }
        c1000e.h(d5);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f11556n.l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1000e c1000e = this.f11556n;
        int i5 = c1000e.f11544p;
        for (int i6 = i5 - 1; i6 >= 0; i6--) {
            if (!collection.contains(c1000e.g(i6))) {
                c1000e.h(i6);
            }
        }
        return i5 != c1000e.f11544p;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f11556n.f11544p;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C1000e c1000e = this.f11556n;
        int i5 = c1000e.f11544p;
        Object[] objArr = new Object[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1000e.g(i6);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1000e c1000e = this.f11556n;
        int i5 = c1000e.f11544p;
        if (objArr.length < i5) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1000e.g(i6);
        }
        if (objArr.length > i5) {
            objArr[i5] = null;
        }
        return objArr;
    }
}
