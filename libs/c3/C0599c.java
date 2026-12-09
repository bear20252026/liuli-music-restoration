package c3;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* renamed from: c3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0599c implements Iterator {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8841n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final Iterator f8842o;

    /* renamed from: p, reason: collision with root package name */
    public Object f8843p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f8844q;

    public C0599c(AbstractC0607k abstractC0607k) {
        Iterator it;
        this.f8844q = abstractC0607k;
        Collection collection = abstractC0607k.f8877o;
        this.f8843p = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.f8842o = it;
    }

    public void a() {
        AbstractC0607k abstractC0607k = (AbstractC0607k) this.f8844q;
        abstractC0607k.c();
        if (abstractC0607k.f8877o != ((Collection) this.f8843p)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8841n) {
            case 0:
                return this.f8842o.hasNext();
            case 1:
                return this.f8842o.hasNext();
            default:
                a();
                return this.f8842o.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f8841n) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f8842o.next();
                this.f8843p = (Collection) entry.getValue();
                return ((C0600d) this.f8844q).a(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f8842o.next();
                this.f8843p = entry2;
                return entry2.getKey();
            default:
                a();
                return this.f8842o.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8841n) {
            case 0:
                if (!(((Collection) this.f8843p) != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f8842o.remove();
                ((C0600d) this.f8844q).f8849q.f8838r -= ((Collection) this.f8843p).size();
                ((Collection) this.f8843p).clear();
                this.f8843p = null;
                return;
            case 1:
                Map.Entry entry = (Map.Entry) this.f8843p;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection collection = (Collection) entry.getValue();
                this.f8842o.remove();
                ((C0601e) this.f8844q).f8851o.f8838r -= collection.size();
                collection.clear();
                this.f8843p = null;
                return;
            default:
                this.f8842o.remove();
                AbstractC0607k abstractC0607k = (AbstractC0607k) this.f8844q;
                a0 a0Var = abstractC0607k.f8880r;
                a0Var.f8838r--;
                abstractC0607k.d();
                return;
        }
    }

    public C0599c(AbstractC0607k abstractC0607k, ListIterator listIterator) {
        this.f8844q = abstractC0607k;
        this.f8843p = abstractC0607k.f8877o;
        this.f8842o = listIterator;
    }

    public C0599c(C0601e c0601e, Iterator it) {
        this.f8844q = c0601e;
        this.f8842o = it;
    }

    public C0599c(C0600d c0600d) {
        this.f8844q = c0600d;
        this.f8842o = c0600d.f8848p.entrySet().iterator();
    }
}
