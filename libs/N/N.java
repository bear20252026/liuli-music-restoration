package N;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public int[] f5547a;

    /* renamed from: b, reason: collision with root package name */
    public int f5548b;

    public N() {
        this.f5547a = new int[10];
    }

    public int a() {
        int[] iArr = this.f5547a;
        int i5 = this.f5548b - 1;
        this.f5548b = i5;
        return iArr[i5];
    }

    public void b(int i5) {
        int i6 = this.f5548b;
        int[] iArr = this.f5547a;
        if (i6 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f5547a = copyOf;
        }
        int[] iArr2 = this.f5547a;
        int i7 = this.f5548b;
        this.f5548b = i7 + 1;
        iArr2[i7] = i5;
    }

    public void c(int i5, int i6, int i7) {
        int i8 = this.f5548b;
        int i9 = i8 + 3;
        int[] iArr = this.f5547a;
        if (i9 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f5547a = copyOf;
        }
        int[] iArr2 = this.f5547a;
        iArr2[i8] = i5 + i7;
        iArr2[i8 + 1] = i6 + i7;
        iArr2[i8 + 2] = i7;
        this.f5548b = i9;
    }

    public void d(int i5, int i6, int i7, int i8) {
        int i9 = this.f5548b;
        int i10 = i9 + 4;
        int[] iArr = this.f5547a;
        if (i10 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            this.f5547a = copyOf;
        }
        int[] iArr2 = this.f5547a;
        iArr2[i9] = i5;
        iArr2[i9 + 1] = i6;
        iArr2[i9 + 2] = i7;
        iArr2[i9 + 3] = i8;
        this.f5548b = i10;
    }

    public void e(int i5, int i6) {
        if (i5 < i6) {
            int i7 = i5 - 3;
            for (int i8 = i5; i8 < i6; i8 += 3) {
                int[] iArr = this.f5547a;
                int i9 = iArr[i8];
                int i10 = iArr[i6];
                if (i9 < i10 || (i9 == i10 && iArr[i8 + 1] <= iArr[i6 + 1])) {
                    i7 += 3;
                    f(i7, i8);
                }
            }
            f(i7 + 3, i6);
            e(i5, i7);
            e(i7 + 6, i6);
        }
    }

    public void f(int i5, int i6) {
        int[] iArr = this.f5547a;
        int i7 = iArr[i5];
        iArr[i5] = iArr[i6];
        iArr[i6] = i7;
        int i8 = i5 + 1;
        int i9 = i6 + 1;
        int i10 = iArr[i8];
        iArr[i8] = iArr[i9];
        iArr[i9] = i10;
        int i11 = i5 + 2;
        int i12 = i6 + 2;
        int i13 = iArr[i11];
        iArr[i11] = iArr[i12];
        iArr[i12] = i13;
    }

    public N(int i5) {
        this.f5547a = new int[i5];
    }
}
