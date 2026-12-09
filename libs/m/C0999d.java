package m;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: m.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0999d implements Collection {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1000e f11561n;

    public C0999d(C1000e c1000e) {
        this.f11561n = c1000e;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f11561n.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11561n.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f11561n.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0996a(this.f11561n, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C1000e c1000e = this.f11561n;
        int a5 = c1000e.a(obj);
        if (a5 < 0) {
            return false;
        }
        c1000e.h(a5);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C1000e c1000e = this.f11561n;
        int i5 = c1000e.f11544p;
        int i6 = 0;
        boolean z4 = false;
        while (i6 < i5) {
            if (collection.contains(c1000e.j(i6))) {
                c1000e.h(i6);
                i6--;
                i5--;
                z4 = true;
            }
            i6++;
        }
        return z4;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1000e c1000e = this.f11561n;
        int i5 = c1000e.f11544p;
        int i6 = 0;
        boolean z4 = false;
        while (i6 < i5) {
            if (!collection.contains(c1000e.j(i6))) {
                c1000e.h(i6);
                i6--;
                i5--;
                z4 = true;
            }
            i6++;
        }
        return z4;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f11561n.f11544p;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C1000e c1000e = this.f11561n;
        int i5 = c1000e.f11544p;
        Object[] objArr = new Object[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1000e.j(i6);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1000e c1000e = this.f11561n;
        int i5 = c1000e.f11544p;
        if (objArr.length < i5) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = c1000e.j(i6);
        }
        if (objArr.length > i5) {
            objArr[i5] = null;
        }
        return objArr;
    }
}
