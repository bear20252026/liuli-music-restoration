package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p3.AbstractC1288B;
import p3.AbstractC1298f;
import p3.AbstractC1306n;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final class o implements Set, D3.f {

    /* renamed from: n, reason: collision with root package name */
    public final v f7759n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f7760o;

    public o(v vVar, int i5) {
        this.f7760o = i5;
        this.f7759n = vVar;
    }

    private final boolean a(Collection collection) {
        Q.e eVar;
        int i5;
        boolean z4;
        AbstractC0472g k5;
        Collection<Map.Entry> collection2 = collection;
        int F4 = AbstractC1288B.F(AbstractC1308p.c0(collection2, 10));
        if (F4 < 16) {
            F4 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(F4);
        for (Map.Entry entry : collection2) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        v vVar = this.f7759n;
        boolean z5 = false;
        do {
            synchronized (t.f7769b) {
                u uVar = vVar.f7772n;
                C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) n.i(uVar);
                eVar = uVar2.f7770c;
                i5 = uVar2.f7771d;
            }
            C3.l.c(eVar);
            Q.d f5 = eVar.f();
            Iterator it = vVar.f7773o.iterator();
            while (true) {
                z4 = true;
                if (!((A) it).hasNext()) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) ((A) it).next();
                if (!linkedHashMap.containsKey(entry2.getKey()) || !C3.l.a(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                    f5.remove(entry2.getKey());
                    z5 = true;
                }
            }
            Q.e c5 = f5.c();
            if (C3.l.a(c5, eVar)) {
                break;
            }
            u uVar3 = vVar.f7772n;
            C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (n.f7749b) {
                k5 = n.k();
                u uVar4 = (u) n.w(uVar3, vVar, k5);
                synchronized (t.f7769b) {
                    int i6 = uVar4.f7771d;
                    if (i6 == i5) {
                        uVar4.f7770c = c5;
                        uVar4.f7771d = i6 + 1;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, vVar);
        } while (!z4);
        return z5;
    }

    private final boolean d(Collection collection) {
        Q.e eVar;
        int i5;
        boolean z4;
        AbstractC0472g k5;
        Set J02 = AbstractC1306n.J0(collection);
        v vVar = this.f7759n;
        boolean z5 = false;
        do {
            synchronized (t.f7769b) {
                u uVar = vVar.f7772n;
                C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) n.i(uVar);
                eVar = uVar2.f7770c;
                i5 = uVar2.f7771d;
            }
            C3.l.c(eVar);
            Q.d f5 = eVar.f();
            Iterator it = vVar.f7773o.iterator();
            while (true) {
                z4 = true;
                if (!((A) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((A) it).next();
                if (!J02.contains(entry.getKey())) {
                    f5.remove(entry.getKey());
                    z5 = true;
                }
            }
            Q.e c5 = f5.c();
            if (C3.l.a(c5, eVar)) {
                break;
            }
            u uVar3 = vVar.f7772n;
            C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (n.f7749b) {
                k5 = n.k();
                u uVar4 = (u) n.w(uVar3, vVar, k5);
                synchronized (t.f7769b) {
                    int i6 = uVar4.f7771d;
                    if (i6 == i5) {
                        uVar4.f7770c = c5;
                        uVar4.f7771d = i6 + 1;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, vVar);
        } while (!z4);
        return z5;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f7760o) {
            case 0:
                t.g();
                throw null;
            case 1:
                t.g();
                throw null;
            default:
                t.g();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f7760o) {
            case 0:
                t.g();
                throw null;
            case 1:
                t.g();
                throw null;
            default:
                t.g();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f7759n.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f7760o) {
            case 0:
                if (!(obj instanceof Map.Entry) || ((obj instanceof D3.a) && !(obj instanceof D3.d))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return C3.l.a(this.f7759n.get(entry.getKey()), entry.getValue());
            case 1:
                return this.f7759n.containsKey(obj);
            default:
                return this.f7759n.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f7760o) {
            case 0:
                Collection collection2 = collection;
                if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                    return true;
                }
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (!contains((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if ((collection3 instanceof Collection) && collection3.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection3.iterator();
                while (it2.hasNext()) {
                    if (!this.f7759n.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if ((collection4 instanceof Collection) && collection4.isEmpty()) {
                    return true;
                }
                Iterator it3 = collection4.iterator();
                while (it3.hasNext()) {
                    if (!this.f7759n.containsValue(it3.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f7759n.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f7760o) {
            case 0:
                v vVar = this.f7759n;
                return new A(vVar, ((Q.c) ((AbstractC1298f) vVar.b().f7770c).entrySet()).iterator(), 0);
            case 1:
                v vVar2 = this.f7759n;
                return new A(vVar2, ((Q.c) ((AbstractC1298f) vVar2.b().f7770c).entrySet()).iterator(), 1);
            default:
                v vVar3 = this.f7759n;
                return new A(vVar3, ((Q.c) ((AbstractC1298f) vVar3.b().f7770c).entrySet()).iterator(), 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object obj2;
        switch (this.f7760o) {
            case 0:
                if ((obj instanceof Map.Entry) && (!(obj instanceof D3.a) || (obj instanceof D3.d))) {
                    return this.f7759n.remove(((Map.Entry) obj).getKey()) != null;
                }
                return false;
            case 1:
                return this.f7759n.remove(obj) != null;
            default:
                v vVar = this.f7759n;
                Iterator it = vVar.f7773o.iterator();
                while (true) {
                    if (((A) it).hasNext()) {
                        obj2 = ((A) it).next();
                        if (C3.l.a(((Map.Entry) obj2).getValue(), obj)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Map.Entry entry = (Map.Entry) obj2;
                if (entry == null) {
                    return false;
                }
                vVar.remove(entry.getKey());
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Q.e eVar;
        int i5;
        boolean z4;
        AbstractC0472g k5;
        switch (this.f7760o) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z5 = false;
                    while (it.hasNext()) {
                        if (this.f7759n.remove(((Map.Entry) it.next()).getKey()) != null || z5) {
                            z5 = true;
                        }
                    }
                    return z5;
                    break;
                }
                break;
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z6 = false;
                    while (it2.hasNext()) {
                        if (this.f7759n.remove(it2.next()) != null || z6) {
                            z6 = true;
                        }
                    }
                    return z6;
                    break;
                }
                break;
            default:
                Set J02 = AbstractC1306n.J0(collection);
                v vVar = this.f7759n;
                boolean z7 = false;
                do {
                    synchronized (t.f7769b) {
                        u uVar = vVar.f7772n;
                        C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        u uVar2 = (u) n.i(uVar);
                        eVar = uVar2.f7770c;
                        i5 = uVar2.f7771d;
                    }
                    C3.l.c(eVar);
                    Q.d f5 = eVar.f();
                    Iterator it3 = vVar.f7773o.iterator();
                    while (true) {
                        z4 = true;
                        if (!((A) it3).hasNext()) {
                            Q.e c5 = f5.c();
                            if (!C3.l.a(c5, eVar)) {
                                u uVar3 = vVar.f7772n;
                                C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (n.f7749b) {
                                    k5 = n.k();
                                    u uVar4 = (u) n.w(uVar3, vVar, k5);
                                    synchronized (t.f7769b) {
                                        int i6 = uVar4.f7771d;
                                        if (i6 == i5) {
                                            uVar4.f7770c = c5;
                                            uVar4.f7771d = i6 + 1;
                                        } else {
                                            z4 = false;
                                        }
                                    }
                                }
                                n.n(k5, vVar);
                            }
                            return z7;
                        }
                        Map.Entry entry = (Map.Entry) ((A) it3).next();
                        if (J02.contains(entry.getValue())) {
                            f5.remove(entry.getKey());
                            z7 = true;
                        }
                    }
                } while (!z4);
                return z7;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        Q.e eVar;
        int i5;
        boolean z4;
        AbstractC0472g k5;
        switch (this.f7760o) {
            case 0:
                return a(collection);
            case 1:
                return d(collection);
            default:
                Set J02 = AbstractC1306n.J0(collection);
                v vVar = this.f7759n;
                boolean z5 = false;
                do {
                    synchronized (t.f7769b) {
                        u uVar = vVar.f7772n;
                        C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                        u uVar2 = (u) n.i(uVar);
                        eVar = uVar2.f7770c;
                        i5 = uVar2.f7771d;
                    }
                    C3.l.c(eVar);
                    Q.d f5 = eVar.f();
                    Iterator it = vVar.f7773o.iterator();
                    while (true) {
                        z4 = true;
                        if (!((A) it).hasNext()) {
                            Q.e c5 = f5.c();
                            if (!C3.l.a(c5, eVar)) {
                                u uVar3 = vVar.f7772n;
                                C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                                synchronized (n.f7749b) {
                                    k5 = n.k();
                                    u uVar4 = (u) n.w(uVar3, vVar, k5);
                                    synchronized (t.f7769b) {
                                        int i6 = uVar4.f7771d;
                                        if (i6 == i5) {
                                            uVar4.f7770c = c5;
                                            uVar4.f7771d = i6 + 1;
                                        } else {
                                            z4 = false;
                                        }
                                    }
                                }
                                n.n(k5, vVar);
                            }
                            return z5;
                        }
                        Map.Entry entry = (Map.Entry) ((A) it).next();
                        if (!J02.contains(entry.getValue())) {
                            f5.remove(entry.getKey());
                            z5 = true;
                        }
                    }
                } while (!z4);
                return z5;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f7759n.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return C3.k.b(this, objArr);
    }
}
