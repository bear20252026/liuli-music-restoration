package X;

import N.C0346d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class s implements B, List, RandomAccess, D3.c {

    /* renamed from: n, reason: collision with root package name */
    public q f7767n;

    public s() {
        R.j jVar = R.j.f6915o;
        q qVar = new q(jVar);
        if (n.f7748a.H() != null) {
            q qVar2 = new q(jVar);
            qVar2.f7685a = 1;
            qVar.f7686b = qVar2;
        }
        this.f7767n = qVar;
    }

    @Override // X.B
    public final D a() {
        return this.f7767n;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i5;
        R.c cVar;
        boolean z4;
        AbstractC0472g k5;
        do {
            Object obj2 = t.f7768a;
            synchronized (obj2) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i5 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            R.c e5 = cVar.e(obj);
            z4 = false;
            if (e5.equals(cVar)) {
                return false;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj2) {
                    int i6 = qVar4.f7762d;
                    if (i6 == i5) {
                        qVar4.f7761c = e5;
                        qVar4.f7763e++;
                        qVar4.f7762d = i6 + 1;
                        z4 = true;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i5, Collection collection) {
        return i(new r(i5, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        AbstractC0472g k5;
        q qVar = this.f7767n;
        C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (n.f7749b) {
            k5 = n.k();
            q qVar2 = (q) n.w(qVar, this, k5);
            synchronized (t.f7768a) {
                qVar2.f7761c = R.j.f6915o;
                qVar2.f7762d++;
                qVar2.f7763e++;
            }
        }
        n.n(k5, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return g().f7761c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return g().f7761c.containsAll(collection);
    }

    @Override // X.B
    public final void e(D d5) {
        d5.f7686b = this.f7767n;
        this.f7767n = (q) d5;
    }

    public final q g() {
        q qVar = this.f7767n;
        C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (q) n.t(qVar, this);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        return g().f7761c.get(i5);
    }

    public final int h() {
        q qVar = this.f7767n;
        C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((q) n.i(qVar)).f7763e;
    }

    public final boolean i(B3.c cVar) {
        int i5;
        R.c cVar2;
        Object invoke;
        AbstractC0472g k5;
        boolean z4;
        do {
            Object obj = t.f7768a;
            synchronized (obj) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i5 = qVar2.f7762d;
                cVar2 = qVar2.f7761c;
            }
            C3.l.c(cVar2);
            R.g h5 = cVar2.h();
            invoke = cVar.invoke(h5);
            R.c e5 = h5.e();
            if (C3.l.a(e5, cVar2)) {
                break;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj) {
                    int i6 = qVar4.f7762d;
                    if (i6 == i5) {
                        qVar4.f7761c = e5;
                        qVar4.f7762d = i6 + 1;
                        z4 = true;
                        qVar4.f7763e++;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return ((Boolean) invoke).booleanValue();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return g().f7761c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return g().f7761c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return g().f7761c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new y(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i5) {
        int i6;
        R.c cVar;
        AbstractC0472g k5;
        boolean z4;
        Object obj = get(i5);
        do {
            Object obj2 = t.f7768a;
            synchronized (obj2) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i6 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            R.c j5 = cVar.j(i5);
            if (C3.l.a(j5, cVar)) {
                break;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj2) {
                    int i7 = qVar4.f7762d;
                    if (i7 == i6) {
                        qVar4.f7761c = j5;
                        z4 = true;
                        qVar4.f7763e++;
                        qVar4.f7762d = i7 + 1;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i5;
        R.c cVar;
        boolean z4;
        AbstractC0472g k5;
        do {
            Object obj = t.f7768a;
            synchronized (obj) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i5 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            R.c i6 = cVar.i(new R.b(0, collection));
            z4 = false;
            if (C3.l.a(i6, cVar)) {
                return false;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj) {
                    int i7 = qVar4.f7762d;
                    if (i7 == i5) {
                        qVar4.f7761c = i6;
                        qVar4.f7763e++;
                        qVar4.f7762d = i7 + 1;
                        z4 = true;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return i(new R.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i5, Object obj) {
        int i6;
        R.c cVar;
        AbstractC0472g k5;
        boolean z4;
        Object obj2 = get(i5);
        do {
            Object obj3 = t.f7768a;
            synchronized (obj3) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i6 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            R.c k6 = cVar.k(i5, obj);
            if (k6.equals(cVar)) {
                break;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj3) {
                    int i7 = qVar4.f7762d;
                    if (i7 == i6) {
                        qVar4.f7761c = k6;
                        qVar4.f7762d = i7 + 1;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return g().f7761c.a();
    }

    @Override // java.util.List
    public final List subList(int i5, int i6) {
        if (i5 >= 0 && i5 <= i6 && i6 <= size()) {
            return new F(this, i5, i6);
        }
        C0346d.a0("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    public final String toString() {
        q qVar = this.f7767n;
        C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((q) n.i(qVar)).f7761c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i5;
        R.c cVar;
        boolean z4;
        AbstractC0472g k5;
        do {
            Object obj = t.f7768a;
            synchronized (obj) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i5 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            R.c g5 = cVar.g(collection);
            z4 = false;
            if (C3.l.a(g5, cVar)) {
                return false;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj) {
                    int i6 = qVar4.f7762d;
                    if (i6 == i5) {
                        qVar4.f7761c = g5;
                        qVar4.f7763e++;
                        qVar4.f7762d = i6 + 1;
                        z4 = true;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i5) {
        return new y(this, i5);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return C3.k.b(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        R.c cVar;
        AbstractC0472g k5;
        boolean z4;
        do {
            Object obj2 = t.f7768a;
            synchronized (obj2) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i6 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            R.c d5 = cVar.d(i5, obj);
            if (d5.equals(cVar)) {
                return;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj2) {
                    int i7 = qVar4.f7762d;
                    if (i7 == i6) {
                        qVar4.f7761c = d5;
                        z4 = true;
                        qVar4.f7763e++;
                        qVar4.f7762d = i7 + 1;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i5;
        R.c cVar;
        boolean z4;
        AbstractC0472g k5;
        do {
            Object obj2 = t.f7768a;
            synchronized (obj2) {
                q qVar = this.f7767n;
                C3.l.d(qVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                q qVar2 = (q) n.i(qVar);
                i5 = qVar2.f7762d;
                cVar = qVar2.f7761c;
            }
            C3.l.c(cVar);
            int indexOf = cVar.indexOf(obj);
            R.c j5 = indexOf != -1 ? cVar.j(indexOf) : cVar;
            z4 = false;
            if (C3.l.a(j5, cVar)) {
                return false;
            }
            q qVar3 = this.f7767n;
            C3.l.d(qVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (n.f7749b) {
                k5 = n.k();
                q qVar4 = (q) n.w(qVar3, this, k5);
                synchronized (obj2) {
                    int i6 = qVar4.f7762d;
                    if (i6 == i5) {
                        qVar4.f7761c = j5;
                        qVar4.f7763e++;
                        qVar4.f7762d = i6 + 1;
                        z4 = true;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return true;
    }
}
