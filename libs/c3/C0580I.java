package c3;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: c3.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0580I extends u0 implements ListIterator {

    /* renamed from: n, reason: collision with root package name */
    public final int f8800n;

    /* renamed from: o, reason: collision with root package name */
    public int f8801o;

    /* renamed from: p, reason: collision with root package name */
    public final AbstractC0582K f8802p;

    public C0580I(AbstractC0582K abstractC0582K, int i5) {
        int size = abstractC0582K.size();
        m4.l.n(i5, size);
        this.f8800n = size;
        this.f8801o = i5;
        this.f8802p = abstractC0582K;
    }

    public final Object a(int i5) {
        return this.f8802p.get(i5);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f8801o < this.f8800n;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f8801o > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f8801o;
        this.f8801o = i5 + 1;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f8801o;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f8801o - 1;
        this.f8801o = i5;
        return a(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f8801o - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
