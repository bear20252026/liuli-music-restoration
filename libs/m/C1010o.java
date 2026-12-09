package m;

import f1.AbstractC0703a;
import java.util.Arrays;
import p3.AbstractC1304l;

/* renamed from: m.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1010o {

    /* renamed from: a, reason: collision with root package name */
    public int[] f11586a;

    /* renamed from: b, reason: collision with root package name */
    public int f11587b;

    public C1010o(int i5) {
        int[] iArr;
        if (i5 == 0) {
            iArr = AbstractC1005j.f11571a;
        } else {
            iArr = new int[i5];
        }
        this.f11586a = iArr;
    }

    public final void a(int i5) {
        b(this.f11587b + 1);
        int[] iArr = this.f11586a;
        int i6 = this.f11587b;
        iArr[i6] = i5;
        this.f11587b = i6 + 1;
    }

    public final void b(int i5) {
        int[] iArr = this.f11586a;
        if (iArr.length < i5) {
            int[] copyOf = Arrays.copyOf(iArr, Math.max(i5, (iArr.length * 3) / 2));
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f11586a = copyOf;
        }
    }

    public final int c(int i5) {
        if (i5 >= 0 && i5 < this.f11587b) {
            return this.f11586a[i5];
        }
        StringBuilder j5 = AbstractC0703a.j("Index ", i5, " must be in 0..");
        j5.append(this.f11587b - 1);
        throw new IndexOutOfBoundsException(j5.toString());
    }

    public final int d(int i5) {
        int i6;
        if (i5 < 0 || i5 >= (i6 = this.f11587b)) {
            StringBuilder j5 = AbstractC0703a.j("Index ", i5, " must be in 0..");
            j5.append(this.f11587b - 1);
            throw new IndexOutOfBoundsException(j5.toString());
        }
        int[] iArr = this.f11586a;
        int i7 = iArr[i5];
        if (i5 != i6 - 1) {
            AbstractC1304l.H(i5, i5 + 1, i6, iArr, iArr);
        }
        this.f11587b--;
        return i7;
    }

    public final void e(int i5, int i6) {
        if (i5 < 0 || i5 >= this.f11587b) {
            StringBuilder j5 = AbstractC0703a.j("set index ", i5, " must be between 0 .. ");
            j5.append(this.f11587b - 1);
            throw new IndexOutOfBoundsException(j5.toString());
        }
        int[] iArr = this.f11586a;
        int i7 = iArr[i5];
        iArr[i5] = i6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1010o) {
            C1010o c1010o = (C1010o) obj;
            int i5 = c1010o.f11587b;
            int i6 = this.f11587b;
            if (i5 == i6) {
                int[] iArr = this.f11586a;
                int[] iArr2 = c1010o.f11586a;
                H3.d S4 = m4.d.S(0, i6);
                int i7 = S4.f3024n;
                int i8 = S4.f3025o;
                if (i7 > i8) {
                    return true;
                }
                while (iArr[i7] == iArr2[i7]) {
                    if (i7 == i8) {
                        return true;
                    }
                    i7++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f11586a;
        int i5 = this.f11587b;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            i6 += Integer.hashCode(iArr[i7]) * 31;
        }
        return i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f11586a;
        int i5 = this.f11587b;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                sb.append((CharSequence) "]");
                break;
            }
            int i7 = iArr[i6];
            if (i6 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i6 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i7);
            i6++;
        }
        String sb2 = sb.toString();
        C3.l.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public /* synthetic */ C1010o() {
        this(16);
    }
}
