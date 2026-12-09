package S;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import q3.C1363c;
import q3.C1365e;

/* loaded from: classes.dex */
public final class j extends AbstractCollection implements Collection, D3.b {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f7043n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final Object f7044o;

    public j(e eVar) {
        this.f7044o = eVar;
    }

    public final int a() {
        switch (this.f7043n) {
            case 0:
                e eVar = (e) this.f7044o;
                eVar.getClass();
                return eVar.f7034s;
            default:
                return ((C1365e) this.f7044o).f13990v;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f7043n) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.f7043n) {
            case 1:
                C3.l.f(collection, "elements");
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f7043n) {
            case 0:
                ((e) this.f7044o).clear();
                return;
            default:
                ((C1365e) this.f7044o).clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.f7043n) {
            case 0:
                return ((e) this.f7044o).containsValue(obj);
            default:
                return ((C1365e) this.f7044o).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f7043n) {
            case 1:
                return ((C1365e) this.f7044o).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f7043n) {
            case 0:
                o[] oVarArr = new o[8];
                for (int i5 = 0; i5 < 8; i5++) {
                    oVarArr[i5] = new p(2);
                }
                return new f((e) this.f7044o, oVarArr);
            default:
                C1365e c1365e = (C1365e) this.f7044o;
                c1365e.getClass();
                return new C1363c(c1365e, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f7043n) {
            case 1:
                C1365e c1365e = (C1365e) this.f7044o;
                c1365e.b();
                int j5 = c1365e.j(obj);
                if (j5 < 0) {
                    return false;
                }
                c1365e.m(j5);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f7043n) {
            case 1:
                C3.l.f(collection, "elements");
                ((C1365e) this.f7044o).b();
                return super.removeAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f7043n) {
            case 1:
                C3.l.f(collection, "elements");
                ((C1365e) this.f7044o).b();
                return super.retainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return a();
    }

    public j(C1365e c1365e) {
        C3.l.f(c1365e, "backing");
        this.f7044o = c1365e;
    }
}
