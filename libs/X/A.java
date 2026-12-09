package X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class A implements Iterator, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final v f7678n;

    /* renamed from: o, reason: collision with root package name */
    public final Iterator f7679o;

    /* renamed from: p, reason: collision with root package name */
    public int f7680p;

    /* renamed from: q, reason: collision with root package name */
    public Map.Entry f7681q;

    /* renamed from: r, reason: collision with root package name */
    public Map.Entry f7682r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7683s;

    public A(v vVar, Iterator it, int i5) {
        this.f7683s = i5;
        this.f7678n = vVar;
        this.f7679o = it;
        this.f7680p = vVar.b().f7771d;
        a();
    }

    public final void a() {
        this.f7681q = this.f7682r;
        Iterator it = this.f7679o;
        this.f7682r = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7682r != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f7683s) {
            case 0:
                a();
                if (this.f7681q != null) {
                    return new z(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.f7682r;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.f7682r;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        v vVar = this.f7678n;
        if (vVar.b().f7771d != this.f7680p) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.f7681q;
        if (entry == null) {
            throw new IllegalStateException();
        }
        vVar.remove(entry.getKey());
        this.f7681q = null;
        this.f7680p = vVar.b().f7771d;
    }
}
