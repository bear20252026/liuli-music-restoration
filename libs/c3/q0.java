package c3;

import b3.InterfaceC0547f;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* loaded from: classes.dex */
public final class q0 extends p0 implements SortedSet {
    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f8903n).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f8903n.iterator();
        it.getClass();
        InterfaceC0547f interfaceC0547f = this.f8904o;
        interfaceC0547f.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (interfaceC0547f.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedSet, c3.p0] */
    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new p0(((SortedSet) this.f8903n).headSet(obj), this.f8904o);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.f8903n;
        while (true) {
            Object last = sortedSet.last();
            if (this.f8904o.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedSet, c3.p0] */
    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new p0(((SortedSet) this.f8903n).subSet(obj, obj2), this.f8904o);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedSet, c3.p0] */
    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new p0(((SortedSet) this.f8903n).tailSet(obj), this.f8904o);
    }
}
