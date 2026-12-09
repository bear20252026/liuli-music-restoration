package c3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: c3.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0617u implements Iterator {

    /* renamed from: n, reason: collision with root package name */
    public int f8914n;

    /* renamed from: o, reason: collision with root package name */
    public int f8915o;

    /* renamed from: p, reason: collision with root package name */
    public int f8916p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0619w f8917q;

    public AbstractC0617u(C0619w c0619w) {
        this.f8917q = c0619w;
        this.f8914n = c0619w.f8926r;
        this.f8915o = c0619w.isEmpty() ? -1 : 0;
        this.f8916p = -1;
    }

    public abstract Object a(int i5);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8915o >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0619w c0619w = this.f8917q;
        if (c0619w.f8926r != this.f8914n) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = this.f8915o;
        this.f8916p = i5;
        Object a5 = a(i5);
        int i6 = this.f8915o + 1;
        if (i6 >= c0619w.f8927s) {
            i6 = -1;
        }
        this.f8915o = i6;
        return a5;
    }

    @Override // java.util.Iterator
    public final void remove() {
        C0619w c0619w = this.f8917q;
        int i5 = c0619w.f8926r;
        int i6 = this.f8914n;
        if (i5 != i6) {
            throw new ConcurrentModificationException();
        }
        int i7 = this.f8916p;
        if (i7 < 0) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.f8914n = i6 + 32;
        c0619w.remove(c0619w.k()[i7]);
        this.f8915o--;
        this.f8916p = -1;
    }
}
