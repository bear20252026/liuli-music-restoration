package P;

import C3.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p3.AbstractC1304l;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class d implements RandomAccess {

    /* renamed from: n, reason: collision with root package name */
    public Object[] f6365n;

    /* renamed from: o, reason: collision with root package name */
    public a f6366o;

    /* renamed from: p, reason: collision with root package name */
    public int f6367p = 0;

    public d(Object[] objArr) {
        this.f6365n = objArr;
    }

    public final void a(int i5, Object obj) {
        i(this.f6367p + 1);
        Object[] objArr = this.f6365n;
        int i6 = this.f6367p;
        if (i5 != i6) {
            AbstractC1304l.I(i5 + 1, i5, i6, objArr, objArr);
        }
        objArr[i5] = obj;
        this.f6367p++;
    }

    public final void b(Object obj) {
        i(this.f6367p + 1);
        Object[] objArr = this.f6365n;
        int i5 = this.f6367p;
        objArr[i5] = obj;
        this.f6367p = i5 + 1;
    }

    public final void c(int i5, d dVar) {
        if (dVar.k()) {
            return;
        }
        i(this.f6367p + dVar.f6367p);
        Object[] objArr = this.f6365n;
        int i6 = this.f6367p;
        if (i5 != i6) {
            AbstractC1304l.I(dVar.f6367p + i5, i5, i6, objArr, objArr);
        }
        AbstractC1304l.I(i5, 0, dVar.f6367p, dVar.f6365n, objArr);
        this.f6367p += dVar.f6367p;
    }

    public final void d(int i5, List list) {
        if (list.isEmpty()) {
            return;
        }
        i(list.size() + this.f6367p);
        Object[] objArr = this.f6365n;
        if (i5 != this.f6367p) {
            AbstractC1304l.I(list.size() + i5, i5, this.f6367p, objArr, objArr);
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            objArr[i5 + i6] = list.get(i6);
        }
        this.f6367p = list.size() + this.f6367p;
    }

    public final boolean e(int i5, Collection collection) {
        int i6 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        i(collection.size() + this.f6367p);
        Object[] objArr = this.f6365n;
        if (i5 != this.f6367p) {
            AbstractC1304l.I(collection.size() + i5, i5, this.f6367p, objArr, objArr);
        }
        for (Object obj : collection) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC1307o.b0();
                throw null;
            }
            objArr[i6 + i5] = obj;
            i6 = i7;
        }
        this.f6367p = collection.size() + this.f6367p;
        return true;
    }

    public final List f() {
        a aVar = this.f6366o;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f6366o = aVar2;
        return aVar2;
    }

    public final void g() {
        Object[] objArr = this.f6365n;
        int i5 = this.f6367p;
        while (true) {
            i5--;
            if (-1 >= i5) {
                this.f6367p = 0;
                return;
            }
            objArr[i5] = null;
        }
    }

    public final boolean h(Object obj) {
        int i5 = this.f6367p - 1;
        if (i5 >= 0) {
            for (int i6 = 0; !l.a(this.f6365n[i6], obj); i6++) {
                if (i6 != i5) {
                }
            }
            return true;
        }
        return false;
    }

    public final void i(int i5) {
        Object[] objArr = this.f6365n;
        if (objArr.length < i5) {
            Object[] copyOf = Arrays.copyOf(objArr, Math.max(i5, objArr.length * 2));
            l.e(copyOf, "copyOf(this, newSize)");
            this.f6365n = copyOf;
        }
    }

    public final int j(Object obj) {
        int i5 = this.f6367p;
        if (i5 <= 0) {
            return -1;
        }
        Object[] objArr = this.f6365n;
        int i6 = 0;
        while (!l.a(obj, objArr[i6])) {
            i6++;
            if (i6 >= i5) {
                return -1;
            }
        }
        return i6;
    }

    public final boolean k() {
        return this.f6367p == 0;
    }

    public final boolean l() {
        return this.f6367p != 0;
    }

    public final boolean m(Object obj) {
        int j5 = j(obj);
        if (j5 < 0) {
            return false;
        }
        n(j5);
        return true;
    }

    public final Object n(int i5) {
        Object[] objArr = this.f6365n;
        Object obj = objArr[i5];
        int i6 = this.f6367p;
        if (i5 != i6 - 1) {
            AbstractC1304l.I(i5, i5 + 1, i6, objArr, objArr);
        }
        int i7 = this.f6367p - 1;
        this.f6367p = i7;
        objArr[i7] = null;
        return obj;
    }

    public final void o(int i5, int i6) {
        if (i6 > i5) {
            int i7 = this.f6367p;
            if (i6 < i7) {
                Object[] objArr = this.f6365n;
                AbstractC1304l.I(i5, i6, i7, objArr, objArr);
            }
            int i8 = this.f6367p;
            int i9 = i8 - (i6 - i5);
            int i10 = i8 - 1;
            if (i9 <= i10) {
                int i11 = i9;
                while (true) {
                    this.f6365n[i11] = null;
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f6367p = i9;
        }
    }

    public final void p(Comparator comparator) {
        Object[] objArr = this.f6365n;
        int i5 = this.f6367p;
        l.f(objArr, "<this>");
        Arrays.sort(objArr, 0, i5, comparator);
    }
}
