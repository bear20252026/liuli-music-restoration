package m;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: m.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0991E implements Set, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C0987A f11540n;

    public AbstractC0991E(C0987A c0987a) {
        this.f11540n = c0987a;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f11540n.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C3.l.f(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f11540n.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f11540n.g();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f11540n.f11535d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C3.l.f(objArr, "array");
        return C3.k.b(this, objArr);
    }
}
