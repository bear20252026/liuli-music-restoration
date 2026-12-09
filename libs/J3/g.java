package J3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class g implements Iterator, D3.a {

    /* renamed from: o, reason: collision with root package name */
    public final Iterator f3397o;

    /* renamed from: q, reason: collision with root package name */
    public Object f3399q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ k f3400r;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3396n = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f3398p = -1;

    public g(h hVar) {
        this.f3400r = hVar;
        this.f3397o = hVar.f3401a.iterator();
    }

    public void a() {
        Object next;
        h hVar;
        do {
            Iterator it = this.f3397o;
            if (!it.hasNext()) {
                this.f3398p = 0;
                return;
            } else {
                next = it.next();
                hVar = (h) this.f3400r;
            }
        } while (((Boolean) hVar.f3403c.invoke(next)).booleanValue() != hVar.f3402b);
        this.f3399q = next;
        this.f3398p = 1;
    }

    public void b() {
        Iterator it = this.f3397o;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((r) this.f3400r).f3421c.invoke(next)).booleanValue()) {
                this.f3398p = 1;
                this.f3399q = next;
                return;
            }
        }
        this.f3398p = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3396n) {
            case 0:
                if (this.f3398p == -1) {
                    a();
                }
                return this.f3398p == 1;
            default:
                if (this.f3398p == -1) {
                    b();
                }
                return this.f3398p == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3396n) {
            case 0:
                if (this.f3398p == -1) {
                    a();
                }
                if (this.f3398p == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f3399q;
                this.f3399q = null;
                this.f3398p = -1;
                return obj;
            default:
                if (this.f3398p == -1) {
                    b();
                }
                if (this.f3398p == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f3399q;
                this.f3399q = null;
                this.f3398p = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3396n) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(r rVar) {
        this.f3400r = rVar;
        this.f3397o = rVar.f3420b.iterator();
    }
}
