package D1;

import android.util.Pair;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class s0 extends u1.g0 {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f1719n = 0;

    /* renamed from: e, reason: collision with root package name */
    public final int f1720e;

    /* renamed from: f, reason: collision with root package name */
    public final K1.Z f1721f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1722g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1723h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f1724i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f1725j;

    /* renamed from: k, reason: collision with root package name */
    public final u1.g0[] f1726k;

    /* renamed from: l, reason: collision with root package name */
    public final Object[] f1727l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f1728m;

    public s0(u1.g0[] g0VarArr, Object[] objArr, K1.Z z4) {
        this.f1721f = z4;
        this.f1720e = z4.f4481b.length;
        int length = g0VarArr.length;
        this.f1726k = g0VarArr;
        this.f1724i = new int[length];
        this.f1725j = new int[length];
        this.f1727l = objArr;
        this.f1728m = new HashMap();
        int length2 = g0VarArr.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i5 < length2) {
            u1.g0 g0Var = g0VarArr[i5];
            this.f1726k[i8] = g0Var;
            this.f1725j[i8] = i6;
            this.f1724i[i8] = i7;
            i6 += g0Var.p();
            i7 += this.f1726k[i8].i();
            this.f1728m.put(objArr[i8], Integer.valueOf(i8));
            i5++;
            i8++;
        }
        this.f1722g = i6;
        this.f1723h = i7;
    }

    @Override // u1.g0
    public final int a(boolean z4) {
        if (this.f1720e == 0) {
            return -1;
        }
        int i5 = 0;
        if (z4) {
            int[] iArr = this.f1721f.f4481b;
            i5 = iArr.length > 0 ? iArr[0] : -1;
        }
        do {
            u1.g0[] g0VarArr = this.f1726k;
            if (!g0VarArr[i5].q()) {
                return g0VarArr[i5].a(z4) + this.f1725j[i5];
            }
            i5 = r(i5, z4);
        } while (i5 != -1);
        return -1;
    }

    @Override // u1.g0
    public final int b(Object obj) {
        int b5;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f1728m.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        if (intValue == -1 || (b5 = this.f1726k[intValue].b(obj3)) == -1) {
            return -1;
        }
        return this.f1724i[intValue] + b5;
    }

    @Override // u1.g0
    public final int c(boolean z4) {
        int i5;
        int i6 = this.f1720e;
        if (i6 == 0) {
            return -1;
        }
        if (z4) {
            int[] iArr = this.f1721f.f4481b;
            i5 = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
        } else {
            i5 = i6 - 1;
        }
        do {
            u1.g0[] g0VarArr = this.f1726k;
            if (!g0VarArr[i5].q()) {
                return g0VarArr[i5].c(z4) + this.f1725j[i5];
            }
            i5 = s(i5, z4);
        } while (i5 != -1);
        return -1;
    }

    @Override // u1.g0
    public final int e(int i5, int i6, boolean z4) {
        int[] iArr = this.f1725j;
        int d5 = x1.y.d(iArr, i5 + 1, false, false);
        int i7 = iArr[d5];
        u1.g0[] g0VarArr = this.f1726k;
        int e5 = g0VarArr[d5].e(i5 - i7, i6 != 2 ? i6 : 0, z4);
        if (e5 != -1) {
            return i7 + e5;
        }
        int r5 = r(d5, z4);
        while (r5 != -1 && g0VarArr[r5].q()) {
            r5 = r(r5, z4);
        }
        if (r5 != -1) {
            return g0VarArr[r5].a(z4) + iArr[r5];
        }
        if (i6 == 2) {
            return a(z4);
        }
        return -1;
    }

    @Override // u1.g0
    public final u1.d0 g(int i5, u1.d0 d0Var, boolean z4) {
        int[] iArr = this.f1724i;
        int d5 = x1.y.d(iArr, i5 + 1, false, false);
        int i6 = this.f1725j[d5];
        this.f1726k[d5].g(i5 - iArr[d5], d0Var, z4);
        d0Var.f15169c += i6;
        if (z4) {
            Object obj = this.f1727l[d5];
            Object obj2 = d0Var.f15168b;
            obj2.getClass();
            d0Var.f15168b = Pair.create(obj, obj2);
        }
        return d0Var;
    }

    @Override // u1.g0
    public final u1.d0 h(Object obj, u1.d0 d0Var) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f1728m.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        int i5 = this.f1725j[intValue];
        this.f1726k[intValue].h(obj3, d0Var);
        d0Var.f15169c += i5;
        d0Var.f15168b = obj;
        return d0Var;
    }

    @Override // u1.g0
    public final int i() {
        return this.f1723h;
    }

    @Override // u1.g0
    public final int l(int i5, int i6, boolean z4) {
        int[] iArr = this.f1725j;
        int d5 = x1.y.d(iArr, i5 + 1, false, false);
        int i7 = iArr[d5];
        u1.g0[] g0VarArr = this.f1726k;
        int l5 = g0VarArr[d5].l(i5 - i7, i6 != 2 ? i6 : 0, z4);
        if (l5 != -1) {
            return i7 + l5;
        }
        int s5 = s(d5, z4);
        while (s5 != -1 && g0VarArr[s5].q()) {
            s5 = s(s5, z4);
        }
        if (s5 != -1) {
            return g0VarArr[s5].c(z4) + iArr[s5];
        }
        if (i6 == 2) {
            return c(z4);
        }
        return -1;
    }

    @Override // u1.g0
    public final Object m(int i5) {
        int[] iArr = this.f1724i;
        int d5 = x1.y.d(iArr, i5 + 1, false, false);
        return Pair.create(this.f1727l[d5], this.f1726k[d5].m(i5 - iArr[d5]));
    }

    @Override // u1.g0
    public final u1.f0 n(int i5, u1.f0 f0Var, long j5) {
        int[] iArr = this.f1725j;
        int d5 = x1.y.d(iArr, i5 + 1, false, false);
        int i6 = iArr[d5];
        int i7 = this.f1724i[d5];
        this.f1726k[d5].n(i5 - i6, f0Var, j5);
        Object obj = this.f1727l[d5];
        if (!u1.f0.f15196q.equals(f0Var.f15206a)) {
            obj = Pair.create(obj, f0Var.f15206a);
        }
        f0Var.f15206a = obj;
        f0Var.f15219n += i7;
        f0Var.f15220o += i7;
        return f0Var;
    }

    @Override // u1.g0
    public final int p() {
        return this.f1722g;
    }

    public final int r(int i5, boolean z4) {
        if (!z4) {
            if (i5 < this.f1720e - 1) {
                return i5 + 1;
            }
            return -1;
        }
        K1.Z z5 = this.f1721f;
        int i6 = z5.f4482c[i5] + 1;
        int[] iArr = z5.f4481b;
        if (i6 < iArr.length) {
            return iArr[i6];
        }
        return -1;
    }

    public final int s(int i5, boolean z4) {
        if (!z4) {
            if (i5 > 0) {
                return i5 - 1;
            }
            return -1;
        }
        K1.Z z5 = this.f1721f;
        int i6 = z5.f4482c[i5] - 1;
        if (i6 >= 0) {
            return z5.f4481b[i6];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s0(java.util.Collection r7, K1.Z r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            u1.g0[] r0 = new u1.g0[r0]
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = r2
        Lc:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L22
            java.lang.Object r4 = r1.next()
            D1.d0 r4 = (D1.d0) r4
            int r5 = r3 + 1
            u1.g0 r4 = r4.c()
            r0[r3] = r4
            r3 = r5
            goto Lc
        L22:
            int r1 = r7.size()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r7.next()
            D1.d0 r3 = (D1.d0) r3
            int r4 = r2 + 1
            java.lang.Object r3 = r3.b()
            r1[r2] = r3
            r2 = r4
            goto L2c
        L42:
            r6.<init>(r0, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: D1.s0.<init>(java.util.Collection, K1.Z):void");
    }
}
