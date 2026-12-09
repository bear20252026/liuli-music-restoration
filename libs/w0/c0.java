package w0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

/* loaded from: classes.dex */
public final class c0 implements Collection, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final Set f16059n = new LinkedHashSet();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.f16059n.add(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f16059n.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f16059n.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f16059n.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f16059n.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f16059n.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.f16059n.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f16059n.remove(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.f16059n.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f16059n.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return C3.k.b(this, objArr);
    }
}
