package R;

import C3.l;
import N.C0346d;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p3.AbstractC1299g;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class g extends AbstractC1299g implements Collection, D3.b {

    /* renamed from: n, reason: collision with root package name */
    public c f6901n;

    /* renamed from: o, reason: collision with root package name */
    public Object[] f6902o;

    /* renamed from: p, reason: collision with root package name */
    public Object[] f6903p;

    /* renamed from: q, reason: collision with root package name */
    public int f6904q;

    /* renamed from: r, reason: collision with root package name */
    public U.b f6905r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public Object[] f6906s;

    /* renamed from: t, reason: collision with root package name */
    public Object[] f6907t;

    /* renamed from: u, reason: collision with root package name */
    public int f6908u;

    /* JADX WARN: Type inference failed for: r4v1, types: [U.b, java.lang.Object] */
    public g(c cVar, Object[] objArr, Object[] objArr2, int i5) {
        this.f6901n = cVar;
        this.f6902o = objArr;
        this.f6903p = objArr2;
        this.f6904q = i5;
        this.f6906s = objArr;
        this.f6907t = objArr2;
        this.f6908u = cVar.size();
    }

    public static void g(Object[] objArr, int i5, Iterator it) {
        while (i5 < 32 && it.hasNext()) {
            objArr[i5] = it.next();
            i5++;
        }
    }

    public final int A(B3.c cVar, int i5, e eVar) {
        int z4 = z(cVar, this.f6907t, i5, eVar);
        if (z4 == i5) {
            return i5;
        }
        Object obj = eVar.f6896a;
        l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, z4, i5, (Object) null);
        this.f6907t = objArr;
        this.f6908u -= i5 - z4;
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r0 != r10) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if (A(r19, r10, r11) != r10) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        r14 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B(B3.c r19) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R.g.B(B3.c):boolean");
    }

    public final Object[] C(Object[] objArr, int i5, int i6, e eVar) {
        int g02 = J2.a.g0(i6, i5);
        if (i5 == 0) {
            Object obj = objArr[g02];
            Object[] n5 = n(objArr);
            AbstractC1304l.I(g02, g02 + 1, 32, objArr, n5);
            n5[31] = eVar.f6896a;
            eVar.f6896a = obj;
            return n5;
        }
        int g03 = objArr[31] == null ? J2.a.g0(E() - 1, i5) : 31;
        Object[] n6 = n(objArr);
        int i7 = i5 - 5;
        int i8 = g02 + 1;
        if (i8 <= g03) {
            while (true) {
                Object obj2 = n6[g03];
                l.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                n6[g03] = C((Object[]) obj2, i7, 0, eVar);
                if (g03 == i8) {
                    break;
                }
                g03--;
            }
        }
        Object obj3 = n6[g02];
        l.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        n6[g02] = C((Object[]) obj3, i7, i6, eVar);
        return n6;
    }

    public final Object D(Object[] objArr, int i5, int i6, int i7) {
        int i8 = this.f6908u - i5;
        if (i8 == 1) {
            Object obj = this.f6907t[0];
            t(objArr, i5, i6);
            return obj;
        }
        Object[] objArr2 = this.f6907t;
        Object obj2 = objArr2[i7];
        Object[] n5 = n(objArr2);
        AbstractC1304l.I(i7, i7 + 1, i8, objArr2, n5);
        n5[i8 - 1] = null;
        this.f6906s = objArr;
        this.f6907t = n5;
        this.f6908u = (i5 + i8) - 1;
        this.f6904q = i6;
        return obj2;
    }

    public final int E() {
        int i5 = this.f6908u;
        if (i5 <= 32) {
            return 0;
        }
        return (i5 - 1) & (-32);
    }

    public final Object[] F(Object[] objArr, int i5, int i6, Object obj, e eVar) {
        int g02 = J2.a.g0(i6, i5);
        Object[] n5 = n(objArr);
        if (i5 != 0) {
            Object obj2 = n5[g02];
            l.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            n5[g02] = F((Object[]) obj2, i5 - 5, i6, obj, eVar);
            return n5;
        }
        if (n5 != objArr) {
            ((AbstractList) this).modCount++;
        }
        eVar.f6896a = n5[g02];
        n5[g02] = obj;
        return n5;
    }

    public final void G(Collection collection, int i5, Object[] objArr, int i6, Object[][] objArr2, int i7, Object[] objArr3) {
        Object[] p4;
        if (i7 < 1) {
            C0346d.a0("requires at least one nullBuffer");
            throw null;
        }
        Object[] n5 = n(objArr);
        objArr2[0] = n5;
        int i8 = i5 & 31;
        int size = ((collection.size() + i5) - 1) & 31;
        int i9 = (i6 - i8) + size;
        if (i9 < 32) {
            AbstractC1304l.I(size + 1, i8, i6, n5, objArr3);
        } else {
            int i10 = i9 - 31;
            if (i7 == 1) {
                p4 = n5;
            } else {
                p4 = p();
                i7--;
                objArr2[i7] = p4;
            }
            int i11 = i6 - i10;
            AbstractC1304l.I(0, i11, i6, n5, objArr3);
            AbstractC1304l.I(size + 1, i8, i11, n5, p4);
            objArr3 = p4;
        }
        Iterator it = collection.iterator();
        g(n5, i8, it);
        for (int i12 = 1; i12 < i7; i12++) {
            Object[] p5 = p();
            g(p5, 0, it);
            objArr2[i12] = p5;
        }
        g(objArr3, 0, it);
    }

    public final int H() {
        int i5 = this.f6908u;
        return i5 <= 32 ? i5 : i5 - ((i5 - 1) & (-32));
    }

    @Override // p3.AbstractC1299g
    public final int a() {
        return this.f6908u;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        android.support.v4.media.session.b.g(i5, a());
        if (i5 == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int E4 = E();
        if (i5 >= E4) {
            k(i5 - E4, obj, this.f6906s);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.f6906s;
        l.c(objArr);
        k(0, eVar.f6896a, j(objArr, this.f6904q, i5, obj, eVar));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection collection) {
        Object[] p4;
        android.support.v4.media.session.b.g(i5, this.f6908u);
        if (i5 == this.f6908u) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i6 = (i5 >> 5) << 5;
        int size = ((collection.size() + (this.f6908u - i6)) - 1) / 32;
        if (size == 0) {
            int i7 = i5 & 31;
            int size2 = ((collection.size() + i5) - 1) & 31;
            Object[] objArr = this.f6907t;
            Object[] n5 = n(objArr);
            AbstractC1304l.I(size2 + 1, i7, H(), objArr, n5);
            g(n5, i7, collection.iterator());
            this.f6907t = n5;
            this.f6908u = collection.size() + this.f6908u;
            return true;
        }
        Object[][] objArr2 = new Object[size];
        int H = H();
        int size3 = collection.size() + this.f6908u;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i5 >= E()) {
            p4 = p();
            G(collection, i5, this.f6907t, H, objArr2, size, p4);
        } else if (size3 > H) {
            int i8 = size3 - H;
            p4 = o(i8, this.f6907t);
            i(collection, i5, i8, objArr2, size, p4);
        } else {
            Object[] objArr3 = this.f6907t;
            p4 = p();
            int i9 = H - size3;
            AbstractC1304l.I(0, i9, H, objArr3, p4);
            int i10 = 32 - i9;
            Object[] o5 = o(i10, this.f6907t);
            int i11 = size - 1;
            objArr2[i11] = o5;
            i(collection, i5, i10, objArr2, i11, o5);
        }
        this.f6906s = v(this.f6906s, i6, objArr2);
        this.f6907t = p4;
        this.f6908u = collection.size() + this.f6908u;
        return true;
    }

    @Override // p3.AbstractC1299g
    public final Object d(int i5) {
        android.support.v4.media.session.b.f(i5, a());
        ((AbstractList) this).modCount++;
        int E4 = E();
        if (i5 >= E4) {
            return D(this.f6906s, E4, this.f6904q, i5 - E4);
        }
        e eVar = new e(this.f6907t[0]);
        Object[] objArr = this.f6906s;
        l.c(objArr);
        D(C(objArr, this.f6904q, i5, eVar), E4, this.f6904q, 0);
        return eVar.f6896a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [U.b, java.lang.Object] */
    public final c e() {
        c fVar;
        Object[] objArr = this.f6906s;
        if (objArr == this.f6902o && this.f6907t == this.f6903p) {
            fVar = this.f6901n;
        } else {
            this.f6905r = new Object();
            this.f6902o = objArr;
            Object[] objArr2 = this.f6907t;
            this.f6903p = objArr2;
            if (objArr != null) {
                l.c(objArr);
                fVar = new f(objArr, this.f6907t, a(), this.f6904q);
            } else if (objArr2.length == 0) {
                fVar = j.f6915o;
            } else {
                Object[] copyOf = Arrays.copyOf(this.f6907t, a());
                l.e(copyOf, "copyOf(this, newSize)");
                fVar = new j(copyOf);
            }
        }
        this.f6901n = fVar;
        return fVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        Object[] objArr;
        android.support.v4.media.session.b.f(i5, a());
        if (E() <= i5) {
            objArr = this.f6907t;
        } else {
            objArr = this.f6906s;
            l.c(objArr);
            for (int i6 = this.f6904q; i6 > 0; i6 -= 5) {
                Object obj = objArr[J2.a.g0(i5, i6)];
                l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i5 & 31];
    }

    public final int h() {
        return ((AbstractList) this).modCount;
    }

    public final void i(Collection collection, int i5, int i6, Object[][] objArr, int i7, Object[] objArr2) {
        if (this.f6906s == null) {
            throw new IllegalStateException("root is null".toString());
        }
        int i8 = i5 >> 5;
        a m2 = m(E() >> 5);
        int i9 = i7;
        Object[] objArr3 = objArr2;
        while (m2.f6890n - 1 != i8) {
            Object[] objArr4 = (Object[]) m2.previous();
            AbstractC1304l.I(0, 32 - i6, 32, objArr4, objArr3);
            objArr3 = o(i6, objArr4);
            i9--;
            objArr[i9] = objArr3;
        }
        Object[] objArr5 = (Object[]) m2.previous();
        int E4 = i7 - (((E() >> 5) - 1) - i8);
        if (E4 < i7) {
            objArr2 = objArr[E4];
            l.c(objArr2);
        }
        G(collection, i5, objArr5, 32, objArr, E4, objArr2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object[] j(Object[] objArr, int i5, int i6, Object obj, e eVar) {
        Object obj2;
        int g02 = J2.a.g0(i6, i5);
        if (i5 == 0) {
            eVar.f6896a = objArr[31];
            Object[] n5 = n(objArr);
            AbstractC1304l.I(g02 + 1, g02, 31, objArr, n5);
            n5[g02] = obj;
            return n5;
        }
        Object[] n6 = n(objArr);
        int i7 = i5 - 5;
        Object obj3 = n6[g02];
        l.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        n6[g02] = j((Object[]) obj3, i7, i6, obj, eVar);
        while (true) {
            g02++;
            if (g02 >= 32 || (obj2 = n6[g02]) == null) {
                break;
            }
            n6[g02] = j((Object[]) obj2, i7, 0, eVar.f6896a, eVar);
        }
        return n6;
    }

    public final void k(int i5, Object obj, Object[] objArr) {
        int H = H();
        Object[] n5 = n(this.f6907t);
        if (H >= 32) {
            Object[] objArr2 = this.f6907t;
            Object obj2 = objArr2[31];
            AbstractC1304l.I(i5 + 1, i5, 31, objArr2, n5);
            n5[i5] = obj;
            w(objArr, n5, q(obj2));
            return;
        }
        AbstractC1304l.I(i5 + 1, i5, H, this.f6907t, n5);
        n5[i5] = obj;
        this.f6906s = objArr;
        this.f6907t = n5;
        this.f6908u++;
    }

    public final boolean l(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f6905r;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        android.support.v4.media.session.b.g(i5, a());
        return new i(this, i5);
    }

    public final a m(int i5) {
        Object[] objArr = this.f6906s;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root".toString());
        }
        int E4 = E() >> 5;
        android.support.v4.media.session.b.g(i5, E4);
        int i6 = this.f6904q;
        return i6 == 0 ? new d(i5, objArr) : new k(objArr, i5, E4, i6 / 5);
    }

    public final Object[] n(Object[] objArr) {
        if (objArr == null) {
            return p();
        }
        if (l(objArr)) {
            return objArr;
        }
        Object[] p4 = p();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        AbstractC1304l.L(0, length, 6, objArr, p4);
        return p4;
    }

    public final Object[] o(int i5, Object[] objArr) {
        if (l(objArr)) {
            AbstractC1304l.I(i5, 0, 32 - i5, objArr, objArr);
            return objArr;
        }
        Object[] p4 = p();
        AbstractC1304l.I(i5, 0, 32 - i5, objArr, p4);
        return p4;
    }

    public final Object[] p() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f6905r;
        return objArr;
    }

    public final Object[] q(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f6905r;
        return objArr;
    }

    public final Object[] r(Object[] objArr, int i5, int i6) {
        if (!(i6 >= 0)) {
            C0346d.a0("shift should be positive");
            throw null;
        }
        if (i6 == 0) {
            return objArr;
        }
        int g02 = J2.a.g0(i5, i6);
        Object obj = objArr[g02];
        l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object r5 = r((Object[]) obj, i5, i6 - 5);
        if (g02 < 31) {
            int i7 = g02 + 1;
            if (objArr[i7] != null) {
                if (l(objArr)) {
                    Arrays.fill(objArr, i7, 32, (Object) null);
                }
                Object[] p4 = p();
                AbstractC1304l.I(0, 0, i7, objArr, p4);
                objArr = p4;
            }
        }
        if (r5 == objArr[g02]) {
            return objArr;
        }
        Object[] n5 = n(objArr);
        n5[g02] = r5;
        return n5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return B(new b(1, collection));
    }

    public final Object[] s(Object[] objArr, int i5, int i6, e eVar) {
        Object[] s5;
        int g02 = J2.a.g0(i6 - 1, i5);
        if (i5 == 5) {
            eVar.f6896a = objArr[g02];
            s5 = null;
        } else {
            Object obj = objArr[g02];
            l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            s5 = s((Object[]) obj, i5 - 5, i6, eVar);
        }
        if (s5 == null && g02 == 0) {
            return null;
        }
        Object[] n5 = n(objArr);
        n5[g02] = s5;
        return n5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        android.support.v4.media.session.b.f(i5, a());
        if (E() > i5) {
            e eVar = new e(null);
            Object[] objArr = this.f6906s;
            l.c(objArr);
            this.f6906s = F(objArr, this.f6904q, i5, obj, eVar);
            return eVar.f6896a;
        }
        Object[] n5 = n(this.f6907t);
        if (n5 != this.f6907t) {
            ((AbstractList) this).modCount++;
        }
        int i6 = i5 & 31;
        Object obj2 = n5[i6];
        n5[i6] = obj;
        this.f6907t = n5;
        return obj2;
    }

    public final void t(Object[] objArr, int i5, int i6) {
        if (i6 == 0) {
            this.f6906s = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f6907t = objArr;
            this.f6908u = i5;
            this.f6904q = i6;
            return;
        }
        e eVar = new e(null);
        l.c(objArr);
        Object[] s5 = s(objArr, i6, i5, eVar);
        l.c(s5);
        Object obj = eVar.f6896a;
        l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f6907t = (Object[]) obj;
        this.f6908u = i5;
        if (s5[1] == null) {
            this.f6906s = (Object[]) s5[0];
            this.f6904q = i6 - 5;
        } else {
            this.f6906s = s5;
            this.f6904q = i6;
        }
    }

    public final Object[] u(Object[] objArr, int i5, int i6, Iterator it) {
        if (!it.hasNext()) {
            C0346d.a0("invalid buffersIterator");
            throw null;
        }
        if (!(i6 >= 0)) {
            C0346d.a0("negative shift");
            throw null;
        }
        if (i6 == 0) {
            return (Object[]) it.next();
        }
        Object[] n5 = n(objArr);
        int g02 = J2.a.g0(i5, i6);
        int i7 = i6 - 5;
        n5[g02] = u((Object[]) n5[g02], i5, i7, it);
        while (true) {
            g02++;
            if (g02 >= 32 || !it.hasNext()) {
                break;
            }
            n5[g02] = u((Object[]) n5[g02], 0, i7, it);
        }
        return n5;
    }

    public final Object[] v(Object[] objArr, int i5, Object[][] objArr2) {
        C3.b h5 = l.h(objArr2);
        int i6 = i5 >> 5;
        int i7 = this.f6904q;
        Object[] u4 = i6 < (1 << i7) ? u(objArr, i5, i7, h5) : n(objArr);
        while (h5.hasNext()) {
            this.f6904q += 5;
            u4 = q(u4);
            int i8 = this.f6904q;
            u(u4, 1 << i8, i8, h5);
        }
        return u4;
    }

    public final void w(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i5 = this.f6908u;
        int i6 = i5 >> 5;
        int i7 = this.f6904q;
        if (i6 > (1 << i7)) {
            this.f6906s = x(this.f6904q + 5, q(objArr), objArr2);
            this.f6907t = objArr3;
            this.f6904q += 5;
            this.f6908u++;
            return;
        }
        if (objArr == null) {
            this.f6906s = objArr2;
            this.f6907t = objArr3;
            this.f6908u = i5 + 1;
        } else {
            this.f6906s = x(i7, objArr, objArr2);
            this.f6907t = objArr3;
            this.f6908u++;
        }
    }

    public final Object[] x(int i5, Object[] objArr, Object[] objArr2) {
        int g02 = J2.a.g0(a() - 1, i5);
        Object[] n5 = n(objArr);
        if (i5 == 5) {
            n5[g02] = objArr2;
        } else {
            n5[g02] = x(i5 - 5, (Object[]) n5[g02], objArr2);
        }
        return n5;
    }

    public final int y(B3.c cVar, Object[] objArr, int i5, int i6, e eVar, ArrayList arrayList, ArrayList arrayList2) {
        if (l(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = eVar.f6896a;
        l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj2 = objArr[i7];
            if (!((Boolean) cVar.invoke(obj2)).booleanValue()) {
                if (i6 == 32) {
                    objArr3 = arrayList.isEmpty() ^ true ? (Object[]) arrayList.remove(arrayList.size() - 1) : p();
                    i6 = 0;
                }
                objArr3[i6] = obj2;
                i6++;
            }
        }
        eVar.f6896a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i6;
    }

    public final int z(B3.c cVar, Object[] objArr, int i5, e eVar) {
        Object[] objArr2 = objArr;
        int i6 = i5;
        boolean z4 = false;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                if (!z4) {
                    objArr2 = n(objArr);
                    z4 = true;
                    i6 = i7;
                }
            } else if (z4) {
                objArr2[i6] = obj;
                i6++;
            }
        }
        eVar.f6896a = objArr2;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int H = H();
        if (H < 32) {
            Object[] n5 = n(this.f6907t);
            n5[H] = obj;
            this.f6907t = n5;
            this.f6908u = a() + 1;
        } else {
            w(this.f6906s, this.f6907t, q(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int H = H();
        Iterator it = collection.iterator();
        if (32 - H >= collection.size()) {
            Object[] n5 = n(this.f6907t);
            g(n5, H, it);
            this.f6907t = n5;
            this.f6908u = collection.size() + this.f6908u;
        } else {
            int size = ((collection.size() + H) - 1) / 32;
            Object[][] objArr = new Object[size];
            Object[] n6 = n(this.f6907t);
            g(n6, H, it);
            objArr[0] = n6;
            for (int i5 = 1; i5 < size; i5++) {
                Object[] p4 = p();
                g(p4, 0, it);
                objArr[i5] = p4;
            }
            this.f6906s = v(this.f6906s, E(), objArr);
            Object[] p5 = p();
            g(p5, 0, it);
            this.f6907t = p5;
            this.f6908u = collection.size() + this.f6908u;
        }
        return true;
    }
}
