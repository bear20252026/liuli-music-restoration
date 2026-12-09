package N;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class L implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f5539n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final E0 f5540o;

    /* renamed from: p, reason: collision with root package name */
    public final int f5541p;

    /* renamed from: q, reason: collision with root package name */
    public int f5542q;

    /* renamed from: r, reason: collision with root package name */
    public int f5543r;

    public L(E0 e02, int i5, int i6) {
        this.f5540o = e02;
        this.f5541p = i6;
        this.f5542q = i5;
        this.f5543r = e02.f5495t;
        if (e02.f5494s) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f5539n) {
            case 0:
                return this.f5542q < this.f5541p;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f5539n) {
            case 0:
                E0 e02 = this.f5540o;
                int i5 = e02.f5495t;
                int i6 = this.f5543r;
                if (i5 != i6) {
                    throw new ConcurrentModificationException();
                }
                int i7 = this.f5542q;
                this.f5542q = C0346d.j(e02.f5489n, i7) + i7;
                return new F0(e02, i7, i6);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f5539n) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public L(E0 e02, int i5, M m2, C0346d c0346d) {
        this.f5540o = e02;
        this.f5541p = i5;
        this.f5542q = e02.f5495t;
    }
}
