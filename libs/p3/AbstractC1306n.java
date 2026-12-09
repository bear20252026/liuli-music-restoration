package p3;

import B2.C0055t;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* renamed from: p3.n */
/* loaded from: classes.dex */
public abstract class AbstractC1306n extends AbstractC1312t {
    public static List A0(Iterable iterable, Comparator comparator) {
        C3.l.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List H02 = H0(iterable);
            AbstractC1311s.d0(H02, comparator);
            return H02;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return F0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        C3.l.f(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        return AbstractC1304l.C(array);
    }

    public static List B0(Iterable iterable, int i5) {
        C3.l.f(iterable, "<this>");
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("Requested element count ", i5, " is less than zero.").toString());
        }
        if (i5 == 0) {
            return C1314v.f13647n;
        }
        if (iterable instanceof Collection) {
            if (i5 >= ((Collection) iterable).size()) {
                return F0(iterable);
            }
            if (i5 == 1) {
                return e4.l.G(l0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i5);
        Iterator it = iterable.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i6++;
            if (i6 == i5) {
                break;
            }
        }
        return AbstractC1307o.Z(arrayList);
    }

    public static final void C0(Iterable iterable, AbstractCollection abstractCollection) {
        C3.l.f(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static HashSet D0(Iterable iterable) {
        C3.l.f(iterable, "<this>");
        HashSet hashSet = new HashSet(AbstractC1288B.F(AbstractC1308p.c0(iterable, 12)));
        C0(iterable, hashSet);
        return hashSet;
    }

    public static int[] E0(Collection collection) {
        C3.l.f(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            iArr[i5] = ((Number) it.next()).intValue();
            i5++;
        }
        return iArr;
    }

    public static List F0(Iterable iterable) {
        C3.l.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC1307o.Z(H0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C1314v.f13647n;
        }
        if (size != 1) {
            return G0(collection);
        }
        return e4.l.G(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static ArrayList G0(Collection collection) {
        C3.l.f(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final List H0(Iterable iterable) {
        C3.l.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return G0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        C0(iterable, arrayList);
        return arrayList;
    }

    public static final Set I0(List list) {
        C3.l.f(list, "<this>");
        return new LinkedHashSet(list);
    }

    public static Set J0(Iterable iterable) {
        C3.l.f(iterable, "<this>");
        boolean z4 = iterable instanceof Collection;
        C1316x c1316x = C1316x.f13649n;
        if (!z4) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            C0(iterable, linkedHashSet);
            int size = linkedHashSet.size();
            if (size == 0) {
                return c1316x;
            }
            if (size != 1) {
                return linkedHashSet;
            }
            Set singleton = Collections.singleton(linkedHashSet.iterator().next());
            C3.l.e(singleton, "singleton(...)");
            return singleton;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return c1316x;
        }
        if (size2 != 1) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(AbstractC1288B.F(collection.size()));
            C0(iterable, linkedHashSet2);
            return linkedHashSet2;
        }
        Set singleton2 = Collections.singleton(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        C3.l.e(singleton2, "singleton(...)");
        return singleton2;
    }

    public static ArrayList h0(Iterable iterable, int i5) {
        ArrayList arrayList;
        C3.l.f(iterable, "<this>");
        if (i5 <= 0 || i5 <= 0) {
            throw new IllegalArgumentException(B1.s.g("size ", i5, " must be greater than zero.").toString());
        }
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            List list = (List) iterable;
            int size = list.size();
            arrayList = new ArrayList((size / i5) + (size % i5 == 0 ? 0 : 1));
            int i6 = 0;
            while (i6 >= 0 && i6 < size) {
                int i7 = size - i6;
                if (i5 <= i7) {
                    i7 = i5;
                }
                ArrayList arrayList2 = new ArrayList(i7);
                for (int i8 = 0; i8 < i7; i8++) {
                    arrayList2.add(list.get(i8 + i6));
                }
                arrayList.add(arrayList2);
                i6 += i5;
            }
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            C3.l.f(it, "iterator");
            Iterator i02 = !it.hasNext() ? C1313u.f13646n : J2.a.i0(new C1292F(i5, i5, it, null));
            while (i02.hasNext()) {
                arrayList.add((List) i02.next());
            }
        }
        return arrayList;
    }

    public static boolean i0(Iterable iterable, Object obj) {
        C3.l.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : p0(iterable, obj) >= 0;
    }

    public static List j0(List list) {
        C3.l.f(list, "<this>");
        return F0(I0(list));
    }

    public static List k0(Iterable iterable, int i5) {
        ArrayList arrayList;
        Object obj;
        C3.l.f(iterable, "<this>");
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("Requested element count ", i5, " is less than zero.").toString());
        }
        if (i5 == 0) {
            return F0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i5;
            if (size <= 0) {
                return C1314v.f13647n;
            }
            if (size == 1) {
                if (iterable instanceof List) {
                    obj = t0((List) iterable);
                } else {
                    Iterator it = iterable.iterator();
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    obj = next;
                }
                return e4.l.G(obj);
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i5 < size2) {
                        arrayList.add(((List) iterable).get(i5));
                        i5++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i5);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i6 = 0;
        for (Object obj2 : iterable) {
            if (i6 >= i5) {
                arrayList.add(obj2);
            } else {
                i6++;
            }
        }
        return AbstractC1307o.Z(arrayList);
    }

    public static Object l0(Iterable iterable) {
        C3.l.f(iterable, "<this>");
        if (iterable instanceof List) {
            return m0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static Object m0(List list) {
        C3.l.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object n0(List list) {
        C3.l.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object o0(int i5, List list) {
        C3.l.f(list, "<this>");
        if (i5 < 0 || i5 >= list.size()) {
            return null;
        }
        return list.get(i5);
    }

    public static int p0(Iterable iterable, Object obj) {
        C3.l.f(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i5 = 0;
        for (Object obj2 : iterable) {
            if (i5 < 0) {
                AbstractC1307o.b0();
                throw null;
            }
            if (C3.l.a(obj, obj2)) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public static final void q0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i5, CharSequence charSequence4, B3.c cVar) {
        C3.l.f(iterable, "<this>");
        C3.l.f(charSequence, "separator");
        C3.l.f(charSequence2, "prefix");
        C3.l.f(charSequence3, "postfix");
        C3.l.f(charSequence4, "truncated");
        sb.append(charSequence2);
        int i6 = 0;
        for (Object obj : iterable) {
            i6++;
            if (i6 > 1) {
                sb.append(charSequence);
            }
            if (i5 >= 0 && i6 > i5) {
                break;
            } else {
                q0.c.m(sb, obj, cVar);
            }
        }
        if (i5 >= 0 && i6 > i5) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static /* synthetic */ void r0(Iterable iterable, StringBuilder sb, C0055t c0055t, int i5) {
        if ((i5 & 64) != 0) {
            c0055t = null;
        }
        q0(iterable, sb, "\n", "", "", -1, "...", c0055t);
    }

    public static String s0(Iterable iterable, String str, String str2, String str3, B3.c cVar, int i5) {
        if ((i5 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i5 & 2) != 0 ? "" : str2;
        String str6 = (i5 & 4) != 0 ? "" : str3;
        if ((i5 & 32) != 0) {
            cVar = null;
        }
        C3.l.f(iterable, "<this>");
        C3.l.f(str4, "separator");
        C3.l.f(str5, "prefix");
        C3.l.f(str6, "postfix");
        StringBuilder sb = new StringBuilder();
        q0(iterable, sb, str4, str5, str6, -1, "...", cVar);
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        return sb2;
    }

    public static Object t0(List list) {
        C3.l.f(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC1307o.V(list));
    }

    public static Object u0(List list) {
        C3.l.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable v0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static ArrayList w0(Iterable iterable, Object obj) {
        C3.l.f(iterable, "<this>");
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(iterable, 10));
        boolean z4 = false;
        for (Object obj2 : iterable) {
            boolean z5 = true;
            if (!z4 && C3.l.a(obj2, obj)) {
                z4 = true;
                z5 = false;
            }
            if (z5) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList x0(Collection collection, Iterable iterable) {
        C3.l.f(collection, "<this>");
        C3.l.f(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC1312t.e0(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList y0(Collection collection, Object obj) {
        C3.l.f(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static List z0(Iterable iterable) {
        C3.l.f(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return F0(iterable);
        }
        List H02 = H0(iterable);
        Collections.reverse(H02);
        return H02;
    }
}
