package X;

import f1.AbstractC0703a;
import java.util.List;
import java.util.ListIterator;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class E implements ListIterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f7687n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final Object f7688o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f7689p;

    public E(K3.i iVar, int i5) {
        this.f7689p = iVar;
        List list = (List) iVar.f4689o;
        if (i5 >= 0 && i5 <= iVar.size()) {
            this.f7688o = list.listIterator(iVar.size() - i5);
            return;
        }
        StringBuilder j5 = AbstractC0703a.j("Position index ", i5, " must be in range [");
        j5.append(new H3.b(0, iVar.size(), 1));
        j5.append("].");
        throw new IndexOutOfBoundsException(j5.toString());
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f7687n) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f7687n) {
            case 0:
                return ((C3.u) this.f7688o).f1299n < ((F) this.f7689p).f7693q - 1;
            default:
                return ((ListIterator) this.f7688o).hasPrevious();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f7687n) {
            case 0:
                return ((C3.u) this.f7688o).f1299n >= 0;
            default:
                return ((ListIterator) this.f7688o).hasNext();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f7687n) {
            case 0:
                C3.u uVar = (C3.u) this.f7688o;
                int i5 = uVar.f1299n + 1;
                F f5 = (F) this.f7689p;
                t.a(i5, f5.f7693q);
                uVar.f1299n = i5;
                return f5.get(i5);
            default:
                return ((ListIterator) this.f7688o).previous();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f7687n) {
            case 0:
                return ((C3.u) this.f7688o).f1299n + 1;
            default:
                return AbstractC1307o.V((K3.i) this.f7689p) - ((ListIterator) this.f7688o).previousIndex();
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f7687n) {
            case 0:
                C3.u uVar = (C3.u) this.f7688o;
                int i5 = uVar.f1299n;
                F f5 = (F) this.f7689p;
                t.a(i5, f5.f7693q);
                uVar.f1299n = i5 - 1;
                return f5.get(i5);
            default:
                return ((ListIterator) this.f7688o).next();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f7687n) {
            case 0:
                return ((C3.u) this.f7688o).f1299n;
            default:
                return AbstractC1307o.V((K3.i) this.f7689p) - ((ListIterator) this.f7688o).nextIndex();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f7687n) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f7687n) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public E(C3.u uVar, F f5) {
        this.f7688o = uVar;
        this.f7689p = f5;
    }
}
