package Q1;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public int f6512a;

    /* renamed from: b, reason: collision with root package name */
    public int f6513b;

    /* renamed from: c, reason: collision with root package name */
    public int f6514c;

    /* renamed from: d, reason: collision with root package name */
    public int f6515d;

    /* renamed from: e, reason: collision with root package name */
    public int f6516e;

    /* renamed from: f, reason: collision with root package name */
    public int f6517f;

    /* renamed from: g, reason: collision with root package name */
    public Serializable f6518g;

    public boolean a(int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (!((i5 & (-2097152)) == -2097152) || (i6 = (i5 >>> 19) & 3) == 1 || (i7 = (i5 >>> 17) & 3) == 0 || (i8 = (i5 >>> 12) & 15) == 0 || i8 == 15 || (i9 = (i5 >>> 10) & 3) == 3) {
            return false;
        }
        this.f6512a = i6;
        this.f6518g = AbstractC0430b.f6568s[3 - i7];
        int i10 = AbstractC0430b.f6569t[i9];
        this.f6514c = i10;
        if (i6 == 2) {
            this.f6514c = i10 / 2;
        } else if (i6 == 0) {
            this.f6514c = i10 / 4;
        }
        int i11 = (i5 >>> 9) & 1;
        int i12 = 1152;
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    throw new IllegalArgumentException();
                }
                i12 = 384;
            }
        } else if (i6 != 3) {
            i12 = 576;
        }
        this.f6517f = i12;
        if (i7 == 3) {
            int i13 = i6 == 3 ? AbstractC0430b.f6570u[i8 - 1] : AbstractC0430b.f6571v[i8 - 1];
            this.f6516e = i13;
            this.f6513b = (((i13 * 12) / this.f6514c) + i11) * 4;
        } else {
            if (i6 == 3) {
                int i14 = i7 == 2 ? AbstractC0430b.f6572w[i8 - 1] : AbstractC0430b.f6573x[i8 - 1];
                this.f6516e = i14;
                this.f6513b = ((i14 * 144) / this.f6514c) + i11;
            } else {
                int i15 = AbstractC0430b.f6574y[i8 - 1];
                this.f6516e = i15;
                this.f6513b = (((i7 == 1 ? 72 : 144) * i15) / this.f6514c) + i11;
            }
        }
        this.f6515d = ((i5 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
