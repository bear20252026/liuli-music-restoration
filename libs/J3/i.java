package J3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import m.C0987A;
import m.y;

/* loaded from: classes.dex */
public final class i implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3404n;

    /* renamed from: o, reason: collision with root package name */
    public Object f3405o;

    /* renamed from: p, reason: collision with root package name */
    public int f3406p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f3407q;

    public i(Object obj, Map map) {
        this.f3404n = 1;
        this.f3405o = obj;
        this.f3407q = map;
    }

    public void a() {
        Object invoke;
        int i5 = this.f3406p;
        j jVar = (j) this.f3407q;
        if (i5 == -2) {
            invoke = ((B3.a) jVar.f3409b).a();
        } else {
            B3.c cVar = (B3.c) jVar.f3410c;
            Object obj = this.f3405o;
            C3.l.c(obj);
            invoke = cVar.invoke(obj);
        }
        this.f3405o = invoke;
        this.f3406p = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3404n) {
            case 0:
                if (this.f3406p < 0) {
                    a();
                }
                return this.f3406p == 1;
            case 1:
                return this.f3406p < ((Map) this.f3407q).size();
            default:
                return ((l) this.f3405o).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3404n) {
            case 0:
                if (this.f3406p < 0) {
                    a();
                }
                if (this.f3406p == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f3405o;
                C3.l.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f3406p = -1;
                return obj;
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f3405o;
                this.f3406p++;
                Object obj3 = ((Map) this.f3407q).get(obj2);
                if (obj3 != null) {
                    this.f3405o = ((T.a) obj3).f7184b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
            default:
                return ((l) this.f3405o).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3404n) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                int i5 = this.f3406p;
                if (i5 != -1) {
                    ((C0987A) this.f3407q).k(i5);
                    this.f3406p = -1;
                    return;
                }
                return;
        }
    }

    public i(j jVar) {
        this.f3404n = 0;
        this.f3407q = jVar;
        this.f3406p = -2;
    }

    public i(C0987A c0987a) {
        this.f3404n = 2;
        this.f3407q = c0987a;
        this.f3406p = -1;
        this.f3405o = J2.a.i0(new y(c0987a, this, null));
    }
}
