package P;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class c implements ListIterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final List f6363n;

    /* renamed from: o, reason: collision with root package name */
    public int f6364o;

    public c(int i5, List list) {
        this.f6363n = list;
        this.f6364o = i5;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f6363n.add(this.f6364o, obj);
        this.f6364o++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6364o < this.f6363n.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6364o > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i5 = this.f6364o;
        this.f6364o = i5 + 1;
        return this.f6363n.get(i5);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6364o;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i5 = this.f6364o - 1;
        this.f6364o = i5;
        return this.f6363n.get(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6364o - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i5 = this.f6364o - 1;
        this.f6364o = i5;
        this.f6363n.remove(i5);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f6363n.set(this.f6364o, obj);
    }
}
