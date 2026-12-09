package p3;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: p3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1295c extends C3.b implements ListIterator {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ AbstractC1297e f13634q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1295c(AbstractC1297e abstractC1297e, int i5) {
        super(6, abstractC1297e);
        this.f13634q = abstractC1297e;
        int a5 = abstractC1297e.a();
        if (i5 < 0 || i5 > a5) {
            throw new IndexOutOfBoundsException(B1.s.e(i5, a5, "index: ", ", size: "));
        }
        this.f1278o = i5;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1278o > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1278o;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f1278o - 1;
        this.f1278o = i5;
        return this.f13634q.get(i5);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1278o - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
