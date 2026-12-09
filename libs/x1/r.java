package x1;

import b3.AbstractC0545d;
import c3.AbstractC0586O;
import f1.AbstractC0703a;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f16703d = {'\r', '\n'};

    /* renamed from: e, reason: collision with root package name */
    public static final char[] f16704e = {'\n'};

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0586O f16705f = AbstractC0586O.j(5, AbstractC0545d.f8668a, AbstractC0545d.f8670c, AbstractC0545d.f8673f, AbstractC0545d.f8671d, AbstractC0545d.f8672e);

    /* renamed from: a, reason: collision with root package name */
    public byte[] f16706a;

    /* renamed from: b, reason: collision with root package name */
    public int f16707b;

    /* renamed from: c, reason: collision with root package name */
    public int f16708c;

    public r() {
        this.f16706a = y.f16725f;
    }

    public final int A() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = (bArr[i5] & 255) << 8;
        this.f16707b = i5 + 2;
        return (bArr[i6] & 255) | i7;
    }

    public final long B() {
        int i5;
        int i6;
        long j5 = this.f16706a[this.f16707b];
        int i7 = 7;
        while (true) {
            if (i7 < 0) {
                break;
            }
            if (((1 << i7) & j5) != 0) {
                i7--;
            } else if (i7 < 6) {
                j5 &= r6 - 1;
                i6 = 7 - i7;
            } else if (i7 == 7) {
                i6 = 1;
            }
        }
        i6 = 0;
        if (i6 == 0) {
            throw new NumberFormatException(AbstractC0703a.f(j5, "Invalid UTF-8 sequence first byte: "));
        }
        for (i5 = 1; i5 < i6; i5++) {
            if ((this.f16706a[this.f16707b + i5] & 192) != 128) {
                throw new NumberFormatException(AbstractC0703a.f(j5, "Invalid UTF-8 sequence continuation byte: "));
            }
            j5 = (j5 << 6) | (r3 & 63);
        }
        this.f16707b += i6;
        return j5;
    }

    public final Charset C() {
        if (a() >= 3) {
            byte[] bArr = this.f16706a;
            int i5 = this.f16707b;
            if (bArr[i5] == -17 && bArr[i5 + 1] == -69 && bArr[i5 + 2] == -65) {
                this.f16707b = i5 + 3;
                return AbstractC0545d.f8670c;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f16706a;
        int i6 = this.f16707b;
        byte b5 = bArr2[i6];
        if (b5 == -2 && bArr2[i6 + 1] == -1) {
            this.f16707b = i6 + 2;
            return AbstractC0545d.f8671d;
        }
        if (b5 != -1 || bArr2[i6 + 1] != -2) {
            return null;
        }
        this.f16707b = i6 + 2;
        return AbstractC0545d.f8672e;
    }

    public final void D(int i5) {
        byte[] bArr = this.f16706a;
        if (bArr.length < i5) {
            bArr = new byte[i5];
        }
        E(bArr, i5);
    }

    public final void E(byte[] bArr, int i5) {
        this.f16706a = bArr;
        this.f16708c = i5;
        this.f16707b = 0;
    }

    public final void F(int i5) {
        c.d(i5 >= 0 && i5 <= this.f16706a.length);
        this.f16708c = i5;
    }

    public final void G(int i5) {
        c.d(i5 >= 0 && i5 <= this.f16708c);
        this.f16707b = i5;
    }

    public final void H(int i5) {
        G(this.f16707b + i5);
    }

    public final int a() {
        return this.f16708c - this.f16707b;
    }

    public final void b(int i5) {
        byte[] bArr = this.f16706a;
        if (i5 > bArr.length) {
            this.f16706a = Arrays.copyOf(bArr, i5);
        }
    }

    public final char c(Charset charset) {
        c.c("Unsupported charset: " + charset, f16705f.contains(charset));
        return (char) (d(charset) >> 16);
    }

    public final int d(Charset charset) {
        byte b5;
        int i5;
        byte b6;
        byte b7;
        if ((charset.equals(AbstractC0545d.f8670c) || charset.equals(AbstractC0545d.f8668a)) && a() >= 1) {
            long j5 = this.f16706a[this.f16707b] & 255;
            char c5 = (char) j5;
            m4.l.k(((long) c5) == j5, "Out of range: %s", j5);
            b5 = (byte) c5;
            i5 = 1;
        } else {
            i5 = 2;
            if ((charset.equals(AbstractC0545d.f8673f) || charset.equals(AbstractC0545d.f8671d)) && a() >= 2) {
                byte[] bArr = this.f16706a;
                int i6 = this.f16707b;
                b6 = bArr[i6];
                b7 = bArr[i6 + 1];
            } else {
                if (!charset.equals(AbstractC0545d.f8672e) || a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f16706a;
                int i7 = this.f16707b;
                b6 = bArr2[i7 + 1];
                b7 = bArr2[i7];
            }
            b5 = (byte) ((char) ((b7 & 255) | (b6 << 8)));
        }
        long j6 = b5;
        char c6 = (char) j6;
        m4.l.k(((long) c6) == j6, "Out of range: %s", j6);
        return (c6 << 16) + i5;
    }

    public final void e(byte[] bArr, int i5, int i6) {
        System.arraycopy(this.f16706a, this.f16707b, bArr, i5, i6);
        this.f16707b += i6;
    }

    public final char f(Charset charset, char[] cArr) {
        int d5 = d(charset);
        if (d5 != 0) {
            char c5 = (char) (d5 >> 16);
            for (char c6 : cArr) {
                if (c6 == c5) {
                    this.f16707b += d5 & 65535;
                    return c5;
                }
            }
        }
        return (char) 0;
    }

    public final int g() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = (bArr[i5] & 255) << 24;
        int i8 = i5 + 2;
        this.f16707b = i8;
        int i9 = ((bArr[i6] & 255) << 16) | i7;
        int i10 = i5 + 3;
        this.f16707b = i10;
        int i11 = i9 | ((bArr[i8] & 255) << 8);
        this.f16707b = i5 + 4;
        return (bArr[i10] & 255) | i11;
    }

    public final String h(Charset charset) {
        int i5;
        c.c("Unsupported charset: " + charset, f16705f.contains(charset));
        if (a() == 0) {
            return null;
        }
        Charset charset2 = AbstractC0545d.f8668a;
        if (!charset.equals(charset2)) {
            C();
        }
        if (charset.equals(AbstractC0545d.f8670c) || charset.equals(charset2)) {
            i5 = 1;
        } else {
            if (!charset.equals(AbstractC0545d.f8673f) && !charset.equals(AbstractC0545d.f8672e) && !charset.equals(AbstractC0545d.f8671d)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i5 = 2;
        }
        int i6 = this.f16707b;
        while (true) {
            int i7 = this.f16708c;
            if (i6 >= i7 - (i5 - 1)) {
                i6 = i7;
                break;
            }
            if (charset.equals(AbstractC0545d.f8670c) || charset.equals(AbstractC0545d.f8668a)) {
                byte b5 = this.f16706a[i6];
                int i8 = y.f16720a;
                if (b5 != 10) {
                    if (b5 == 13) {
                        break;
                    }
                } else {
                    break;
                }
            }
            if (charset.equals(AbstractC0545d.f8673f) || charset.equals(AbstractC0545d.f8671d)) {
                byte[] bArr = this.f16706a;
                if (bArr[i6] == 0) {
                    byte b6 = bArr[i6 + 1];
                    int i9 = y.f16720a;
                    if (b6 != 10) {
                        if (b6 == 13) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (charset.equals(AbstractC0545d.f8672e)) {
                byte[] bArr2 = this.f16706a;
                if (bArr2[i6 + 1] == 0) {
                    byte b7 = bArr2[i6];
                    int i10 = y.f16720a;
                    if (b7 == 10 || b7 == 13) {
                        break;
                    }
                } else {
                    continue;
                }
            }
            i6 += i5;
        }
        String s5 = s(i6 - this.f16707b, charset);
        if (this.f16707b != this.f16708c && f(charset, f16703d) == '\r') {
            f(charset, f16704e);
        }
        return s5;
    }

    public final int i() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = bArr[i5] & 255;
        int i8 = i5 + 2;
        this.f16707b = i8;
        int i9 = ((bArr[i6] & 255) << 8) | i7;
        int i10 = i5 + 3;
        this.f16707b = i10;
        int i11 = i9 | ((bArr[i8] & 255) << 16);
        this.f16707b = i5 + 4;
        return ((bArr[i10] & 255) << 24) | i11;
    }

    public final long j() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        this.f16707b = i5 + 1;
        this.f16707b = i5 + 2;
        this.f16707b = i5 + 3;
        long j5 = (bArr[i5] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f16707b = i5 + 4;
        long j6 = j5 | ((bArr[r8] & 255) << 24);
        this.f16707b = i5 + 5;
        long j7 = j6 | ((bArr[r7] & 255) << 32);
        this.f16707b = i5 + 6;
        long j8 = j7 | ((bArr[r8] & 255) << 40);
        this.f16707b = i5 + 7;
        long j9 = j8 | ((bArr[r7] & 255) << 48);
        this.f16707b = i5 + 8;
        return ((bArr[r8] & 255) << 56) | j9;
    }

    public final short k() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = bArr[i5] & 255;
        this.f16707b = i5 + 2;
        return (short) (((bArr[i6] & 255) << 8) | i7);
    }

    public final long l() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        this.f16707b = i5 + 1;
        this.f16707b = i5 + 2;
        this.f16707b = i5 + 3;
        long j5 = (bArr[i5] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f16707b = i5 + 4;
        return ((bArr[r4] & 255) << 24) | j5;
    }

    public final int m() {
        int i5 = i();
        if (i5 >= 0) {
            return i5;
        }
        throw new IllegalStateException(AbstractC0703a.g("Top bit not zero: ", i5));
    }

    public final int n() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = bArr[i5] & 255;
        this.f16707b = i5 + 2;
        return ((bArr[i6] & 255) << 8) | i7;
    }

    public final long o() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        this.f16707b = i5 + 1;
        this.f16707b = i5 + 2;
        this.f16707b = i5 + 3;
        long j5 = ((bArr[i5] & 255) << 56) | ((bArr[r2] & 255) << 48) | ((bArr[r7] & 255) << 40);
        this.f16707b = i5 + 4;
        long j6 = j5 | ((bArr[r4] & 255) << 32);
        this.f16707b = i5 + 5;
        long j7 = j6 | ((bArr[r7] & 255) << 24);
        this.f16707b = i5 + 6;
        long j8 = j7 | ((bArr[r4] & 255) << 16);
        this.f16707b = i5 + 7;
        long j9 = j8 | ((bArr[r7] & 255) << 8);
        this.f16707b = i5 + 8;
        return (bArr[r4] & 255) | j9;
    }

    public final String p() {
        if (a() == 0) {
            return null;
        }
        int i5 = this.f16707b;
        while (i5 < this.f16708c && this.f16706a[i5] != 0) {
            i5++;
        }
        byte[] bArr = this.f16706a;
        int i6 = this.f16707b;
        int i7 = y.f16720a;
        String str = new String(bArr, i6, i5 - i6, AbstractC0545d.f8670c);
        this.f16707b = i5;
        if (i5 < this.f16708c) {
            this.f16707b = i5 + 1;
        }
        return str;
    }

    public final String q(int i5) {
        if (i5 == 0) {
            return "";
        }
        int i6 = this.f16707b;
        int i7 = (i6 + i5) - 1;
        int i8 = (i7 >= this.f16708c || this.f16706a[i7] != 0) ? i5 : i5 - 1;
        byte[] bArr = this.f16706a;
        int i9 = y.f16720a;
        String str = new String(bArr, i6, i8, AbstractC0545d.f8670c);
        this.f16707b += i5;
        return str;
    }

    public final short r() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = (bArr[i5] & 255) << 8;
        this.f16707b = i5 + 2;
        return (short) ((bArr[i6] & 255) | i7);
    }

    public final String s(int i5, Charset charset) {
        String str = new String(this.f16706a, this.f16707b, i5, charset);
        this.f16707b += i5;
        return str;
    }

    public final int t() {
        return (u() << 21) | (u() << 14) | (u() << 7) | u();
    }

    public final int u() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        this.f16707b = i5 + 1;
        return bArr[i5] & 255;
    }

    public final int v() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = (bArr[i5] & 255) << 8;
        this.f16707b = i5 + 2;
        int i8 = (bArr[i6] & 255) | i7;
        this.f16707b = i5 + 4;
        return i8;
    }

    public final long w() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        this.f16707b = i5 + 1;
        this.f16707b = i5 + 2;
        this.f16707b = i5 + 3;
        long j5 = ((bArr[i5] & 255) << 24) | ((bArr[r2] & 255) << 16) | ((bArr[r7] & 255) << 8);
        this.f16707b = i5 + 4;
        return (bArr[r4] & 255) | j5;
    }

    public final int x() {
        byte[] bArr = this.f16706a;
        int i5 = this.f16707b;
        int i6 = i5 + 1;
        this.f16707b = i6;
        int i7 = (bArr[i5] & 255) << 16;
        int i8 = i5 + 2;
        this.f16707b = i8;
        int i9 = ((bArr[i6] & 255) << 8) | i7;
        this.f16707b = i5 + 3;
        return (bArr[i8] & 255) | i9;
    }

    public final int y() {
        int g5 = g();
        if (g5 >= 0) {
            return g5;
        }
        throw new IllegalStateException(AbstractC0703a.g("Top bit not zero: ", g5));
    }

    public final long z() {
        long o5 = o();
        if (o5 >= 0) {
            return o5;
        }
        throw new IllegalStateException(AbstractC0703a.f(o5, "Top bit not zero: "));
    }

    public r(int i5) {
        this.f16706a = new byte[i5];
        this.f16708c = i5;
    }

    public r(byte[] bArr) {
        this.f16706a = bArr;
        this.f16708c = bArr.length;
    }

    public r(byte[] bArr, int i5) {
        this.f16706a = bArr;
        this.f16708c = i5;
    }
}
