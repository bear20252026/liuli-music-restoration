package p3;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: p3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1303k extends AbstractC1299g {

    /* renamed from: q, reason: collision with root package name */
    public static final Object[] f13640q = new Object[0];

    /* renamed from: n, reason: collision with root package name */
    public int f13641n;

    /* renamed from: o, reason: collision with root package name */
    public Object[] f13642o = f13640q;

    /* renamed from: p, reason: collision with root package name */
    public int f13643p;

    @Override // p3.AbstractC1299g
    public final int a() {
        return this.f13643p;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        int i6;
        int i7 = this.f13643p;
        if (i5 < 0 || i5 > i7) {
            throw new IndexOutOfBoundsException(B1.s.e(i5, i7, "index: ", ", size: "));
        }
        if (i5 == i7) {
            g(obj);
            return;
        }
        if (i5 == 0) {
            e(obj);
            return;
        }
        o();
        i(this.f13643p + 1);
        int n5 = n(this.f13641n + i5);
        int i8 = this.f13643p;
        if (i5 < ((i8 + 1) >> 1)) {
            if (n5 == 0) {
                Object[] objArr = this.f13642o;
                C3.l.f(objArr, "<this>");
                n5 = objArr.length;
            }
            int i9 = n5 - 1;
            int i10 = this.f13641n;
            if (i10 == 0) {
                Object[] objArr2 = this.f13642o;
                C3.l.f(objArr2, "<this>");
                i6 = objArr2.length - 1;
            } else {
                i6 = i10 - 1;
            }
            int i11 = this.f13641n;
            if (i9 >= i11) {
                Object[] objArr3 = this.f13642o;
                objArr3[i6] = objArr3[i11];
                AbstractC1304l.I(i11, i11 + 1, i9 + 1, objArr3, objArr3);
            } else {
                Object[] objArr4 = this.f13642o;
                AbstractC1304l.I(i11 - 1, i11, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.f13642o;
                objArr5[objArr5.length - 1] = objArr5[0];
                AbstractC1304l.I(0, 1, i9 + 1, objArr5, objArr5);
            }
            this.f13642o[i9] = obj;
            this.f13641n = i6;
        } else {
            int n6 = n(i8 + this.f13641n);
            if (n5 < n6) {
                Object[] objArr6 = this.f13642o;
                AbstractC1304l.I(n5 + 1, n5, n6, objArr6, objArr6);
            } else {
                Object[] objArr7 = this.f13642o;
                AbstractC1304l.I(1, 0, n6, objArr7, objArr7);
                Object[] objArr8 = this.f13642o;
                objArr8[0] = objArr8[objArr8.length - 1];
                AbstractC1304l.I(n5 + 1, n5, objArr8.length - 1, objArr8, objArr8);
            }
            this.f13642o[n5] = obj;
        }
        this.f13643p++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i5, Collection collection) {
        C3.l.f(collection, "elements");
        int i6 = this.f13643p;
        if (i5 >= 0 && i5 <= i6) {
            if (collection.isEmpty()) {
                return false;
            }
            if (i5 == this.f13643p) {
                return addAll(collection);
            }
            o();
            i(collection.size() + this.f13643p);
            int n5 = n(this.f13643p + this.f13641n);
            int n6 = n(this.f13641n + i5);
            int size = collection.size();
            if (i5 < ((this.f13643p + 1) >> 1)) {
                int i7 = this.f13641n;
                int i8 = i7 - size;
                if (n6 < i7) {
                    Object[] objArr = this.f13642o;
                    AbstractC1304l.I(i8, i7, objArr.length, objArr, objArr);
                    if (size >= n6) {
                        Object[] objArr2 = this.f13642o;
                        AbstractC1304l.I(objArr2.length - size, 0, n6, objArr2, objArr2);
                    } else {
                        Object[] objArr3 = this.f13642o;
                        AbstractC1304l.I(objArr3.length - size, 0, size, objArr3, objArr3);
                        Object[] objArr4 = this.f13642o;
                        AbstractC1304l.I(0, size, n6, objArr4, objArr4);
                    }
                } else if (i8 >= 0) {
                    Object[] objArr5 = this.f13642o;
                    AbstractC1304l.I(i8, i7, n6, objArr5, objArr5);
                } else {
                    Object[] objArr6 = this.f13642o;
                    i8 += objArr6.length;
                    int i9 = n6 - i7;
                    int length = objArr6.length - i8;
                    if (length >= i9) {
                        AbstractC1304l.I(i8, i7, n6, objArr6, objArr6);
                    } else {
                        AbstractC1304l.I(i8, i7, i7 + length, objArr6, objArr6);
                        Object[] objArr7 = this.f13642o;
                        AbstractC1304l.I(0, this.f13641n + length, n6, objArr7, objArr7);
                    }
                }
                this.f13641n = i8;
                h(l(n6 - size), collection);
            } else {
                int i10 = n6 + size;
                if (n6 < n5) {
                    int i11 = size + n5;
                    Object[] objArr8 = this.f13642o;
                    if (i11 <= objArr8.length) {
                        AbstractC1304l.I(i10, n6, n5, objArr8, objArr8);
                    } else if (i10 >= objArr8.length) {
                        AbstractC1304l.I(i10 - objArr8.length, n6, n5, objArr8, objArr8);
                    } else {
                        int length2 = n5 - (i11 - objArr8.length);
                        AbstractC1304l.I(0, length2, n5, objArr8, objArr8);
                        Object[] objArr9 = this.f13642o;
                        AbstractC1304l.I(i10, n6, length2, objArr9, objArr9);
                    }
                } else {
                    Object[] objArr10 = this.f13642o;
                    AbstractC1304l.I(size, 0, n5, objArr10, objArr10);
                    Object[] objArr11 = this.f13642o;
                    if (i10 >= objArr11.length) {
                        AbstractC1304l.I(i10 - objArr11.length, n6, objArr11.length, objArr11, objArr11);
                    } else {
                        AbstractC1304l.I(0, objArr11.length - size, objArr11.length, objArr11, objArr11);
                        Object[] objArr12 = this.f13642o;
                        AbstractC1304l.I(i10, n6, objArr12.length - size, objArr12, objArr12);
                    }
                }
                h(n6, collection);
            }
            return true;
        }
        throw new IndexOutOfBoundsException(B1.s.e(i5, i6, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            o();
            m(this.f13641n, n(a() + this.f13641n));
        }
        this.f13641n = 0;
        this.f13643p = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // p3.AbstractC1299g
    public final Object d(int i5) {
        int i6 = this.f13643p;
        if (i5 < 0 || i5 >= i6) {
            throw new IndexOutOfBoundsException(B1.s.e(i5, i6, "index: ", ", size: "));
        }
        if (i5 == AbstractC1307o.V(this)) {
            return q();
        }
        if (i5 == 0) {
            return p();
        }
        o();
        int n5 = n(this.f13641n + i5);
        Object[] objArr = this.f13642o;
        Object obj = objArr[n5];
        if (i5 < (this.f13643p >> 1)) {
            int i7 = this.f13641n;
            if (n5 >= i7) {
                AbstractC1304l.I(i7 + 1, i7, n5, objArr, objArr);
            } else {
                AbstractC1304l.I(1, 0, n5, objArr, objArr);
                Object[] objArr2 = this.f13642o;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i8 = this.f13641n;
                AbstractC1304l.I(i8 + 1, i8, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f13642o;
            int i9 = this.f13641n;
            objArr3[i9] = null;
            this.f13641n = j(i9);
        } else {
            int n6 = n(AbstractC1307o.V(this) + this.f13641n);
            if (n5 <= n6) {
                Object[] objArr4 = this.f13642o;
                AbstractC1304l.I(n5, n5 + 1, n6 + 1, objArr4, objArr4);
            } else {
                Object[] objArr5 = this.f13642o;
                AbstractC1304l.I(n5, n5 + 1, objArr5.length, objArr5, objArr5);
                Object[] objArr6 = this.f13642o;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC1304l.I(0, 1, n6 + 1, objArr6, objArr6);
            }
            this.f13642o[n6] = null;
        }
        this.f13643p--;
        return obj;
    }

    public final void e(Object obj) {
        o();
        i(this.f13643p + 1);
        int i5 = this.f13641n;
        if (i5 == 0) {
            Object[] objArr = this.f13642o;
            C3.l.f(objArr, "<this>");
            i5 = objArr.length;
        }
        int i6 = i5 - 1;
        this.f13641n = i6;
        this.f13642o[i6] = obj;
        this.f13643p++;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f13642o[this.f13641n];
    }

    public final void g(Object obj) {
        o();
        i(a() + 1);
        this.f13642o[n(a() + this.f13641n)] = obj;
        this.f13643p = a() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        int a5 = a();
        if (i5 < 0 || i5 >= a5) {
            throw new IndexOutOfBoundsException(B1.s.e(i5, a5, "index: ", ", size: "));
        }
        return this.f13642o[n(this.f13641n + i5)];
    }

    public final void h(int i5, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f13642o.length;
        while (i5 < length && it.hasNext()) {
            this.f13642o[i5] = it.next();
            i5++;
        }
        int i6 = this.f13641n;
        for (int i7 = 0; i7 < i6 && it.hasNext(); i7++) {
            this.f13642o[i7] = it.next();
        }
        this.f13643p = collection.size() + a();
    }

    public final void i(int i5) {
        if (i5 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f13642o;
        if (i5 <= objArr.length) {
            return;
        }
        if (objArr == f13640q) {
            if (i5 < 10) {
                i5 = 10;
            }
            this.f13642o = new Object[i5];
            return;
        }
        int length = objArr.length;
        int i6 = length + (length >> 1);
        if (i6 - i5 < 0) {
            i6 = i5;
        }
        if (i6 - 2147483639 > 0) {
            i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i6];
        AbstractC1304l.I(0, this.f13641n, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.f13642o;
        int length2 = objArr3.length;
        int i7 = this.f13641n;
        AbstractC1304l.I(length2 - i7, 0, i7, objArr3, objArr2);
        this.f13641n = 0;
        this.f13642o = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i5;
        int n5 = n(a() + this.f13641n);
        int i6 = this.f13641n;
        if (i6 < n5) {
            while (i6 < n5) {
                if (C3.l.a(obj, this.f13642o[i6])) {
                    i5 = this.f13641n;
                } else {
                    i6++;
                }
            }
            return -1;
        }
        if (i6 < n5) {
            return -1;
        }
        int length = this.f13642o.length;
        while (true) {
            if (i6 >= length) {
                for (int i7 = 0; i7 < n5; i7++) {
                    if (C3.l.a(obj, this.f13642o[i7])) {
                        i6 = i7 + this.f13642o.length;
                        i5 = this.f13641n;
                    }
                }
                return -1;
            }
            if (C3.l.a(obj, this.f13642o[i6])) {
                i5 = this.f13641n;
                break;
            }
            i6++;
        }
        return i6 - i5;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final int j(int i5) {
        C3.l.f(this.f13642o, "<this>");
        if (i5 == r0.length - 1) {
            return 0;
        }
        return i5 + 1;
    }

    public final Object k() {
        if (isEmpty()) {
            return null;
        }
        return this.f13642o[n(AbstractC1307o.V(this) + this.f13641n)];
    }

    public final int l(int i5) {
        return i5 < 0 ? i5 + this.f13642o.length : i5;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f13642o[n(AbstractC1307o.V(this) + this.f13641n)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i5;
        int n5 = n(this.f13643p + this.f13641n);
        int i6 = this.f13641n;
        if (i6 < n5) {
            length = n5 - 1;
            if (i6 <= length) {
                while (!C3.l.a(obj, this.f13642o[length])) {
                    if (length != i6) {
                        length--;
                    }
                }
                i5 = this.f13641n;
                return length - i5;
            }
            return -1;
        }
        if (i6 > n5) {
            int i7 = n5 - 1;
            while (true) {
                if (-1 >= i7) {
                    Object[] objArr = this.f13642o;
                    C3.l.f(objArr, "<this>");
                    length = objArr.length - 1;
                    int i8 = this.f13641n;
                    if (i8 <= length) {
                        while (!C3.l.a(obj, this.f13642o[length])) {
                            if (length != i8) {
                                length--;
                            }
                        }
                        i5 = this.f13641n;
                    }
                } else {
                    if (C3.l.a(obj, this.f13642o[i7])) {
                        length = i7 + this.f13642o.length;
                        i5 = this.f13641n;
                        break;
                    }
                    i7--;
                }
            }
        }
        return -1;
    }

    public final void m(int i5, int i6) {
        if (i5 < i6) {
            AbstractC1304l.O(i5, i6, null, this.f13642o);
            return;
        }
        Object[] objArr = this.f13642o;
        AbstractC1304l.O(i5, objArr.length, null, objArr);
        AbstractC1304l.O(0, i6, null, this.f13642o);
    }

    public final int n(int i5) {
        Object[] objArr = this.f13642o;
        return i5 >= objArr.length ? i5 - objArr.length : i5;
    }

    public final void o() {
        ((AbstractList) this).modCount++;
    }

    public final Object p() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        o();
        Object[] objArr = this.f13642o;
        int i5 = this.f13641n;
        Object obj = objArr[i5];
        objArr[i5] = null;
        this.f13641n = j(i5);
        this.f13643p = a() - 1;
        return obj;
    }

    public final Object q() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        o();
        int n5 = n(AbstractC1307o.V(this) + this.f13641n);
        Object[] objArr = this.f13642o;
        Object obj = objArr[n5];
        objArr[n5] = null;
        this.f13643p = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        d(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int n5;
        C3.l.f(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f13642o.length != 0) {
            int n6 = n(a() + this.f13641n);
            int i5 = this.f13641n;
            if (i5 < n6) {
                n5 = i5;
                while (i5 < n6) {
                    Object obj = this.f13642o[i5];
                    if (!collection.contains(obj)) {
                        this.f13642o[n5] = obj;
                        n5++;
                    } else {
                        z4 = true;
                    }
                    i5++;
                }
                AbstractC1304l.O(n5, n6, null, this.f13642o);
            } else {
                int length = this.f13642o.length;
                boolean z5 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr = this.f13642o;
                    Object obj2 = objArr[i5];
                    objArr[i5] = null;
                    if (!collection.contains(obj2)) {
                        this.f13642o[i6] = obj2;
                        i6++;
                    } else {
                        z5 = true;
                    }
                    i5++;
                }
                n5 = n(i6);
                for (int i7 = 0; i7 < n6; i7++) {
                    Object[] objArr2 = this.f13642o;
                    Object obj3 = objArr2[i7];
                    objArr2[i7] = null;
                    if (!collection.contains(obj3)) {
                        this.f13642o[n5] = obj3;
                        n5 = j(n5);
                    } else {
                        z5 = true;
                    }
                }
                z4 = z5;
            }
            if (z4) {
                o();
                this.f13643p = l(n5 - this.f13641n);
            }
        }
        return z4;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i5, int i6) {
        e3.g.v(i5, i6, this.f13643p);
        int i7 = i6 - i5;
        if (i7 == 0) {
            return;
        }
        if (i7 == this.f13643p) {
            clear();
            return;
        }
        if (i7 == 1) {
            d(i5);
            return;
        }
        o();
        if (i5 < this.f13643p - i6) {
            int n5 = n((i5 - 1) + this.f13641n);
            int n6 = n((i6 - 1) + this.f13641n);
            while (i5 > 0) {
                int i8 = n5 + 1;
                int min = Math.min(i5, Math.min(i8, n6 + 1));
                Object[] objArr = this.f13642o;
                int i9 = n6 - min;
                int i10 = n5 - min;
                AbstractC1304l.I(i9 + 1, i10 + 1, i8, objArr, objArr);
                n5 = l(i10);
                n6 = l(i9);
                i5 -= min;
            }
            int n7 = n(this.f13641n + i7);
            m(this.f13641n, n7);
            this.f13641n = n7;
        } else {
            int n8 = n(this.f13641n + i6);
            int n9 = n(this.f13641n + i5);
            int i11 = this.f13643p;
            while (true) {
                i11 -= i6;
                if (i11 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f13642o;
                i6 = Math.min(i11, Math.min(objArr2.length - n8, objArr2.length - n9));
                Object[] objArr3 = this.f13642o;
                int i12 = n8 + i6;
                AbstractC1304l.I(n9, n8, i12, objArr3, objArr3);
                n8 = n(i12);
                n9 = n(n9 + i6);
            }
            int n10 = n(this.f13643p + this.f13641n);
            m(l(n10 - i7), n10);
        }
        this.f13643p -= i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int n5;
        C3.l.f(collection, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.f13642o.length != 0) {
            int n6 = n(a() + this.f13641n);
            int i5 = this.f13641n;
            if (i5 < n6) {
                n5 = i5;
                while (i5 < n6) {
                    Object obj = this.f13642o[i5];
                    if (collection.contains(obj)) {
                        this.f13642o[n5] = obj;
                        n5++;
                    } else {
                        z4 = true;
                    }
                    i5++;
                }
                AbstractC1304l.O(n5, n6, null, this.f13642o);
            } else {
                int length = this.f13642o.length;
                boolean z5 = false;
                int i6 = i5;
                while (i5 < length) {
                    Object[] objArr = this.f13642o;
                    Object obj2 = objArr[i5];
                    objArr[i5] = null;
                    if (collection.contains(obj2)) {
                        this.f13642o[i6] = obj2;
                        i6++;
                    } else {
                        z5 = true;
                    }
                    i5++;
                }
                n5 = n(i6);
                for (int i7 = 0; i7 < n6; i7++) {
                    Object[] objArr2 = this.f13642o;
                    Object obj3 = objArr2[i7];
                    objArr2[i7] = null;
                    if (collection.contains(obj3)) {
                        this.f13642o[n5] = obj3;
                        n5 = j(n5);
                    } else {
                        z5 = true;
                    }
                }
                z4 = z5;
            }
            if (z4) {
                o();
                this.f13643p = l(n5 - this.f13641n);
            }
        }
        return z4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        int a5 = a();
        if (i5 < 0 || i5 >= a5) {
            throw new IndexOutOfBoundsException(B1.s.e(i5, a5, "index: ", ", size: "));
        }
        int n5 = n(this.f13641n + i5);
        Object[] objArr = this.f13642o;
        Object obj2 = objArr[n5];
        objArr[n5] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        C3.l.f(objArr, "array");
        int length = objArr.length;
        int i5 = this.f13643p;
        if (length < i5) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i5);
            C3.l.d(newInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) newInstance;
        }
        int n5 = n(this.f13643p + this.f13641n);
        int i6 = this.f13641n;
        if (i6 < n5) {
            AbstractC1304l.L(i6, n5, 2, this.f13642o, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f13642o;
            AbstractC1304l.I(0, this.f13641n, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.f13642o;
            AbstractC1304l.I(objArr3.length - this.f13641n, 0, n5, objArr3, objArr);
        }
        e4.l.O(this.f13643p, objArr);
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        C3.l.f(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        o();
        i(collection.size() + a());
        h(n(a() + this.f13641n), collection);
        return true;
    }
}
