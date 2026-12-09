package m;

import java.util.Arrays;
import n.AbstractC1140a;
import p3.AbstractC1304l;

/* renamed from: m.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1007l implements Cloneable {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ boolean f11573n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ long[] f11574o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object[] f11575p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ int f11576q;

    public C1007l(int i5) {
        if (i5 == 0) {
            this.f11574o = AbstractC1140a.f12705b;
            this.f11575p = AbstractC1140a.f12706c;
            return;
        }
        int i6 = i5 * 8;
        int i7 = 4;
        while (true) {
            if (i7 >= 32) {
                break;
            }
            int i8 = (1 << i7) - 12;
            if (i6 <= i8) {
                i6 = i8;
                break;
            }
            i7++;
        }
        int i9 = i6 / 8;
        this.f11574o = new long[i9];
        this.f11575p = new Object[i9];
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C1007l clone() {
        Object clone = super.clone();
        C3.l.d(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C1007l c1007l = (C1007l) clone;
        c1007l.f11574o = (long[]) this.f11574o.clone();
        c1007l.f11575p = (Object[]) this.f11575p.clone();
        return c1007l;
    }

    public final long b(int i5) {
        if (!(i5 >= 0 && i5 < this.f11576q)) {
            AbstractC1140a.c("Expected index to be within 0..size()-1, but was " + i5);
            throw null;
        }
        if (this.f11573n) {
            int i6 = this.f11576q;
            long[] jArr = this.f11574o;
            Object[] objArr = this.f11575p;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != AbstractC1008m.f11577a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f11573n = false;
            this.f11576q = i7;
        }
        return this.f11574o[i5];
    }

    public final void c(long j5, Object obj) {
        int b5 = AbstractC1140a.b(this.f11574o, this.f11576q, j5);
        if (b5 >= 0) {
            this.f11575p[b5] = obj;
            return;
        }
        int i5 = ~b5;
        int i6 = this.f11576q;
        Object obj2 = AbstractC1008m.f11577a;
        if (i5 < i6) {
            Object[] objArr = this.f11575p;
            if (objArr[i5] == obj2) {
                this.f11574o[i5] = j5;
                objArr[i5] = obj;
                return;
            }
        }
        if (this.f11573n) {
            long[] jArr = this.f11574o;
            if (i6 >= jArr.length) {
                Object[] objArr2 = this.f11575p;
                int i7 = 0;
                for (int i8 = 0; i8 < i6; i8++) {
                    Object obj3 = objArr2[i8];
                    if (obj3 != obj2) {
                        if (i8 != i7) {
                            jArr[i7] = jArr[i8];
                            objArr2[i7] = obj3;
                            objArr2[i8] = null;
                        }
                        i7++;
                    }
                }
                this.f11573n = false;
                this.f11576q = i7;
                i5 = ~AbstractC1140a.b(this.f11574o, i7, j5);
            }
        }
        int i9 = this.f11576q;
        if (i9 >= this.f11574o.length) {
            int i10 = (i9 + 1) * 8;
            int i11 = 4;
            while (true) {
                if (i11 >= 32) {
                    break;
                }
                int i12 = (1 << i11) - 12;
                if (i10 <= i12) {
                    i10 = i12;
                    break;
                }
                i11++;
            }
            int i13 = i10 / 8;
            long[] copyOf = Arrays.copyOf(this.f11574o, i13);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f11574o = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f11575p, i13);
            C3.l.e(copyOf2, "copyOf(this, newSize)");
            this.f11575p = copyOf2;
        }
        int i14 = this.f11576q - i5;
        if (i14 != 0) {
            long[] jArr2 = this.f11574o;
            int i15 = i5 + 1;
            C3.l.f(jArr2, "<this>");
            System.arraycopy(jArr2, i5, jArr2, i15, i14);
            Object[] objArr3 = this.f11575p;
            AbstractC1304l.I(i15, i5, this.f11576q, objArr3, objArr3);
        }
        this.f11574o[i5] = j5;
        this.f11575p[i5] = obj;
        this.f11576q++;
    }

    public final void d(long j5) {
        int b5 = AbstractC1140a.b(this.f11574o, this.f11576q, j5);
        if (b5 >= 0) {
            Object[] objArr = this.f11575p;
            Object obj = objArr[b5];
            Object obj2 = AbstractC1008m.f11577a;
            if (obj != obj2) {
                objArr[b5] = obj2;
                this.f11573n = true;
            }
        }
    }

    public final int e() {
        if (this.f11573n) {
            int i5 = this.f11576q;
            long[] jArr = this.f11574o;
            Object[] objArr = this.f11575p;
            int i6 = 0;
            for (int i7 = 0; i7 < i5; i7++) {
                Object obj = objArr[i7];
                if (obj != AbstractC1008m.f11577a) {
                    if (i7 != i6) {
                        jArr[i6] = jArr[i7];
                        objArr[i6] = obj;
                        objArr[i7] = null;
                    }
                    i6++;
                }
            }
            this.f11573n = false;
            this.f11576q = i6;
        }
        return this.f11576q;
    }

    public final Object f(int i5) {
        if (!(i5 >= 0 && i5 < this.f11576q)) {
            AbstractC1140a.c("Expected index to be within 0..size()-1, but was " + i5);
            throw null;
        }
        if (this.f11573n) {
            int i6 = this.f11576q;
            long[] jArr = this.f11574o;
            Object[] objArr = this.f11575p;
            int i7 = 0;
            for (int i8 = 0; i8 < i6; i8++) {
                Object obj = objArr[i8];
                if (obj != AbstractC1008m.f11577a) {
                    if (i8 != i7) {
                        jArr[i7] = jArr[i8];
                        objArr[i7] = obj;
                        objArr[i8] = null;
                    }
                    i7++;
                }
            }
            this.f11573n = false;
            this.f11576q = i7;
        }
        return this.f11575p[i5];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11576q * 28);
        sb.append('{');
        int i5 = this.f11576q;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(b(i6));
            sb.append('=');
            Object f5 = f(i6);
            if (f5 != sb) {
                sb.append(f5);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }
}
