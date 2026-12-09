package c3;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: c3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0607k extends AbstractCollection {

    /* renamed from: n, reason: collision with root package name */
    public final Object f8876n;

    /* renamed from: o, reason: collision with root package name */
    public Collection f8877o;

    /* renamed from: p, reason: collision with root package name */
    public final AbstractC0607k f8878p;

    /* renamed from: q, reason: collision with root package name */
    public final Collection f8879q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ a0 f8880r;

    public AbstractC0607k(a0 a0Var, Object obj, Collection collection, AbstractC0607k abstractC0607k) {
        this.f8880r = a0Var;
        this.f8876n = obj;
        this.f8877o = collection;
        this.f8878p = abstractC0607k;
        this.f8879q = abstractC0607k == null ? null : abstractC0607k.f8877o;
    }

    public final void a() {
        AbstractC0607k abstractC0607k = this.f8878p;
        if (abstractC0607k != null) {
            abstractC0607k.a();
        } else {
            this.f8880r.f8837q.put(this.f8876n, this.f8877o);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        c();
        boolean isEmpty = this.f8877o.isEmpty();
        boolean add = this.f8877o.add(obj);
        if (add) {
            this.f8880r.f8838r++;
            if (isEmpty) {
                a();
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.f8877o.addAll(collection);
        if (addAll) {
            this.f8880r.f8838r += this.f8877o.size() - size;
            if (size == 0) {
                a();
            }
        }
        return addAll;
    }

    public final void c() {
        Collection collection;
        AbstractC0607k abstractC0607k = this.f8878p;
        if (abstractC0607k != null) {
            abstractC0607k.c();
            if (abstractC0607k.f8877o != this.f8879q) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.f8877o.isEmpty() || (collection = (Collection) this.f8880r.f8837q.get(this.f8876n)) == null) {
                return;
            }
            this.f8877o = collection;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f8877o.clear();
        this.f8880r.f8838r -= size;
        d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        c();
        return this.f8877o.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        c();
        return this.f8877o.containsAll(collection);
    }

    public final void d() {
        AbstractC0607k abstractC0607k = this.f8878p;
        if (abstractC0607k != null) {
            abstractC0607k.d();
        } else if (this.f8877o.isEmpty()) {
            this.f8880r.f8837q.remove(this.f8876n);
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        c();
        return this.f8877o.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        c();
        return this.f8877o.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        c();
        return new C0599c(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        c();
        boolean remove = this.f8877o.remove(obj);
        if (remove) {
            a0 a0Var = this.f8880r;
            a0Var.f8838r--;
            d();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.f8877o.removeAll(collection);
        if (removeAll) {
            this.f8880r.f8838r += this.f8877o.size() - size;
            d();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.f8877o.retainAll(collection);
        if (retainAll) {
            this.f8880r.f8838r += this.f8877o.size() - size;
            d();
        }
        return retainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        c();
        return this.f8877o.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        c();
        return this.f8877o.toString();
    }
}
