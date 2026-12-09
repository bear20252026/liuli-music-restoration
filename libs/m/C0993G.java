package m;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import n.AbstractC1140a;
import p3.AbstractC1304l;

/* renamed from: m.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0993G {

    /* renamed from: n, reason: collision with root package name */
    public int[] f11542n;

    /* renamed from: o, reason: collision with root package name */
    public Object[] f11543o;

    /* renamed from: p, reason: collision with root package name */
    public int f11544p;

    public C0993G(int i5) {
        this.f11542n = i5 == 0 ? AbstractC1140a.f12704a : new int[i5];
        this.f11543o = i5 == 0 ? AbstractC1140a.f12706c : new Object[i5 << 1];
    }

    public final int a(Object obj) {
        int i5 = this.f11544p * 2;
        Object[] objArr = this.f11543o;
        if (obj == null) {
            for (int i6 = 1; i6 < i5; i6 += 2) {
                if (objArr[i6] == null) {
                    return i6 >> 1;
                }
            }
            return -1;
        }
        for (int i7 = 1; i7 < i5; i7 += 2) {
            if (obj.equals(objArr[i7])) {
                return i7 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i5, Object obj) {
        int i6 = this.f11544p;
        if (i6 == 0) {
            return -1;
        }
        int a5 = AbstractC1140a.a(this.f11542n, i6, i5);
        if (a5 < 0 || C3.l.a(obj, this.f11543o[a5 << 1])) {
            return a5;
        }
        int i7 = a5 + 1;
        while (i7 < i6 && this.f11542n[i7] == i5) {
            if (C3.l.a(obj, this.f11543o[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = a5 - 1; i8 >= 0 && this.f11542n[i8] == i5; i8--) {
            if (C3.l.a(obj, this.f11543o[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    public final void clear() {
        if (this.f11544p > 0) {
            this.f11542n = AbstractC1140a.f12704a;
            this.f11543o = AbstractC1140a.f12706c;
            this.f11544p = 0;
        }
        if (this.f11544p > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : b(obj.hashCode(), obj);
    }

    public final int e() {
        int i5 = this.f11544p;
        if (i5 == 0) {
            return -1;
        }
        int a5 = AbstractC1140a.a(this.f11542n, i5, 0);
        if (a5 < 0 || this.f11543o[a5 << 1] == null) {
            return a5;
        }
        int i6 = a5 + 1;
        while (i6 < i5 && this.f11542n[i6] == 0) {
            if (this.f11543o[i6 << 1] == null) {
                return i6;
            }
            i6++;
        }
        for (int i7 = a5 - 1; i7 >= 0 && this.f11542n[i7] == 0; i7--) {
            if (this.f11543o[i7 << 1] == null) {
                return i7;
            }
        }
        return ~i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C0993G) {
                int i5 = this.f11544p;
                if (i5 != ((C0993G) obj).f11544p) {
                    return false;
                }
                C0993G c0993g = (C0993G) obj;
                for (int i6 = 0; i6 < i5; i6++) {
                    Object g5 = g(i6);
                    Object j5 = j(i6);
                    Object obj2 = c0993g.get(g5);
                    if (j5 == null) {
                        if (obj2 != null || !c0993g.containsKey(g5)) {
                            return false;
                        }
                    } else if (!j5.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f11544p != ((Map) obj).size()) {
                return false;
            }
            int i7 = this.f11544p;
            for (int i8 = 0; i8 < i7; i8++) {
                Object g6 = g(i8);
                Object j6 = j(i8);
                Object obj3 = ((Map) obj).get(g6);
                if (j6 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(g6)) {
                        return false;
                    }
                } else if (!j6.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object g(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f11544p) {
            z4 = true;
        }
        if (z4) {
            return this.f11543o[i5 << 1];
        }
        AbstractC1140a.c("Expected index to be within 0..size()-1, but was " + i5);
        throw null;
    }

    public Object get(Object obj) {
        int d5 = d(obj);
        if (d5 >= 0) {
            return this.f11543o[(d5 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d5 = d(obj);
        return d5 >= 0 ? this.f11543o[(d5 << 1) + 1] : obj2;
    }

    public final Object h(int i5) {
        if (!(i5 >= 0 && i5 < this.f11544p)) {
            AbstractC1140a.c("Expected index to be within 0..size()-1, but was " + i5);
            throw null;
        }
        Object[] objArr = this.f11543o;
        int i6 = i5 << 1;
        Object obj = objArr[i6 + 1];
        int i7 = this.f11544p;
        if (i7 <= 1) {
            clear();
        } else {
            int i8 = i7 - 1;
            int[] iArr = this.f11542n;
            if (iArr.length <= 8 || i7 >= iArr.length / 3) {
                if (i5 < i8) {
                    int i9 = i5 + 1;
                    AbstractC1304l.H(i5, i9, i7, iArr, iArr);
                    Object[] objArr2 = this.f11543o;
                    AbstractC1304l.I(i6, i9 << 1, i7 << 1, objArr2, objArr2);
                }
                Object[] objArr3 = this.f11543o;
                int i10 = i8 << 1;
                objArr3[i10] = null;
                objArr3[i10 + 1] = null;
            } else {
                int i11 = i7 > 8 ? i7 + (i7 >> 1) : 8;
                int[] copyOf = Arrays.copyOf(iArr, i11);
                C3.l.e(copyOf, "copyOf(this, newSize)");
                this.f11542n = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f11543o, i11 << 1);
                C3.l.e(copyOf2, "copyOf(this, newSize)");
                this.f11543o = copyOf2;
                if (i7 != this.f11544p) {
                    throw new ConcurrentModificationException();
                }
                if (i5 > 0) {
                    AbstractC1304l.H(0, 0, i5, iArr, this.f11542n);
                    AbstractC1304l.I(0, 0, i6, objArr, this.f11543o);
                }
                if (i5 < i8) {
                    int i12 = i5 + 1;
                    AbstractC1304l.H(i5, i12, i7, iArr, this.f11542n);
                    AbstractC1304l.I(i6, i12 << 1, i7 << 1, objArr, this.f11543o);
                }
            }
            if (i7 != this.f11544p) {
                throw new ConcurrentModificationException();
            }
            this.f11544p = i8;
        }
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.f11542n;
        Object[] objArr = this.f11543o;
        int i5 = this.f11544p;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            Object obj = objArr[i6];
            i8 += (obj != null ? obj.hashCode() : 0) ^ iArr[i7];
            i7++;
            i6 += 2;
        }
        return i8;
    }

    public final Object i(int i5, Object obj) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f11544p) {
            z4 = true;
        }
        if (!z4) {
            AbstractC1140a.c("Expected index to be within 0..size()-1, but was " + i5);
            throw null;
        }
        int i6 = (i5 << 1) + 1;
        Object[] objArr = this.f11543o;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final boolean isEmpty() {
        return this.f11544p <= 0;
    }

    public final Object j(int i5) {
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f11544p) {
            z4 = true;
        }
        if (z4) {
            return this.f11543o[(i5 << 1) + 1];
        }
        AbstractC1140a.c("Expected index to be within 0..size()-1, but was " + i5);
        throw null;
    }

    public final Object put(Object obj, Object obj2) {
        int i5 = this.f11544p;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int b5 = obj != null ? b(hashCode, obj) : e();
        if (b5 >= 0) {
            int i6 = (b5 << 1) + 1;
            Object[] objArr = this.f11543o;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        int i7 = ~b5;
        int[] iArr = this.f11542n;
        if (i5 >= iArr.length) {
            int i8 = 8;
            if (i5 >= 8) {
                i8 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i8 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i8);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f11542n = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f11543o, i8 << 1);
            C3.l.e(copyOf2, "copyOf(this, newSize)");
            this.f11543o = copyOf2;
            if (i5 != this.f11544p) {
                throw new ConcurrentModificationException();
            }
        }
        if (i7 < i5) {
            int[] iArr2 = this.f11542n;
            int i9 = i7 + 1;
            AbstractC1304l.H(i9, i7, i5, iArr2, iArr2);
            Object[] objArr2 = this.f11543o;
            AbstractC1304l.I(i9 << 1, i7 << 1, this.f11544p << 1, objArr2, objArr2);
        }
        int i10 = this.f11544p;
        if (i5 == i10) {
            int[] iArr3 = this.f11542n;
            if (i7 < iArr3.length) {
                iArr3[i7] = hashCode;
                Object[] objArr3 = this.f11543o;
                int i11 = i7 << 1;
                objArr3[i11] = obj;
                objArr3[i11 + 1] = obj2;
                this.f11544p = i10 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int d5 = d(obj);
        if (d5 >= 0) {
            return h(d5);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d5 = d(obj);
        if (d5 >= 0) {
            return i(d5, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f11544p;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11544p * 28);
        sb.append('{');
        int i5 = this.f11544p;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object g5 = g(i6);
            if (g5 != sb) {
                sb.append(g5);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object j5 = j(i6);
            if (j5 != sb) {
                sb.append(j5);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final boolean remove(Object obj, Object obj2) {
        int d5 = d(obj);
        if (d5 < 0 || !C3.l.a(obj2, j(d5))) {
            return false;
        }
        h(d5);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d5 = d(obj);
        if (d5 < 0 || !C3.l.a(obj2, j(d5))) {
            return false;
        }
        i(d5, obj3);
        return true;
    }
}
