package X;

import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public int f7729a;

    /* renamed from: b, reason: collision with root package name */
    public int f7730b;

    /* renamed from: c, reason: collision with root package name */
    public Object f7731c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7732d;

    /* renamed from: e, reason: collision with root package name */
    public Object f7733e;

    public int a(int i5) {
        int i6 = this.f7729a + 1;
        int[] iArr = (int[]) this.f7731c;
        int length = iArr.length;
        if (i6 > length) {
            int i7 = length * 2;
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            AbstractC1304l.K(0, 0, 14, iArr, iArr2);
            AbstractC1304l.K(0, 0, 14, (int[]) this.f7732d, iArr3);
            this.f7731c = iArr2;
            this.f7732d = iArr3;
        }
        int i8 = this.f7729a;
        this.f7729a = i8 + 1;
        int length2 = ((int[]) this.f7733e).length;
        if (this.f7730b >= length2) {
            int i9 = length2 * 2;
            int[] iArr4 = new int[i9];
            int i10 = 0;
            while (i10 < i9) {
                int i11 = i10 + 1;
                iArr4[i10] = i11;
                i10 = i11;
            }
            AbstractC1304l.K(0, 0, 14, (int[]) this.f7733e, iArr4);
            this.f7733e = iArr4;
        }
        int i12 = this.f7730b;
        int[] iArr5 = (int[]) this.f7733e;
        this.f7730b = iArr5[i12];
        int[] iArr6 = (int[]) this.f7731c;
        iArr6[i8] = i5;
        ((int[]) this.f7732d)[i8] = i12;
        iArr5[i12] = i8;
        int i13 = iArr6[i8];
        while (i8 > 0) {
            int i14 = ((i8 + 1) >> 1) - 1;
            if (iArr6[i14] <= i13) {
                break;
            }
            b(i14, i8);
            i8 = i14;
        }
        return i12;
    }

    public void b(int i5, int i6) {
        int[] iArr = (int[]) this.f7731c;
        int[] iArr2 = (int[]) this.f7732d;
        int[] iArr3 = (int[]) this.f7733e;
        int i7 = iArr[i5];
        iArr[i5] = iArr[i6];
        iArr[i6] = i7;
        int i8 = iArr2[i5];
        iArr2[i5] = iArr2[i6];
        iArr2[i6] = i8;
        iArr3[iArr2[i5]] = i5;
        iArr3[iArr2[i6]] = i6;
    }
}
