package J3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class s implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final Iterator f3422n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f3423o;

    public s(r rVar) {
        this.f3423o = rVar;
        this.f3422n = rVar.f3420b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3422n.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f3423o.f3421c.invoke(this.f3422n.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
