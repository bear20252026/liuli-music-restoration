package p3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: p3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1294b implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public int f13632n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13633o;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5 = this.f13632n;
        if (i5 == 0) {
            this.f13632n = 3;
            a();
            if (this.f13632n != 1) {
                return false;
            }
        } else if (i5 != 1) {
            if (i5 == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i5 = this.f13632n;
        if (i5 == 1) {
            this.f13632n = 0;
            return this.f13633o;
        }
        if (i5 != 2) {
            this.f13632n = 3;
            a();
            if (this.f13632n == 1) {
                this.f13632n = 0;
                return this.f13633o;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
