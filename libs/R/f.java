package R;

import C3.l;
import N.C0346d;
import java.util.Arrays;
import java.util.ListIterator;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class f extends c {

    /* renamed from: n, reason: collision with root package name */
    public final Object[] f6897n;

    /* renamed from: o, reason: collision with root package name */
    public final Object[] f6898o;

    /* renamed from: p, reason: collision with root package name */
    public final int f6899p;

    /* renamed from: q, reason: collision with root package name */
    public final int f6900q;

    public f(Object[] objArr, Object[] objArr2, int i5, int i6) {
        this.f6897n = objArr;
        this.f6898o = objArr2;
        this.f6899p = i5;
        this.f6900q = i6;
        if (a() > 32) {
            int length = objArr2.length;
            return;
        }
        C0346d.a0("Trie-based persistent vector should have at least 33 elements, got " + a());
        throw null;
    }

    public static Object[] m(Object[] objArr, int i5, int i6, Object obj, e eVar) {
        Object[] copyOf;
        int g02 = J2.a.g0(i6, i5);
        if (i5 == 0) {
            if (g02 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                l.e(copyOf, "copyOf(this, newSize)");
            }
            AbstractC1304l.I(g02 + 1, g02, 31, objArr, copyOf);
            eVar.f6896a = objArr[31];
            copyOf[g02] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        l.e(copyOf2, "copyOf(this, newSize)");
        int i7 = i5 - 5;
        Object obj2 = objArr[g02];
        l.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[g02] = m((Object[]) obj2, i7, i6, obj, eVar);
        while (true) {
            g02++;
            if (g02 >= 32 || copyOf2[g02] == null) {
                break;
            }
            Object obj3 = objArr[g02];
            l.d(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            copyOf2[g02] = m((Object[]) obj3, i7, 0, eVar.f6896a, eVar);
        }
        return copyOf2;
    }

    public static Object[] o(Object[] objArr, int i5, int i6, e eVar) {
        Object[] o5;
        int g02 = J2.a.g0(i6, i5);
        if (i5 == 5) {
            eVar.f6896a = objArr[g02];
            o5 = null;
        } else {
            Object obj = objArr[g02];
            l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            o5 = o((Object[]) obj, i5 - 5, i6, eVar);
        }
        if (o5 == null && g02 == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        l.e(copyOf, "copyOf(this, newSize)");
        copyOf[g02] = o5;
        return copyOf;
    }

    public static Object[] u(int i5, int i6, Object obj, Object[] objArr) {
        int g02 = J2.a.g0(i6, i5);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        l.e(copyOf, "copyOf(this, newSize)");
        if (i5 == 0) {
            copyOf[g02] = obj;
        } else {
            Object obj2 = copyOf[g02];
            l.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            copyOf[g02] = u(i5 - 5, i6, obj, (Object[]) obj2);
        }
        return copyOf;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        return this.f6899p;
    }

    @Override // R.c
    public final c d(int i5, Object obj) {
        int i6 = this.f6899p;
        android.support.v4.media.session.b.g(i5, i6);
        if (i5 == i6) {
            return e(obj);
        }
        int t4 = t();
        Object[] objArr = this.f6897n;
        if (i5 >= t4) {
            return n(i5 - t4, obj, objArr);
        }
        e eVar = new e(null);
        return n(0, eVar.f6896a, m(objArr, this.f6900q, i5, obj, eVar));
    }

    @Override // R.c
    public final c e(Object obj) {
        int t4 = t();
        int i5 = this.f6899p;
        int i6 = i5 - t4;
        Object[] objArr = this.f6897n;
        Object[] objArr2 = this.f6898o;
        if (i6 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return p(objArr, objArr2, objArr3);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        l.e(copyOf, "copyOf(this, newSize)");
        copyOf[i6] = obj;
        return new f(objArr, copyOf, i5 + 1, this.f6900q);
    }

    @Override // java.util.List
    public final Object get(int i5) {
        Object[] objArr;
        android.support.v4.media.session.b.f(i5, a());
        if (t() <= i5) {
            objArr = this.f6898o;
        } else {
            objArr = this.f6897n;
            for (int i6 = this.f6900q; i6 > 0; i6 -= 5) {
                Object obj = objArr[J2.a.g0(i5, i6)];
                l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i5 & 31];
    }

    @Override // R.c
    public final c i(b bVar) {
        g h5 = h();
        h5.B(bVar);
        return h5.e();
    }

    @Override // R.c
    public final c j(int i5) {
        android.support.v4.media.session.b.f(i5, this.f6899p);
        int t4 = t();
        Object[] objArr = this.f6897n;
        int i6 = this.f6900q;
        return i5 >= t4 ? s(objArr, t4, i6, i5 - t4) : s(r(objArr, i6, i5, new e(this.f6898o[0])), t4, i6, 0);
    }

    @Override // R.c
    public final c k(int i5, Object obj) {
        int i6 = this.f6899p;
        android.support.v4.media.session.b.f(i5, i6);
        int t4 = t();
        Object[] objArr = this.f6897n;
        Object[] objArr2 = this.f6898o;
        int i7 = this.f6900q;
        if (t4 > i5) {
            return new f(u(i7, i5, obj, objArr), objArr2, i6, i7);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        l.e(copyOf, "copyOf(this, newSize)");
        copyOf[i5 & 31] = obj;
        return new f(objArr, copyOf, i6, i7);
    }

    @Override // R.c
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final g h() {
        return new g(this, this.f6897n, this.f6898o, this.f6900q);
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final ListIterator listIterator(int i5) {
        android.support.v4.media.session.b.g(i5, a());
        return new h(i5, a(), (this.f6900q / 5) + 1, this.f6897n, this.f6898o);
    }

    public final f n(int i5, Object obj, Object[] objArr) {
        int t4 = t();
        int i6 = this.f6899p;
        int i7 = i6 - t4;
        Object[] objArr2 = this.f6898o;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        l.e(copyOf, "copyOf(this, newSize)");
        if (i7 < 32) {
            AbstractC1304l.I(i5 + 1, i5, i7, objArr2, copyOf);
            copyOf[i5] = obj;
            return new f(objArr, copyOf, i6 + 1, this.f6900q);
        }
        Object obj2 = objArr2[31];
        AbstractC1304l.I(i5 + 1, i5, i7 - 1, objArr2, copyOf);
        copyOf[i5] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return p(objArr, copyOf, objArr3);
    }

    public final f p(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i5 = this.f6899p;
        int i6 = i5 >> 5;
        int i7 = this.f6900q;
        if (i6 <= (1 << i7)) {
            return new f(q(i7, objArr, objArr2), objArr3, i5 + 1, i7);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i8 = i7 + 5;
        return new f(q(i8, objArr4, objArr2), objArr3, i5 + 1, i8);
    }

    public final Object[] q(int i5, Object[] objArr, Object[] objArr2) {
        Object[] objArr3;
        int g02 = J2.a.g0(a() - 1, i5);
        if (objArr != null) {
            objArr3 = Arrays.copyOf(objArr, 32);
            l.e(objArr3, "copyOf(this, newSize)");
        } else {
            objArr3 = new Object[32];
        }
        if (i5 == 5) {
            objArr3[g02] = objArr2;
        } else {
            objArr3[g02] = q(i5 - 5, (Object[]) objArr3[g02], objArr2);
        }
        return objArr3;
    }

    public final Object[] r(Object[] objArr, int i5, int i6, e eVar) {
        Object[] copyOf;
        int g02 = J2.a.g0(i6, i5);
        if (i5 == 0) {
            if (g02 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                l.e(copyOf, "copyOf(this, newSize)");
            }
            AbstractC1304l.I(g02, g02 + 1, 32, objArr, copyOf);
            copyOf[31] = eVar.f6896a;
            eVar.f6896a = objArr[g02];
            return copyOf;
        }
        int g03 = objArr[31] == null ? J2.a.g0(t() - 1, i5) : 31;
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        l.e(copyOf2, "copyOf(this, newSize)");
        int i7 = i5 - 5;
        int i8 = g02 + 1;
        if (i8 <= g03) {
            while (true) {
                Object obj = copyOf2[g03];
                l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                copyOf2[g03] = r((Object[]) obj, i7, 0, eVar);
                if (g03 == i8) {
                    break;
                }
                g03--;
            }
        }
        Object obj2 = copyOf2[g02];
        l.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[g02] = r((Object[]) obj2, i7, i6, eVar);
        return copyOf2;
    }

    public final c s(Object[] objArr, int i5, int i6, int i7) {
        f fVar;
        int i8 = this.f6899p - i5;
        if (i8 != 1) {
            Object[] objArr2 = this.f6898o;
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            l.e(copyOf, "copyOf(this, newSize)");
            int i9 = i8 - 1;
            if (i7 < i9) {
                AbstractC1304l.I(i7, i7 + 1, i8, objArr2, copyOf);
            }
            copyOf[i9] = null;
            return new f(objArr, copyOf, (i5 + i8) - 1, i6);
        }
        if (i6 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                l.e(objArr, "copyOf(this, newSize)");
            }
            return new j(objArr);
        }
        e eVar = new e(null);
        Object[] o5 = o(objArr, i6, i5 - 1, eVar);
        l.c(o5);
        Object obj = eVar.f6896a;
        l.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (o5[1] == null) {
            Object obj2 = o5[0];
            l.d(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            fVar = new f((Object[]) obj2, objArr3, i5, i6 - 5);
        } else {
            fVar = new f(o5, objArr3, i5, i6);
        }
        return fVar;
    }

    public final int t() {
        return (this.f6899p - 1) & (-32);
    }
}
