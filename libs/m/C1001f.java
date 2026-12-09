package m;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import n.AbstractC1140a;
import p3.AbstractC1304l;
import p3.AbstractC1306n;

/* renamed from: m.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1001f implements Collection, Set, D3.b, D3.f {

    /* renamed from: n, reason: collision with root package name */
    public int[] f11565n = AbstractC1140a.f12704a;

    /* renamed from: o, reason: collision with root package name */
    public Object[] f11566o = AbstractC1140a.f12706c;

    /* renamed from: p, reason: collision with root package name */
    public int f11567p;

    public C1001f(int i5) {
        if (i5 > 0) {
            AbstractC1008m.b(this, i5);
        }
    }

    public final Object a(int i5) {
        int i6 = this.f11567p;
        Object[] objArr = this.f11566o;
        Object obj = objArr[i5];
        if (i6 <= 1) {
            clear();
        } else {
            int i7 = i6 - 1;
            int[] iArr = this.f11565n;
            if (iArr.length <= 8 || i6 >= iArr.length / 3) {
                if (i5 < i7) {
                    int i8 = i5 + 1;
                    AbstractC1304l.H(i5, i8, i6, iArr, iArr);
                    Object[] objArr2 = this.f11566o;
                    AbstractC1304l.I(i5, i8, i6, objArr2, objArr2);
                }
                this.f11566o[i7] = null;
            } else {
                AbstractC1008m.b(this, i6 > 8 ? i6 + (i6 >> 1) : 8);
                if (i5 > 0) {
                    AbstractC1304l.K(0, i5, 6, iArr, this.f11565n);
                    AbstractC1304l.L(0, i5, 6, objArr, this.f11566o);
                }
                if (i5 < i7) {
                    int i9 = i5 + 1;
                    AbstractC1304l.H(i5, i9, i6, iArr, this.f11565n);
                    AbstractC1304l.I(i5, i9, i6, objArr, this.f11566o);
                }
            }
            if (i6 != this.f11567p) {
                throw new ConcurrentModificationException();
            }
            this.f11567p = i7;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i5;
        int c5;
        int i6 = this.f11567p;
        if (obj == null) {
            c5 = AbstractC1008m.c(this, null, 0);
            i5 = 0;
        } else {
            int hashCode = obj.hashCode();
            i5 = hashCode;
            c5 = AbstractC1008m.c(this, obj, hashCode);
        }
        if (c5 >= 0) {
            return false;
        }
        int i7 = ~c5;
        int[] iArr = this.f11565n;
        if (i6 >= iArr.length) {
            int i8 = 8;
            if (i6 >= 8) {
                i8 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i8 = 4;
            }
            Object[] objArr = this.f11566o;
            AbstractC1008m.b(this, i8);
            if (i6 != this.f11567p) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f11565n;
            if (!(iArr2.length == 0)) {
                AbstractC1304l.K(0, iArr.length, 6, iArr, iArr2);
                AbstractC1304l.L(0, objArr.length, 6, objArr, this.f11566o);
            }
        }
        if (i7 < i6) {
            int[] iArr3 = this.f11565n;
            int i9 = i7 + 1;
            AbstractC1304l.H(i9, i7, i6, iArr3, iArr3);
            Object[] objArr2 = this.f11566o;
            AbstractC1304l.I(i9, i7, i6, objArr2, objArr2);
        }
        int i10 = this.f11567p;
        if (i6 == i10) {
            int[] iArr4 = this.f11565n;
            if (i7 < iArr4.length) {
                iArr4[i7] = i5;
                this.f11566o[i7] = obj;
                this.f11567p = i10 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        C3.l.f(collection, "elements");
        int size = collection.size() + this.f11567p;
        int i5 = this.f11567p;
        int[] iArr = this.f11565n;
        boolean z4 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f11566o;
            AbstractC1008m.b(this, size);
            int i6 = this.f11567p;
            if (i6 > 0) {
                AbstractC1304l.K(0, i6, 6, iArr, this.f11565n);
                AbstractC1304l.L(0, this.f11567p, 6, objArr, this.f11566o);
            }
        }
        if (this.f11567p != i5) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z4 |= add(it.next());
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f11567p != 0) {
            this.f11565n = AbstractC1140a.f12704a;
            this.f11566o = AbstractC1140a.f12706c;
            this.f11567p = 0;
        }
        if (this.f11567p != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC1008m.c(this, null, 0) : AbstractC1008m.c(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        C3.l.f(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f11567p == ((Set) obj).size()) {
            try {
                int i5 = this.f11567p;
                for (int i6 = 0; i6 < i5; i6++) {
                    if (((Set) obj).contains(this.f11566o[i6])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f11565n;
        int i5 = this.f11567p;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += iArr[i7];
        }
        return i6;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f11567p <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0996a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int c5 = obj == null ? AbstractC1008m.c(this, null, 0) : AbstractC1008m.c(this, obj, obj.hashCode());
        if (c5 < 0) {
            return false;
        }
        a(c5);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        C3.l.f(collection, "elements");
        Iterator it = collection.iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            z4 |= remove(it.next());
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        C3.l.f(collection, "elements");
        boolean z4 = false;
        for (int i5 = this.f11567p - 1; -1 < i5; i5--) {
            if (!AbstractC1306n.i0(collection, this.f11566o[i5])) {
                a(i5);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f11567p;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return AbstractC1304l.N(this.f11566o, 0, this.f11567p);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11567p * 14);
        sb.append('{');
        int i5 = this.f11567p;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object obj = this.f11566o[i6];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        C3.l.f(objArr, "array");
        int i5 = this.f11567p;
        if (objArr.length < i5) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5);
        } else if (objArr.length > i5) {
            objArr[i5] = null;
        }
        AbstractC1304l.I(0, 0, this.f11567p, this.f11566o, objArr);
        return objArr;
    }
}
