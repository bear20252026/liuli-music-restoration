package X;

import N.C0346d;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p3.AbstractC1287A;

/* loaded from: classes.dex */
public final class F implements List, D3.c {

    /* renamed from: n, reason: collision with root package name */
    public final s f7690n;

    /* renamed from: o, reason: collision with root package name */
    public final int f7691o;

    /* renamed from: p, reason: collision with root package name */
    public int f7692p;

    /* renamed from: q, reason: collision with root package name */
    public int f7693q;

    public F(s sVar, int i5, int i6) {
        this.f7690n = sVar;
        this.f7691o = i5;
        this.f7692p = sVar.h();
        this.f7693q = i6 - i5;
    }

    public final void a() {
        if (this.f7690n.h() != this.f7692p) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i5 = this.f7691o + this.f7693q;
        s sVar = this.f7690n;
        sVar.add(i5, obj);
        this.f7693q++;
        this.f7692p = sVar.h();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f7693q, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i5;
        R.c cVar;
        AbstractC0472g k5;
        boolean z4;
        if (this.f7693q > 0) {
            a();
            s sVar = this.f7690n;
            int i6 = this.f7691o;
            int i7 = this.f7693q + i6;
            sVar.getClass();
            do {
                Object obj = t.f7768a;
                synchronized (obj) {
                    q qVar = sVar.f7767n;
                    C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                    q qVar2 = (q) n.i(qVar);
                    i5 = qVar2.f7762d;
                    cVar = qVar2.f7761c;
                }
                C3.l.c(cVar);
                R.g h5 = cVar.h();
                h5.subList(i6, i7).clear();
                R.c e5 = h5.e();
                if (C3.l.a(e5, cVar)) {
                    break;
                }
                q qVar3 = sVar.f7767n;
                C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                synchronized (n.f7749b) {
                    k5 = n.k();
                    q qVar4 = (q) n.w(qVar3, sVar, k5);
                    synchronized (obj) {
                        int i8 = qVar4.f7762d;
                        if (i8 == i5) {
                            qVar4.f7761c = e5;
                            qVar4.f7762d = i8 + 1;
                            z4 = true;
                            qVar4.f7763e++;
                        } else {
                            z4 = false;
                        }
                    }
                }
                n.n(k5, sVar);
            } while (!z4);
            this.f7693q = 0;
            this.f7692p = this.f7690n.h();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        a();
        t.a(i5, this.f7693q);
        return this.f7690n.get(this.f7691o + i5);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i5 = this.f7693q;
        int i6 = this.f7691o;
        Iterator it = m4.d.S(i6, i5 + i6).iterator();
        while (it.hasNext()) {
            int a5 = ((AbstractC1287A) it).a();
            if (C3.l.a(obj, this.f7690n.get(a5))) {
                return a5 - i6;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f7693q == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i5 = this.f7693q;
        int i6 = this.f7691o;
        for (int i7 = (i5 + i6) - 1; i7 >= i6; i7--) {
            if (C3.l.a(obj, this.f7690n.get(i7))) {
                return i7 - i6;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z4 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z4) {
                    z4 = true;
                }
            }
            return z4;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i5;
        R.c cVar;
        AbstractC0472g k5;
        boolean z4;
        a();
        s sVar = this.f7690n;
        int i6 = this.f7691o;
        int i7 = this.f7693q + i6;
        int size = sVar.size();
        do {
            Object obj = t.f7768a;
            synchronized (obj) {
                q qVar = sVar.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i5 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            R.g h5 = cVar.h();
            h5.subList(i6, i7).retainAll(collection);
            R.c e5 = h5.e();
            if (C3.l.a(e5, cVar)) {
                break;
            }
            q qVar3 = sVar.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, sVar, k5);
                synchronized (obj) {
                    int i8 = qVar4.f7762d;
                    if (i8 == i5) {
                        qVar4.f7761c = e5;
                        qVar4.f7762d = i8 + 1;
                        qVar4.f7763e++;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, sVar);
        } while (!z4);
        int size2 = size - sVar.size();
        if (size2 > 0) {
            this.f7692p = this.f7690n.h();
            this.f7693q -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        t.a(i5, this.f7693q);
        a();
        int i6 = i5 + this.f7691o;
        s sVar = this.f7690n;
        Object obj2 = sVar.set(i6, obj);
        this.f7692p = sVar.h();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f7693q;
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        if (!(i5 >= 0 && i5 <= i6 && i6 <= this.f7693q)) {
            C0346d.a0("fromIndex or toIndex are out of bounds");
            throw null;
        }
        a();
        int i7 = this.f7691o;
        return new F(this.f7690n, i5 + i7, i6 + i7);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [C3.u, java.lang.Object] */
    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        a();
        ?? obj = new Object();
        obj.f1299n = i5 - 1;
        return new E((C3.u) obj, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return C3.k.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        a();
        int i6 = i5 + this.f7691o;
        s sVar = this.f7690n;
        boolean addAll = sVar.addAll(i6, collection);
        if (addAll) {
            this.f7693q = collection.size() + this.f7693q;
            this.f7692p = sVar.h();
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        a();
        int i6 = this.f7691o + i5;
        s sVar = this.f7690n;
        Object remove = sVar.remove(i6);
        this.f7693q--;
        this.f7692p = sVar.h();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        a();
        int i6 = this.f7691o + i5;
        s sVar = this.f7690n;
        sVar.add(i6, obj);
        this.f7693q++;
        this.f7692p = sVar.h();
    }
}
