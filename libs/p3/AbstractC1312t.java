package p3;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: p3.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1312t extends AbstractC1311s {
    public static void e0(Collection collection, Iterable iterable) {
        C3.l.f(collection, "<this>");
        C3.l.f(iterable, "elements");
        if (iterable instanceof Collection) {
            collection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }

    public static Object f0(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    public static Object g0(List list) {
        C3.l.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(AbstractC1307o.V(list));
    }
}
