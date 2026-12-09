package S;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class o implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public Object[] f7053n = n.f7048e.f7052d;

    /* renamed from: o, reason: collision with root package name */
    public int f7054o;

    /* renamed from: p, reason: collision with root package name */
    public int f7055p;

    public final void a(Object[] objArr, int i5, int i6) {
        this.f7053n = objArr;
        this.f7054o = i5;
        this.f7055p = i6;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7055p < this.f7054o;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
