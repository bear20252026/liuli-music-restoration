package f3;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import m4.l;

/* renamed from: f3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0711b extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final int[] f9550n;

    /* renamed from: o, reason: collision with root package name */
    public final int f9551o;

    /* renamed from: p, reason: collision with root package name */
    public final int f9552p;

    public C0711b(int[] iArr, int i5, int i6) {
        this.f9550n = iArr;
        this.f9551o = i5;
        this.f9552p = i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i5 = this.f9551o;
            while (true) {
                if (i5 >= this.f9552p) {
                    i5 = -1;
                    break;
                }
                if (this.f9550n[i5] == intValue) {
                    break;
                }
                i5++;
            }
            if (i5 != -1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0711b)) {
            return super.equals(obj);
        }
        C0711b c0711b = (C0711b) obj;
        int size = size();
        if (c0711b.size() != size) {
            return false;
        }
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f9550n[this.f9551o + i5] != c0711b.f9550n[c0711b.f9551o + i5]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        l.l(i5, size());
        return Integer.valueOf(this.f9550n[this.f9551o + i5]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i5 = 1;
        for (int i6 = this.f9551o; i6 < this.f9552p; i6++) {
            i5 = (i5 * 31) + this.f9550n[i6];
        }
        return i5;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i5 = this.f9551o;
            int i6 = i5;
            while (true) {
                if (i6 >= this.f9552p) {
                    i6 = -1;
                    break;
                }
                if (this.f9550n[i6] == intValue) {
                    break;
                }
                i6++;
            }
            if (i6 >= 0) {
                return i6 - i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i5;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i6 = this.f9552p;
            while (true) {
                i6--;
                i5 = this.f9551o;
                if (i6 < i5) {
                    i6 = -1;
                    break;
                }
                if (this.f9550n[i6] == intValue) {
                    break;
                }
            }
            if (i6 >= 0) {
                return i6 - i5;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        Integer num = (Integer) obj;
        l.l(i5, size());
        int i6 = this.f9551o + i5;
        int[] iArr = this.f9550n;
        int i7 = iArr[i6];
        num.getClass();
        iArr[i6] = num.intValue();
        return Integer.valueOf(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f9552p - this.f9551o;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i5, int i6) {
        l.o(i5, i6, size());
        if (i5 == i6) {
            return Collections.emptyList();
        }
        int i7 = this.f9551o;
        return new C0711b(this.f9550n, i5 + i7, i7 + i6);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f9550n;
        int i5 = this.f9551o;
        sb.append(iArr[i5]);
        while (true) {
            i5++;
            if (i5 >= this.f9552p) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i5]);
        }
    }
}
