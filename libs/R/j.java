package R;

import C3.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class j extends c implements Q.b {

    /* renamed from: o, reason: collision with root package name */
    public static final j f6915o = new j(new Object[0]);

    /* renamed from: n, reason: collision with root package name */
    public final Object[] f6916n;

    public j(Object[] objArr) {
        this.f6916n = objArr;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        return this.f6916n.length;
    }

    @Override // R.c
    public final c d(int i5, Object obj) {
        Object[] objArr = this.f6916n;
        android.support.v4.media.session.b.g(i5, objArr.length);
        if (i5 == objArr.length) {
            return e(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            AbstractC1304l.L(0, i5, 6, objArr, objArr2);
            AbstractC1304l.I(i5 + 1, i5, objArr.length, objArr, objArr2);
            objArr2[i5] = obj;
            return new j(objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        l.e(copyOf, "copyOf(this, size)");
        AbstractC1304l.I(i5 + 1, i5, objArr.length - 1, objArr, copyOf);
        copyOf[i5] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new f(copyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // R.c
    public final c e(Object obj) {
        Object[] objArr = this.f6916n;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new f(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 1);
        l.e(copyOf, "copyOf(this, newSize)");
        copyOf[objArr.length] = obj;
        return new j(copyOf);
    }

    @Override // R.c
    public final c g(Collection collection) {
        Object[] objArr = this.f6916n;
        if (collection.size() + objArr.length > 32) {
            g h5 = h();
            h5.addAll(collection);
            return h5.e();
        }
        Object[] copyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        l.e(copyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            copyOf[length] = it.next();
            length++;
        }
        return new j(copyOf);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        android.support.v4.media.session.b.f(i5, a());
        return this.f6916n[i5];
    }

    @Override // R.c
    public final g h() {
        return new g(this, null, this.f6916n, 0);
    }

    @Override // R.c
    public final c i(b bVar) {
        Object[] objArr = this.f6916n;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArr2 = objArr;
        boolean z4 = false;
        for (int i5 = 0; i5 < length2; i5++) {
            Object obj = objArr[i5];
            if (((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (!z4) {
                    objArr2 = Arrays.copyOf(objArr, objArr.length);
                    l.e(objArr2, "copyOf(this, size)");
                    z4 = true;
                    length = i5;
                }
            } else if (z4) {
                objArr2[length] = obj;
                length++;
            }
        }
        return length == objArr.length ? this : length == 0 ? f6915o : new j(AbstractC1304l.N(objArr2, 0, length));
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final int indexOf(Object obj) {
        return AbstractC1304l.S(this.f6916n, obj);
    }

    @Override // R.c
    public final c j(int i5) {
        Object[] objArr = this.f6916n;
        android.support.v4.media.session.b.f(i5, objArr.length);
        if (objArr.length == 1) {
            return f6915o;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length - 1);
        l.e(copyOf, "copyOf(this, newSize)");
        AbstractC1304l.I(i5, i5 + 1, objArr.length, objArr, copyOf);
        return new j(copyOf);
    }

    @Override // R.c
    public final c k(int i5, Object obj) {
        android.support.v4.media.session.b.f(i5, a());
        Object[] objArr = this.f6916n;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        l.e(copyOf, "copyOf(this, size)");
        copyOf[i5] = obj;
        return new j(copyOf);
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f6916n;
        l.f(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i5 = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i5 < 0) {
                    return -1;
                }
                length = i5;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i6 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i6 < 0) {
                    return -1;
                }
                length2 = i6;
            }
        }
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final ListIterator listIterator(int i5) {
        android.support.v4.media.session.b.g(i5, a());
        return new d(this.f6916n, i5, a());
    }
}
