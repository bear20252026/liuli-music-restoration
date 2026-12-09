package m;

import java.util.Arrays;
import n.AbstractC1140a;
import p3.AbstractC1304l;

/* renamed from: m.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0994H implements Cloneable {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ boolean f11545n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ int[] f11546o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object[] f11547p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ int f11548q;

    public C0994H(int i5) {
        int i6;
        int i7 = 4;
        while (true) {
            i6 = 40;
            if (i7 >= 32) {
                break;
            }
            int i8 = (1 << i7) - 12;
            if (40 <= i8) {
                i6 = i8;
                break;
            }
            i7++;
        }
        int i9 = i6 / 4;
        this.f11546o = new int[i9];
        this.f11547p = new Object[i9];
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0994H clone() {
        Object clone = super.clone();
        C3.l.d(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C0994H c0994h = (C0994H) clone;
        c0994h.f11546o = (int[]) this.f11546o.clone();
        c0994h.f11547p = (Object[]) this.f11547p.clone();
        return c0994h;
    }

    public final boolean b(int i5) {
        if (this.f11545n) {
            AbstractC1008m.a(this);
        }
        return AbstractC1140a.a(this.f11546o, this.f11548q, i5) >= 0;
    }

    public final Object c(int i5) {
        Object obj;
        int a5 = AbstractC1140a.a(this.f11546o, this.f11548q, i5);
        if (a5 < 0 || (obj = this.f11547p[a5]) == AbstractC1008m.f11579c) {
            return null;
        }
        return obj;
    }

    public final int d(int i5) {
        if (this.f11545n) {
            AbstractC1008m.a(this);
        }
        return this.f11546o[i5];
    }

    public final void e(int i5, Object obj) {
        int a5 = AbstractC1140a.a(this.f11546o, this.f11548q, i5);
        if (a5 >= 0) {
            this.f11547p[a5] = obj;
            return;
        }
        int i6 = ~a5;
        int i7 = this.f11548q;
        if (i6 < i7) {
            Object[] objArr = this.f11547p;
            if (objArr[i6] == AbstractC1008m.f11579c) {
                this.f11546o[i6] = i5;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f11545n && i7 >= this.f11546o.length) {
            AbstractC1008m.a(this);
            i6 = ~AbstractC1140a.a(this.f11546o, this.f11548q, i5);
        }
        int i8 = this.f11548q;
        if (i8 >= this.f11546o.length) {
            int i9 = (i8 + 1) * 4;
            int i10 = 4;
            while (true) {
                if (i10 >= 32) {
                    break;
                }
                int i11 = (1 << i10) - 12;
                if (i9 <= i11) {
                    i9 = i11;
                    break;
                }
                i10++;
            }
            int i12 = i9 / 4;
            int[] copyOf = Arrays.copyOf(this.f11546o, i12);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f11546o = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f11547p, i12);
            C3.l.e(copyOf2, "copyOf(this, newSize)");
            this.f11547p = copyOf2;
        }
        int i13 = this.f11548q;
        if (i13 - i6 != 0) {
            int[] iArr = this.f11546o;
            int i14 = i6 + 1;
            AbstractC1304l.H(i14, i6, i13, iArr, iArr);
            Object[] objArr2 = this.f11547p;
            AbstractC1304l.I(i14, i6, this.f11548q, objArr2, objArr2);
        }
        this.f11546o[i6] = i5;
        this.f11547p[i6] = obj;
        this.f11548q++;
    }

    public final int f() {
        if (this.f11545n) {
            AbstractC1008m.a(this);
        }
        return this.f11548q;
    }

    public final Object g(int i5) {
        if (this.f11545n) {
            AbstractC1008m.a(this);
        }
        return this.f11547p[i5];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11548q * 28);
        sb.append('{');
        int i5 = this.f11548q;
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(d(i6));
            sb.append('=');
            Object g5 = g(i6);
            if (g5 != this) {
                sb.append(g5);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C3.l.e(sb2, "buffer.toString()");
        return sb2;
    }
}
