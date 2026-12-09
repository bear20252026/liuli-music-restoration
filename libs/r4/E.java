package r4;

import f1.AbstractC0703a;
import java.security.MessageDigest;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class E extends C1395k {

    /* renamed from: r, reason: collision with root package name */
    public final transient byte[][] f14125r;

    /* renamed from: s, reason: collision with root package name */
    public final transient int[] f14126s;

    public E(byte[][] bArr, int[] iArr) {
        super(C1395k.f14155q.f14156n);
        this.f14125r = bArr;
        this.f14126s = iArr;
    }

    @Override // r4.C1395k
    public final String a() {
        throw null;
    }

    @Override // r4.C1395k
    public final C1395k c(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f14125r;
        int length = bArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int[] iArr = this.f14126s;
            int i7 = iArr[length + i5];
            int i8 = iArr[i5];
            messageDigest.update(bArr[i5], i7, i8 - i6);
            i5++;
            i6 = i8;
        }
        byte[] digest = messageDigest.digest();
        C3.l.c(digest);
        return new C1395k(digest);
    }

    @Override // r4.C1395k
    public final int d() {
        return this.f14126s[this.f14125r.length - 1];
    }

    @Override // r4.C1395k
    public final String e() {
        return t().e();
    }

    @Override // r4.C1395k
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1395k) {
            C1395k c1395k = (C1395k) obj;
            if (c1395k.d() == d() && m(0, c1395k, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // r4.C1395k
    public final int f(byte[] bArr, int i5) {
        C3.l.f(bArr, "other");
        return t().f(bArr, i5);
    }

    @Override // r4.C1395k
    public final byte[] h() {
        return s();
    }

    @Override // r4.C1395k
    public final int hashCode() {
        int i5 = this.f14157o;
        if (i5 != 0) {
            return i5;
        }
        byte[][] bArr = this.f14125r;
        int length = bArr.length;
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i6 < length) {
            int[] iArr = this.f14126s;
            int i9 = iArr[length + i6];
            int i10 = iArr[i6];
            byte[] bArr2 = bArr[i6];
            int i11 = (i10 - i8) + i9;
            while (i9 < i11) {
                i7 = (i7 * 31) + bArr2[i9];
                i9++;
            }
            i6++;
            i8 = i10;
        }
        this.f14157o = i7;
        return i7;
    }

    @Override // r4.C1395k
    public final byte i(int i5) {
        byte[][] bArr = this.f14125r;
        int length = bArr.length - 1;
        int[] iArr = this.f14126s;
        e3.d.H(iArr[length], i5, 1L);
        int g5 = s4.b.g(this, i5);
        return bArr[g5][(i5 - (g5 == 0 ? 0 : iArr[g5 - 1])) + iArr[bArr.length + g5]];
    }

    @Override // r4.C1395k
    public final int j(byte[] bArr, int i5) {
        C3.l.f(bArr, "other");
        return t().j(bArr, i5);
    }

    @Override // r4.C1395k
    public final boolean l(int i5, int i6, int i7, byte[] bArr) {
        C3.l.f(bArr, "other");
        if (i5 < 0 || i5 > d() - i7 || i6 < 0 || i6 > bArr.length - i7) {
            return false;
        }
        int i8 = i7 + i5;
        int g5 = s4.b.g(this, i5);
        while (i5 < i8) {
            int[] iArr = this.f14126s;
            int i9 = g5 == 0 ? 0 : iArr[g5 - 1];
            int i10 = iArr[g5] - i9;
            byte[][] bArr2 = this.f14125r;
            int i11 = iArr[bArr2.length + g5];
            int min = Math.min(i8, i10 + i9) - i5;
            if (!e3.d.C((i5 - i9) + i11, i6, min, bArr2[g5], bArr)) {
                return false;
            }
            i6 += min;
            i5 += min;
            g5++;
        }
        return true;
    }

    @Override // r4.C1395k
    public final boolean m(int i5, C1395k c1395k, int i6) {
        C3.l.f(c1395k, "other");
        if (i5 < 0 || i5 > d() - i6) {
            return false;
        }
        int i7 = i6 + i5;
        int g5 = s4.b.g(this, i5);
        int i8 = 0;
        while (i5 < i7) {
            int[] iArr = this.f14126s;
            int i9 = g5 == 0 ? 0 : iArr[g5 - 1];
            int i10 = iArr[g5] - i9;
            byte[][] bArr = this.f14125r;
            int i11 = iArr[bArr.length + g5];
            int min = Math.min(i7, i10 + i9) - i5;
            if (!c1395k.l(i8, (i5 - i9) + i11, min, bArr[g5])) {
                return false;
            }
            i8 += min;
            i5 += min;
            g5++;
        }
        return true;
    }

    @Override // r4.C1395k
    public final C1395k n(int i5, int i6) {
        if (i6 == -1234567890) {
            i6 = d();
        }
        if (i5 < 0) {
            throw new IllegalArgumentException(B1.s.g("beginIndex=", i5, " < 0").toString());
        }
        if (i6 > d()) {
            StringBuilder j5 = AbstractC0703a.j("endIndex=", i6, " > length(");
            j5.append(d());
            j5.append(')');
            throw new IllegalArgumentException(j5.toString().toString());
        }
        int i7 = i6 - i5;
        if (i7 < 0) {
            throw new IllegalArgumentException(B1.s.e(i6, i5, "endIndex=", " < beginIndex=").toString());
        }
        if (i5 == 0 && i6 == d()) {
            return this;
        }
        if (i5 == i6) {
            return C1395k.f14155q;
        }
        int g5 = s4.b.g(this, i5);
        int g6 = s4.b.g(this, i6 - 1);
        byte[][] bArr = this.f14125r;
        byte[][] bArr2 = (byte[][]) AbstractC1304l.N(bArr, g5, g6 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.f14126s;
        if (g5 <= g6) {
            int i8 = g5;
            int i9 = 0;
            while (true) {
                iArr[i9] = Math.min(iArr2[i8] - i5, i7);
                int i10 = i9 + 1;
                iArr[i9 + bArr2.length] = iArr2[bArr.length + i8];
                if (i8 == g6) {
                    break;
                }
                i8++;
                i9 = i10;
            }
        }
        int i11 = g5 != 0 ? iArr2[g5 - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i5 - i11) + iArr[length];
        return new E(bArr2, iArr);
    }

    @Override // r4.C1395k
    public final C1395k p() {
        return t().p();
    }

    @Override // r4.C1395k
    public final void r(C1392h c1392h, int i5) {
        C3.l.f(c1392h, "buffer");
        int g5 = s4.b.g(this, 0);
        int i6 = 0;
        while (i6 < i5) {
            int[] iArr = this.f14126s;
            int i7 = g5 == 0 ? 0 : iArr[g5 - 1];
            int i8 = iArr[g5] - i7;
            byte[][] bArr = this.f14125r;
            int i9 = iArr[bArr.length + g5];
            int min = Math.min(i5, i8 + i7) - i6;
            int i10 = (i6 - i7) + i9;
            C c5 = new C(bArr[g5], i10, i10 + min, true);
            C c6 = c1392h.f14153n;
            if (c6 == null) {
                c5.f14121g = c5;
                c5.f14120f = c5;
                c1392h.f14153n = c5;
            } else {
                C c7 = c6.f14121g;
                C3.l.c(c7);
                c7.b(c5);
            }
            i6 += min;
            g5++;
        }
        c1392h.f14154o += i5;
    }

    public final byte[] s() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.f14125r;
        int length = bArr2.length;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length) {
            int[] iArr = this.f14126s;
            int i8 = iArr[length + i5];
            int i9 = iArr[i5];
            int i10 = i9 - i6;
            AbstractC1304l.G(i7, i8, i8 + i10, bArr2[i5], bArr);
            i7 += i10;
            i5++;
            i6 = i9;
        }
        return bArr;
    }

    public final C1395k t() {
        return new C1395k(s());
    }

    @Override // r4.C1395k
    public final String toString() {
        return t().toString();
    }
}
