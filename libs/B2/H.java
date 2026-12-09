package B2;

import java.util.Iterator;
import java.util.NoSuchElementException;
import m.AbstractC1008m;
import m.C0994H;

/* loaded from: classes.dex */
public final class H implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public int f476n = -1;

    /* renamed from: o, reason: collision with root package name */
    public boolean f477o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ I f478p;

    public H(I i5) {
        this.f478p = i5;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f476n + 1 < this.f478p.f481x.f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f477o = true;
        C0994H c0994h = this.f478p.f481x;
        int i5 = this.f476n + 1;
        this.f476n = i5;
        return (F) c0994h.g(i5);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f477o) {
            throw new IllegalStateException("You must call next() before you can remove an element".toString());
        }
        C0994H c0994h = this.f478p.f481x;
        ((F) c0994h.g(this.f476n)).f462o = null;
        int i5 = this.f476n;
        Object[] objArr = c0994h.f11547p;
        Object obj = objArr[i5];
        Object obj2 = AbstractC1008m.f11579c;
        if (obj != obj2) {
            objArr[i5] = obj2;
            c0994h.f11545n = true;
        }
        this.f476n = i5 - 1;
        this.f477o = false;
    }
}
