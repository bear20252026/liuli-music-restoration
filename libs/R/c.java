package R;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p3.AbstractC1297e;

/* loaded from: classes.dex */
public abstract class c extends AbstractC1297e implements Q.b, Collection, D3.a {
    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract c d(int i5, Object obj);

    public abstract c e(Object obj);

    public c g(Collection collection) {
        g h5 = h();
        h5.addAll(collection);
        return h5.e();
    }

    public abstract g h();

    public abstract c i(b bVar);

    @Override // p3.AbstractC1297e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract c j(int i5);

    public abstract c k(int i5, Object obj);

    @Override // p3.AbstractC1297e, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final List subList(int i5, int i6) {
        return new Q.a(this, i5, i6);
    }
}
