package J3;

import java.util.Iterator;
import p3.AbstractC1307o;
import p3.z;

/* loaded from: classes.dex */
public final class c implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3390n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final Iterator f3391o;

    /* renamed from: p, reason: collision with root package name */
    public int f3392p;

    public c(Iterator it) {
        C3.l.f(it, "iterator");
        this.f3391o = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f3390n) {
            case 0:
                break;
            default:
                return this.f3391o.hasNext();
        }
        while (true) {
            int i5 = this.f3392p;
            it = this.f3391o;
            if (i5 > 0 && it.hasNext()) {
                it.next();
                this.f3392p--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f3390n) {
            case 0:
                break;
            default:
                int i5 = this.f3392p;
                this.f3392p = i5 + 1;
                if (i5 >= 0) {
                    return new z(i5, this.f3391o.next());
                }
                AbstractC1307o.b0();
                throw null;
        }
        while (true) {
            int i6 = this.f3392p;
            it = this.f3391o;
            if (i6 > 0 && it.hasNext()) {
                it.next();
                this.f3392p--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3390n) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(d dVar) {
        this.f3391o = dVar.f3393a.iterator();
        this.f3392p = dVar.f3394b;
    }
}
