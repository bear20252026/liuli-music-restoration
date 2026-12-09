package p3;

import f1.AbstractC0703a;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* renamed from: p3.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1290D extends AbstractC1297e implements RandomAccess {

    /* renamed from: n, reason: collision with root package name */
    public final Object[] f13616n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13617o;

    /* renamed from: p, reason: collision with root package name */
    public int f13618p;

    /* renamed from: q, reason: collision with root package name */
    public int f13619q;

    public C1290D(int i5, Object[] objArr) {
        this.f13616n = objArr;
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("ring buffer filled size should not be negative but it is ", i5).toString());
        }
        if (i5 <= objArr.length) {
            this.f13617o = objArr.length;
            this.f13619q = i5;
        } else {
            StringBuilder j5 = AbstractC0703a.j("ring buffer filled size: ", i5, " cannot be larger than the buffer size: ");
            j5.append(objArr.length);
            throw new IllegalArgumentException(j5.toString().toString());
        }
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        return this.f13619q;
    }

    public final void d(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("n shouldn't be negative but it is ", i5).toString());
        }
        if (i5 > this.f13619q) {
            StringBuilder j5 = AbstractC0703a.j("n shouldn't be greater than the buffer size: n = ", i5, ", size = ");
            j5.append(this.f13619q);
            throw new IllegalArgumentException(j5.toString().toString());
        }
        if (i5 > 0) {
            int i6 = this.f13618p;
            int i7 = this.f13617o;
            int i8 = (i6 + i5) % i7;
            Object[] objArr = this.f13616n;
            if (i6 > i8) {
                AbstractC1304l.O(i6, i7, null, objArr);
                Arrays.fill(objArr, 0, i8, (Object) null);
            } else {
                AbstractC1304l.O(i6, i8, null, objArr);
            }
            this.f13618p = i8;
            this.f13619q -= i5;
        }
    }

    @Override // java.util.List
    public final Object get(int i5) {
        int a5 = a();
        if (i5 < 0 || i5 >= a5) {
            throw new IndexOutOfBoundsException(B1.s.e(i5, a5, "index: ", ", size: "));
        }
        return this.f13616n[(this.f13618p + i5) % this.f13617o];
    }

    @Override // p3.AbstractC1297e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C1289C(this);
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        C3.l.f(objArr, "array");
        int length = objArr.length;
        int i5 = this.f13619q;
        if (length < i5) {
            objArr = Arrays.copyOf(objArr, i5);
            C3.l.e(objArr, "copyOf(...)");
        }
        int i6 = this.f13619q;
        int i7 = this.f13618p;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            objArr2 = this.f13616n;
            if (i9 >= i6 || i7 >= this.f13617o) {
                break;
            }
            objArr[i9] = objArr2[i7];
            i9++;
            i7++;
        }
        while (i9 < i6) {
            objArr[i9] = objArr2[i8];
            i9++;
            i8++;
        }
        e4.l.O(i6, objArr);
        return objArr;
    }
}
