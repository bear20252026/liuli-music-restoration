package l;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: l.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0942f implements Iterable {

    /* renamed from: n, reason: collision with root package name */
    public C0939c f11010n;

    /* renamed from: o, reason: collision with root package name */
    public C0939c f11011o;

    /* renamed from: p, reason: collision with root package name */
    public final WeakHashMap f11012p = new WeakHashMap();

    /* renamed from: q, reason: collision with root package name */
    public int f11013q = 0;

    public C0939c a(Object obj) {
        C0939c c0939c = this.f11010n;
        while (c0939c != null && !c0939c.f11003n.equals(obj)) {
            c0939c = c0939c.f11005p;
        }
        return c0939c;
    }

    public Object c(Object obj) {
        C0939c a5 = a(obj);
        if (a5 == null) {
            return null;
        }
        this.f11013q--;
        WeakHashMap weakHashMap = this.f11012p;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC0941e) it.next()).a(a5);
            }
        }
        C0939c c0939c = a5.f11006q;
        if (c0939c != null) {
            c0939c.f11005p = a5.f11005p;
        } else {
            this.f11010n = a5.f11005p;
        }
        C0939c c0939c2 = a5.f11005p;
        if (c0939c2 != null) {
            c0939c2.f11006q = c0939c;
        } else {
            this.f11011o = c0939c;
        }
        a5.f11005p = null;
        a5.f11006q = null;
        return a5.f11004o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((l.C0938b) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0054, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof l.C0942f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l.f r7 = (l.C0942f) r7
            int r1 = r6.f11013q
            int r3 = r7.f11013q
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L1b:
            r3 = r1
            l.b r3 = (l.C0938b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            r4 = r7
            l.b r4 = (l.C0938b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L3b
            if (r4 != 0) goto L43
        L3b:
            if (r3 == 0) goto L1b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L53
            l.b r7 = (l.C0938b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L53
            goto L54
        L53:
            r0 = r2
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l.C0942f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i5 = 0;
        while (true) {
            C0938b c0938b = (C0938b) it;
            if (!c0938b.hasNext()) {
                return i5;
            }
            i5 += ((Map.Entry) c0938b.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0938b c0938b = new C0938b(this.f11010n, this.f11011o, 0);
        this.f11012p.put(c0938b, Boolean.FALSE);
        return c0938b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C0938b c0938b = (C0938b) it;
            if (!c0938b.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c0938b.next()).toString());
            if (c0938b.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
