package c3;

import b3.C0548g;
import b3.InterfaceC0546e;
import b3.InterfaceC0547f;
import f1.AbstractC0703a;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: c3.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0614r {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8907n;

    public static void d(int i5, Object[] objArr) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (objArr[i6] == null) {
                throw new NullPointerException(AbstractC0703a.g("at index ", i6));
            }
        }
    }

    public static void e(int i5, String str) {
        if (i5 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i5);
    }

    public static Object h(int i5) {
        if (i5 < 2 || i5 > 1073741824 || Integer.highestOneBit(i5) != i5) {
            throw new IllegalArgumentException(AbstractC0703a.g("must be power of 2 between 2^1 and 2^30: ", i5));
        }
        return i5 <= 256 ? new byte[i5] : i5 <= 65536 ? new short[i5] : new int[i5];
    }

    public static boolean j(Object obj, Map map) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static boolean k(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static p0 l(Set set, InterfaceC0547f interfaceC0547f) {
        if (!(set instanceof SortedSet)) {
            if (!(set instanceof p0)) {
                set.getClass();
                return new p0(set, interfaceC0547f);
            }
            p0 p0Var = (p0) set;
            InterfaceC0547f interfaceC0547f2 = p0Var.f8904o;
            interfaceC0547f2.getClass();
            return new p0((Set) p0Var.f8903n, new C0548g(Arrays.asList(interfaceC0547f2, interfaceC0547f)));
        }
        Set set2 = (SortedSet) set;
        if (!(set2 instanceof p0)) {
            set2.getClass();
            return new p0(set2, interfaceC0547f);
        }
        p0 p0Var2 = (p0) set2;
        InterfaceC0547f interfaceC0547f3 = p0Var2.f8904o;
        interfaceC0547f3.getClass();
        return new p0((SortedSet) p0Var2.f8903n, new C0548g(Arrays.asList(interfaceC0547f3, interfaceC0547f)));
    }

    public static Object m(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static int n(Set set) {
        Iterator it = set.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i5 = ~(~(i5 + (next != null ? next.hashCode() : 0)));
        }
        return i5;
    }

    public static o0 o(Set set, AbstractC0586O abstractC0586O) {
        m4.l.m(set, "set1");
        m4.l.m(abstractC0586O, "set2");
        return new o0(set, abstractC0586O);
    }

    public static int p(int i5, int i6, int i7) {
        return (i5 & (~i7)) | (i6 & i7);
    }

    public static ArrayList q(Iterator it) {
        ArrayList arrayList = new ArrayList();
        it.getClass();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        r9 = r6 & r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r5 != (-1)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        w(r1, r9, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        r13[r5] = p(r13[r5], r9, r11);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int r(java.lang.Object r9, java.lang.Object r10, int r11, java.lang.Object r12, int[] r13, java.lang.Object[] r14, java.lang.Object[] r15) {
        /*
            int r0 = u(r9)
            r1 = r0 & r11
            int r2 = v(r1, r12)
            r3 = -1
            if (r2 != 0) goto Le
            return r3
        Le:
            int r4 = ~r11
            r0 = r0 & r4
            r5 = r3
        L11:
            int r2 = r2 + (-1)
            r6 = r13[r2]
            r7 = r6 & r4
            if (r7 != r0) goto L3c
            r7 = r14[r2]
            boolean r7 = m4.d.y(r9, r7)
            if (r7 == 0) goto L3c
            if (r15 == 0) goto L2b
            r7 = r15[r2]
            boolean r7 = m4.d.y(r10, r7)
            if (r7 == 0) goto L3c
        L2b:
            r9 = r6 & r11
            if (r5 != r3) goto L33
            w(r1, r9, r12)
            goto L3b
        L33:
            r10 = r13[r5]
            int r9 = p(r10, r9, r11)
            r13[r5] = r9
        L3b:
            return r2
        L3c:
            r5 = r6 & r11
            if (r5 != 0) goto L41
            return r3
        L41:
            r8 = r5
            r5 = r2
            r2 = r8
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.AbstractC0614r.r(java.lang.Object, java.lang.Object, int, java.lang.Object, int[], java.lang.Object[], java.lang.Object[]):int");
    }

    public static void s(List list, InterfaceC0547f interfaceC0547f, int i5, int i6) {
        for (int size = list.size() - 1; size > i6; size--) {
            if (interfaceC0547f.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i7 = i6 - 1; i7 >= i5; i7--) {
            list.remove(i7);
        }
    }

    public static int t(int i5) {
        return (int) (Integer.rotateLeft((int) (i5 * (-862048943)), 15) * 461845907);
    }

    public static int u(Object obj) {
        return t(obj == null ? 0 : obj.hashCode());
    }

    public static int v(int i5, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i5] & 255 : obj instanceof short[] ? ((short[]) obj)[i5] & 65535 : ((int[]) obj)[i5];
    }

    public static void w(int i5, int i6, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i5] = (byte) i6;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i5] = (short) i6;
        } else {
            ((int[]) obj)[i5] = i6;
        }
    }

    public static AbstractList x(InterfaceC0546e interfaceC0546e, List list) {
        return list instanceof RandomAccess ? new C0591U(interfaceC0546e, list) : new C0592V(interfaceC0546e, list);
    }

    public I1.A b() {
        e(2, "expectedValuesPerKey");
        return new I1.A(this);
    }

    public abstract Map g();

    public abstract Object i();

    public String toString() {
        switch (this.f8907n) {
            case 2:
                return i().toString();
            default:
                return super.toString();
        }
    }
}
