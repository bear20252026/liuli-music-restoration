package X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p3.AbstractC1298f;

/* loaded from: classes.dex */
public final class v implements B, Map, D3.e {

    /* renamed from: n, reason: collision with root package name */
    public u f7772n;

    /* renamed from: o, reason: collision with root package name */
    public final o f7773o;

    /* renamed from: p, reason: collision with root package name */
    public final o f7774p;

    /* renamed from: q, reason: collision with root package name */
    public final o f7775q;

    public v() {
        S.c cVar = S.c.f7023p;
        u uVar = new u(cVar);
        if (n.f7748a.H() != null) {
            u uVar2 = new u(cVar);
            uVar2.f7685a = 1;
            uVar.f7686b = uVar2;
        }
        this.f7772n = uVar;
        this.f7773o = new o(this, 0);
        this.f7774p = new o(this, 1);
        this.f7775q = new o(this, 2);
    }

    @Override // X.B
    public final D a() {
        return this.f7772n;
    }

    public final u b() {
        u uVar = this.f7772n;
        C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (u) n.t(uVar, this);
    }

    @Override // java.util.Map
    public final void clear() {
        AbstractC0472g k5;
        u uVar = this.f7772n;
        C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        u uVar2 = (u) n.i(uVar);
        S.c cVar = S.c.f7023p;
        if (cVar != uVar2.f7770c) {
            u uVar3 = this.f7772n;
            C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (n.f7749b) {
                k5 = n.k();
                u uVar4 = (u) n.w(uVar3, this, k5);
                synchronized (t.f7769b) {
                    uVar4.f7770c = cVar;
                    uVar4.f7771d++;
                }
            }
            n.n(k5, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return b().f7770c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return b().f7770c.containsValue(obj);
    }

    @Override // X.B
    public final void e(D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.f7772n = (u) d5;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f7773o;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return b().f7770c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((AbstractC1298f) b().f7770c).isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f7774p;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        Q.e eVar;
        int i5;
        Object put;
        AbstractC0472g k5;
        boolean z4;
        do {
            Object obj3 = t.f7769b;
            synchronized (obj3) {
                u uVar = this.f7772n;
                C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) n.i(uVar);
                eVar = uVar2.f7770c;
                i5 = uVar2.f7771d;
            }
            C3.l.c(eVar);
            S.e eVar2 = (S.e) eVar.f();
            put = eVar2.put(obj, obj2);
            Q.e c5 = eVar2.c();
            if (C3.l.a(c5, eVar)) {
                break;
            }
            u uVar3 = this.f7772n;
            C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (n.f7749b) {
                k5 = n.k();
                u uVar4 = (u) n.w(uVar3, this, k5);
                synchronized (obj3) {
                    int i6 = uVar4.f7771d;
                    if (i6 == i5) {
                        uVar4.f7770c = c5;
                        uVar4.f7771d = i6 + 1;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return put;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        Q.e eVar;
        int i5;
        AbstractC0472g k5;
        boolean z4;
        do {
            Object obj = t.f7769b;
            synchronized (obj) {
                u uVar = this.f7772n;
                C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) n.i(uVar);
                eVar = uVar2.f7770c;
                i5 = uVar2.f7771d;
            }
            C3.l.c(eVar);
            S.e eVar2 = (S.e) eVar.f();
            eVar2.putAll(map);
            Q.e c5 = eVar2.c();
            if (C3.l.a(c5, eVar)) {
                return;
            }
            u uVar3 = this.f7772n;
            C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (n.f7749b) {
                k5 = n.k();
                u uVar4 = (u) n.w(uVar3, this, k5);
                synchronized (obj) {
                    int i6 = uVar4.f7771d;
                    if (i6 == i5) {
                        uVar4.f7770c = c5;
                        uVar4.f7771d = i6 + 1;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        Q.e eVar;
        int i5;
        Object remove;
        AbstractC0472g k5;
        boolean z4;
        do {
            Object obj2 = t.f7769b;
            synchronized (obj2) {
                u uVar = this.f7772n;
                C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                u uVar2 = (u) n.i(uVar);
                eVar = uVar2.f7770c;
                i5 = uVar2.f7771d;
            }
            C3.l.c(eVar);
            Q.d f5 = eVar.f();
            remove = f5.remove(obj);
            Q.e c5 = f5.c();
            if (C3.l.a(c5, eVar)) {
                break;
            }
            u uVar3 = this.f7772n;
            C3.l.d(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            synchronized (n.f7749b) {
                k5 = n.k();
                u uVar4 = (u) n.w(uVar3, this, k5);
                synchronized (obj2) {
                    int i6 = uVar4.f7771d;
                    if (i6 == i5) {
                        uVar4.f7770c = c5;
                        uVar4.f7771d = i6 + 1;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            n.n(k5, this);
        } while (!z4);
        return remove;
    }

    @Override // java.util.Map
    public final int size() {
        AbstractC1298f abstractC1298f = (AbstractC1298f) b().f7770c;
        abstractC1298f.getClass();
        return ((S.c) abstractC1298f).f7025o;
    }

    public final String toString() {
        u uVar = this.f7772n;
        C3.l.d(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((u) n.i(uVar)).f7770c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f7775q;
    }
}
