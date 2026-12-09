package q3;

import C3.l;
import S.j;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: q3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1365e implements Map, Serializable, D3.e {

    /* renamed from: A, reason: collision with root package name */
    public static final C1365e f13981A;

    /* renamed from: n, reason: collision with root package name */
    public Object[] f13982n;

    /* renamed from: o, reason: collision with root package name */
    public Object[] f13983o;

    /* renamed from: p, reason: collision with root package name */
    public int[] f13984p;

    /* renamed from: q, reason: collision with root package name */
    public int[] f13985q;

    /* renamed from: r, reason: collision with root package name */
    public int f13986r;

    /* renamed from: s, reason: collision with root package name */
    public int f13987s;

    /* renamed from: t, reason: collision with root package name */
    public int f13988t;

    /* renamed from: u, reason: collision with root package name */
    public int f13989u;

    /* renamed from: v, reason: collision with root package name */
    public int f13990v;

    /* renamed from: w, reason: collision with root package name */
    public C1366f f13991w;

    /* renamed from: x, reason: collision with root package name */
    public j f13992x;

    /* renamed from: y, reason: collision with root package name */
    public C1366f f13993y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f13994z;

    static {
        C1365e c1365e = new C1365e(0);
        c1365e.f13994z = true;
        f13981A = c1365e;
    }

    public C1365e(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.".toString());
        }
        Object[] objArr = new Object[i5];
        int[] iArr = new int[i5];
        int highestOneBit = Integer.highestOneBit((i5 < 1 ? 1 : i5) * 3);
        this.f13982n = objArr;
        this.f13983o = null;
        this.f13984p = iArr;
        this.f13985q = new int[highestOneBit];
        this.f13986r = 2;
        this.f13987s = 0;
        this.f13988t = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    public final int a(Object obj) {
        b();
        while (true) {
            int k5 = k(obj);
            int i5 = this.f13986r * 2;
            int length = this.f13985q.length / 2;
            if (i5 > length) {
                i5 = length;
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.f13985q;
                int i7 = iArr[k5];
                if (i7 <= 0) {
                    int i8 = this.f13987s;
                    Object[] objArr = this.f13982n;
                    if (i8 < objArr.length) {
                        int i9 = i8 + 1;
                        this.f13987s = i9;
                        objArr[i8] = obj;
                        this.f13984p[i8] = k5;
                        iArr[k5] = i9;
                        this.f13990v++;
                        this.f13989u++;
                        if (i6 > this.f13986r) {
                            this.f13986r = i6;
                        }
                        return i8;
                    }
                    h(1);
                } else {
                    if (l.a(this.f13982n[i7 - 1], obj)) {
                        return -i7;
                    }
                    i6++;
                    if (i6 > i5) {
                        l(this.f13985q.length * 2);
                        break;
                    }
                    k5 = k5 == 0 ? this.f13985q.length - 1 : k5 - 1;
                }
            }
        }
    }

    public final void b() {
        if (this.f13994z) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        b();
        int i5 = this.f13987s - 1;
        if (i5 >= 0) {
            int i6 = 0;
            while (true) {
                int[] iArr = this.f13984p;
                int i7 = iArr[i6];
                if (i7 >= 0) {
                    this.f13985q[i7] = 0;
                    iArr[i6] = -1;
                }
                if (i6 == i5) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        e3.f.y(this.f13982n, 0, this.f13987s);
        Object[] objArr = this.f13983o;
        if (objArr != null) {
            e3.f.y(objArr, 0, this.f13987s);
        }
        this.f13990v = 0;
        this.f13987s = 0;
        this.f13989u++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return i(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return j(obj) >= 0;
    }

    public final void d(boolean z4) {
        int i5;
        Object[] objArr = this.f13983o;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i5 = this.f13987s;
            if (i6 >= i5) {
                break;
            }
            int[] iArr = this.f13984p;
            int i8 = iArr[i6];
            if (i8 >= 0) {
                Object[] objArr2 = this.f13982n;
                objArr2[i7] = objArr2[i6];
                if (objArr != null) {
                    objArr[i7] = objArr[i6];
                }
                if (z4) {
                    iArr[i7] = i8;
                    this.f13985q[i8] = i7 + 1;
                }
                i7++;
            }
            i6++;
        }
        e3.f.y(this.f13982n, i7, i5);
        if (objArr != null) {
            e3.f.y(objArr, i7, this.f13987s);
        }
        this.f13987s = i7;
    }

    public final boolean e(Collection collection) {
        l.f(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!g((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C1366f c1366f = this.f13993y;
        if (c1366f != null) {
            return c1366f;
        }
        C1366f c1366f2 = new C1366f(this, 0);
        this.f13993y = c1366f2;
        return c1366f2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f13990v != map.size() || !e(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean g(Map.Entry entry) {
        l.f(entry, "entry");
        int i5 = i(entry.getKey());
        if (i5 < 0) {
            return false;
        }
        Object[] objArr = this.f13983o;
        l.c(objArr);
        return l.a(objArr[i5], entry.getValue());
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int i5 = i(obj);
        if (i5 < 0) {
            return null;
        }
        Object[] objArr = this.f13983o;
        l.c(objArr);
        return objArr[i5];
    }

    public final void h(int i5) {
        Object[] objArr;
        Object[] objArr2 = this.f13982n;
        int length = objArr2.length;
        int i6 = this.f13987s;
        int i7 = length - i6;
        int i8 = i6 - this.f13990v;
        if (i7 < i5 && i7 + i8 >= i5 && i8 >= objArr2.length / 4) {
            d(true);
            return;
        }
        int i9 = i6 + i5;
        if (i9 < 0) {
            throw new OutOfMemoryError();
        }
        if (i9 > objArr2.length) {
            int length2 = objArr2.length;
            int i10 = length2 + (length2 >> 1);
            if (i10 - i9 < 0) {
                i10 = i9;
            }
            if (i10 - 2147483639 > 0) {
                i10 = i9 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr2, i10);
            l.e(copyOf, "copyOf(...)");
            this.f13982n = copyOf;
            Object[] objArr3 = this.f13983o;
            if (objArr3 != null) {
                objArr = Arrays.copyOf(objArr3, i10);
                l.e(objArr, "copyOf(...)");
            } else {
                objArr = null;
            }
            this.f13983o = objArr;
            int[] copyOf2 = Arrays.copyOf(this.f13984p, i10);
            l.e(copyOf2, "copyOf(...)");
            this.f13984p = copyOf2;
            int highestOneBit = Integer.highestOneBit((i10 >= 1 ? i10 : 1) * 3);
            if (highestOneBit > this.f13985q.length) {
                l(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        C1363c c1363c = new C1363c(this, 0);
        int i5 = 0;
        while (c1363c.hasNext()) {
            int i6 = c1363c.f12714n;
            C1365e c1365e = (C1365e) c1363c.f12717q;
            if (i6 >= c1365e.f13987s) {
                throw new NoSuchElementException();
            }
            c1363c.f12714n = i6 + 1;
            c1363c.f12715o = i6;
            Object obj = c1365e.f13982n[i6];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = c1365e.f13983o;
            l.c(objArr);
            Object obj2 = objArr[c1363c.f12715o];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            c1363c.d();
            i5 += hashCode ^ hashCode2;
        }
        return i5;
    }

    public final int i(Object obj) {
        int k5 = k(obj);
        int i5 = this.f13986r;
        while (true) {
            int i6 = this.f13985q[k5];
            if (i6 == 0) {
                return -1;
            }
            if (i6 > 0) {
                int i7 = i6 - 1;
                if (l.a(this.f13982n[i7], obj)) {
                    return i7;
                }
            }
            i5--;
            if (i5 < 0) {
                return -1;
            }
            k5 = k5 == 0 ? this.f13985q.length - 1 : k5 - 1;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f13990v == 0;
    }

    public final int j(Object obj) {
        int i5 = this.f13987s;
        while (true) {
            i5--;
            if (i5 < 0) {
                return -1;
            }
            if (this.f13984p[i5] >= 0) {
                Object[] objArr = this.f13983o;
                l.c(objArr);
                if (l.a(objArr[i5], obj)) {
                    return i5;
                }
            }
        }
    }

    public final int k(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f13988t;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1366f c1366f = this.f13991w;
        if (c1366f != null) {
            return c1366f;
        }
        C1366f c1366f2 = new C1366f(this, 1);
        this.f13991w = c1366f2;
        return c1366f2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f13984p[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(int r6) {
        /*
            r5 = this;
            int r0 = r5.f13989u
            int r0 = r0 + 1
            r5.f13989u = r0
            int r0 = r5.f13987s
            int r1 = r5.f13990v
            r2 = 0
            if (r0 <= r1) goto L10
            r5.d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.f13985q = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f13988t = r6
        L1c:
            int r6 = r5.f13987s
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f13982n
            r0 = r0[r2]
            int r0 = r5.k(r0)
            int r1 = r5.f13986r
        L2c:
            int[] r3 = r5.f13985q
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.f13984p
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.C1365e.l(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f13982n
            java.lang.String r1 = "<this>"
            C3.l.f(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f13983o
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.f13984p
            r0 = r0[r12]
            int r1 = r11.f13986r
            int r1 = r1 * 2
            int[] r2 = r11.f13985q
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2e
            int[] r0 = r11.f13985q
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.f13986r
            r6 = -1
            if (r4 <= r5) goto L3b
            int[] r0 = r11.f13985q
            r0[r1] = r2
            goto L6c
        L3b:
            int[] r5 = r11.f13985q
            r7 = r5[r0]
            if (r7 != 0) goto L44
            r5[r1] = r2
            goto L6c
        L44:
            if (r7 >= 0) goto L4b
            r5[r1] = r6
        L48:
            r1 = r0
            r4 = r2
            goto L65
        L4b:
            java.lang.Object[] r5 = r11.f13982n
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.k(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f13985q
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L65
            r9[r1] = r7
            int[] r4 = r11.f13984p
            r4[r8] = r1
            goto L48
        L65:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.f13985q
            r0[r1] = r6
        L6c:
            int[] r0 = r11.f13984p
            r0[r12] = r6
            int r12 = r11.f13990v
            int r12 = r12 + r6
            r11.f13990v = r12
            int r12 = r11.f13989u
            int r12 = r12 + 1
            r11.f13989u = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.C1365e.m(int):void");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        b();
        int a5 = a(obj);
        Object[] objArr = this.f13983o;
        if (objArr == null) {
            int length = this.f13982n.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            this.f13983o = objArr;
        }
        if (a5 >= 0) {
            objArr[a5] = obj2;
            return null;
        }
        int i5 = (-a5) - 1;
        Object obj3 = objArr[i5];
        objArr[i5] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        l.f(map, "from");
        b();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        h(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int a5 = a(entry.getKey());
            Object[] objArr = this.f13983o;
            if (objArr == null) {
                int length = this.f13982n.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.".toString());
                }
                objArr = new Object[length];
                this.f13983o = objArr;
            }
            if (a5 >= 0) {
                objArr[a5] = entry.getValue();
            } else {
                int i5 = (-a5) - 1;
                if (!l.a(entry.getValue(), objArr[i5])) {
                    objArr[i5] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        b();
        int i5 = i(obj);
        if (i5 < 0) {
            return null;
        }
        Object[] objArr = this.f13983o;
        l.c(objArr);
        Object obj2 = objArr[i5];
        m(i5);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f13990v;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f13990v * 3) + 2);
        sb.append("{");
        C1363c c1363c = new C1363c(this, 0);
        int i5 = 0;
        while (c1363c.hasNext()) {
            if (i5 > 0) {
                sb.append(", ");
            }
            int i6 = c1363c.f12714n;
            C1365e c1365e = (C1365e) c1363c.f12717q;
            if (i6 >= c1365e.f13987s) {
                throw new NoSuchElementException();
            }
            c1363c.f12714n = i6 + 1;
            c1363c.f12715o = i6;
            Object obj = c1365e.f13982n[i6];
            if (obj == c1365e) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = c1365e.f13983o;
            l.c(objArr);
            Object obj2 = objArr[c1363c.f12715o];
            if (obj2 == c1365e) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            c1363c.d();
            i5++;
        }
        sb.append("}");
        String sb2 = sb.toString();
        l.e(sb2, "toString(...)");
        return sb2;
    }

    @Override // java.util.Map
    public final Collection values() {
        j jVar = this.f13992x;
        if (jVar != null) {
            return jVar;
        }
        j jVar2 = new j(this);
        this.f13992x = jVar2;
        return jVar2;
    }
}
