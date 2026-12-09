package R;

import java.util.ListIterator;

/* loaded from: classes.dex */
public abstract class a implements ListIterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public int f6890n;

    /* renamed from: o, reason: collision with root package name */
    public int f6891o;

    public a(int i5, int i6) {
        this.f6890n = i5;
        this.f6891o = i6;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6890n < this.f6891o;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6890n > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6890n;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6890n - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
