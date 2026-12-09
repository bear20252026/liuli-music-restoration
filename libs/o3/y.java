package o3;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class y implements Collection, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final short[] f13165n;

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        short s5 = ((x) obj).f13164n;
        short[] sArr = this.f13165n;
        int length = sArr.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            if (s5 == sArr[i5]) {
                break;
            }
            i5++;
        }
        return i5 >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        C3.l.f(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (obj instanceof x) {
                short s5 = ((x) obj).f13164n;
                short[] sArr = this.f13165n;
                int length = sArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        i5 = -1;
                        break;
                    }
                    if (s5 == sArr[i5]) {
                        break;
                    }
                    i5++;
                }
                if (i5 >= 0) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            return C3.l.a(this.f13165n, ((y) obj).f13165n);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return Arrays.hashCode(this.f13165n);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f13165n.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C3.b(5, this.f13165n);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f13165n.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C3.k.a(this);
    }

    public final String toString() {
        return "UShortArray(storage=" + Arrays.toString(this.f13165n) + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C3.l.f(objArr, "array");
        return C3.k.b(this, objArr);
    }
}
