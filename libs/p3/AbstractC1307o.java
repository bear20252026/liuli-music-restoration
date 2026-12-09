package p3;

import java.util.ArrayList;
import java.util.List;

/* renamed from: p3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1307o extends e4.l {
    public static ArrayList T(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1302j(objArr, true));
    }

    public static int U(List list, Comparable comparable) {
        int size = list.size();
        C3.l.f(list, "<this>");
        int size2 = list.size();
        int i5 = 0;
        if (size < 0) {
            throw new IllegalArgumentException("fromIndex (0) is greater than toIndex (" + size + ").");
        }
        if (size > size2) {
            throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
        }
        int i6 = size - 1;
        while (i5 <= i6) {
            int i7 = (i5 + i6) >>> 1;
            int k5 = AbstractC1291E.k((Comparable) list.get(i7), comparable);
            if (k5 < 0) {
                i5 = i7 + 1;
            } else {
                if (k5 <= 0) {
                    return i7;
                }
                i6 = i7 - 1;
            }
        }
        return -(i5 + 1);
    }

    public static int V(List list) {
        C3.l.f(list, "<this>");
        return list.size() - 1;
    }

    public static List W(Object... objArr) {
        C3.l.f(objArr, "elements");
        return objArr.length > 0 ? AbstractC1304l.C(objArr) : C1314v.f13647n;
    }

    public static ArrayList X(Object... objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList Y(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new C1302j(objArr, true));
    }

    public static final List Z(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? list : e4.l.G(list.get(0)) : C1314v.f13647n;
    }

    public static List a0(Iterable iterable, F3.e eVar) {
        C3.l.f(iterable, "<this>");
        C3.l.f(eVar, "random");
        List H02 = AbstractC1306n.H0(iterable);
        for (int V4 = V(H02); V4 > 0; V4--) {
            int c5 = eVar.c(V4 + 1);
            H02.set(c5, H02.set(V4, H02.get(c5)));
        }
        return H02;
    }

    public static void b0() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
