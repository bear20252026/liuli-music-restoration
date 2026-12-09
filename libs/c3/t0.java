package c3;

import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class t0 implements Iterator {

    /* renamed from: n, reason: collision with root package name */
    public final Iterator f8913n;

    public t0(Iterator it) {
        it.getClass();
        this.f8913n = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8913n.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.f8913n.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f8913n.remove();
    }
}
