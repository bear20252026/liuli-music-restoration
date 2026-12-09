package F1;

import java.nio.ByteBuffer;
import v1.C1581b;

/* loaded from: classes.dex */
public final class a0 extends v1.e {

    /* renamed from: n, reason: collision with root package name */
    public int f2402n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f2403o;

    /* renamed from: p, reason: collision with root package name */
    public int f2404p;

    /* renamed from: q, reason: collision with root package name */
    public long f2405q;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f2407s;

    /* renamed from: v, reason: collision with root package name */
    public byte[] f2410v;

    /* renamed from: r, reason: collision with root package name */
    public int f2406r = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f2408t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f2409u = 0;

    /* renamed from: l, reason: collision with root package name */
    public final long f2400l = 100000;

    /* renamed from: i, reason: collision with root package name */
    public final float f2397i = 0.2f;

    /* renamed from: m, reason: collision with root package name */
    public final long f2401m = 2000000;

    /* renamed from: k, reason: collision with root package name */
    public final int f2399k = 10;

    /* renamed from: j, reason: collision with root package name */
    public final short f2398j = 1024;

    public a0() {
        byte[] bArr = x1.y.f16725f;
        this.f2407s = bArr;
        this.f2410v = bArr;
    }

    @Override // v1.e, v1.d
    public final boolean b() {
        return super.b() && this.f2403o;
    }

    @Override // v1.d
    public final void f(ByteBuffer byteBuffer) {
        int limit;
        int position;
        while (byteBuffer.hasRemaining() && !this.f15738g.hasRemaining()) {
            int i5 = this.f2404p;
            short s5 = this.f2398j;
            if (i5 == 0) {
                int limit2 = byteBuffer.limit();
                byteBuffer.limit(Math.min(limit2, byteBuffer.position() + this.f2407s.length));
                int limit3 = byteBuffer.limit() - 1;
                while (true) {
                    if (limit3 < byteBuffer.position()) {
                        position = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(limit3) << 8) | (byteBuffer.get(limit3 - 1) & 255)) > s5) {
                        int i6 = this.f2402n;
                        position = ((limit3 / i6) * i6) + i6;
                        break;
                    }
                    limit3 -= 2;
                }
                if (position == byteBuffer.position()) {
                    this.f2404p = 1;
                } else {
                    byteBuffer.limit(Math.min(position, byteBuffer.capacity()));
                    l(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(limit2);
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException();
                }
                x1.c.i(this.f2408t < this.f2407s.length);
                int limit4 = byteBuffer.limit();
                int position2 = byteBuffer.position() + 1;
                while (true) {
                    if (position2 >= byteBuffer.limit()) {
                        limit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(position2) << 8) | (byteBuffer.get(position2 - 1) & 255)) > s5) {
                        int i7 = this.f2402n;
                        limit = (position2 / i7) * i7;
                        break;
                    }
                    position2 += 2;
                }
                int position3 = limit - byteBuffer.position();
                int i8 = this.f2408t;
                int i9 = this.f2409u;
                int i10 = i8 + i9;
                byte[] bArr = this.f2407s;
                if (i10 < bArr.length) {
                    i8 = bArr.length;
                } else {
                    i10 = i9 - (bArr.length - i8);
                }
                int i11 = i8 - i10;
                boolean z4 = limit < limit4;
                int min = Math.min(position3, i11);
                byteBuffer.limit(byteBuffer.position() + min);
                byteBuffer.get(this.f2407s, i10, min);
                int i12 = this.f2409u + min;
                this.f2409u = i12;
                x1.c.i(i12 <= this.f2407s.length);
                boolean z5 = z4 && position3 < i11;
                n(z5);
                if (z5) {
                    this.f2404p = 0;
                    this.f2406r = 0;
                }
                byteBuffer.limit(limit4);
            }
        }
    }

    @Override // v1.e
    public final C1581b h(C1581b c1581b) {
        if (c1581b.f15730c == 2) {
            return c1581b.f15728a == -1 ? C1581b.f15727e : c1581b;
        }
        throw new v1.c(c1581b);
    }

    @Override // v1.e
    public final void i() {
        if (b()) {
            int i5 = this.f15733b.f15729b * 2;
            this.f2402n = i5;
            int i6 = ((((int) ((this.f2400l * r0.f15728a) / 1000000)) / 2) / i5) * i5 * 2;
            if (this.f2407s.length != i6) {
                this.f2407s = new byte[i6];
                this.f2410v = new byte[i6];
            }
        }
        this.f2404p = 0;
        this.f2405q = 0L;
        this.f2406r = 0;
        this.f2408t = 0;
        this.f2409u = 0;
    }

    @Override // v1.e
    public final void j() {
        if (this.f2409u > 0) {
            n(true);
            this.f2406r = 0;
        }
    }

    @Override // v1.e
    public final void k() {
        this.f2403o = false;
        byte[] bArr = x1.y.f16725f;
        this.f2407s = bArr;
        this.f2410v = bArr;
    }

    public final int m(int i5) {
        int length = ((((int) ((this.f2401m * this.f15733b.f15728a) / 1000000)) - this.f2406r) * this.f2402n) - (this.f2407s.length / 2);
        x1.c.i(length >= 0);
        int min = (int) Math.min((i5 * this.f2397i) + 0.5f, length);
        int i6 = this.f2402n;
        return (min / i6) * i6;
    }

    public final void n(boolean z4) {
        int length;
        int m2;
        int i5 = this.f2409u;
        byte[] bArr = this.f2407s;
        if (i5 == bArr.length || z4) {
            if (this.f2406r == 0) {
                if (z4) {
                    o(i5, 3);
                    length = i5;
                } else {
                    x1.c.i(i5 >= bArr.length / 2);
                    length = this.f2407s.length / 2;
                    o(length, 0);
                }
                m2 = length;
            } else if (z4) {
                int length2 = i5 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int m5 = m(length2) + (this.f2407s.length / 2);
                o(m5, 2);
                m2 = m5;
                length = length3;
            } else {
                length = i5 - (bArr.length / 2);
                m2 = m(length);
                o(m2, 1);
            }
            x1.c.h("bytesConsumed is not aligned to frame size: %s" + length, length % this.f2402n == 0);
            x1.c.i(i5 >= m2);
            this.f2409u -= length;
            int i6 = this.f2408t + length;
            this.f2408t = i6;
            this.f2408t = i6 % this.f2407s.length;
            this.f2406r = (m2 / this.f2402n) + this.f2406r;
            this.f2405q += (length - m2) / r2;
        }
    }

    public final void o(int i5, int i6) {
        if (i5 == 0) {
            return;
        }
        x1.c.d(this.f2409u >= i5);
        if (i6 == 2) {
            int i7 = this.f2408t;
            int i8 = this.f2409u;
            int i9 = i7 + i8;
            byte[] bArr = this.f2407s;
            if (i9 <= bArr.length) {
                System.arraycopy(bArr, i9 - i5, this.f2410v, 0, i5);
            } else {
                int length = i8 - (bArr.length - i7);
                if (length >= i5) {
                    System.arraycopy(bArr, length - i5, this.f2410v, 0, i5);
                } else {
                    int i10 = i5 - length;
                    System.arraycopy(bArr, bArr.length - i10, this.f2410v, 0, i10);
                    System.arraycopy(this.f2407s, 0, this.f2410v, i10, length);
                }
            }
        } else {
            int i11 = this.f2408t;
            int i12 = i11 + i5;
            byte[] bArr2 = this.f2407s;
            if (i12 <= bArr2.length) {
                System.arraycopy(bArr2, i11, this.f2410v, 0, i5);
            } else {
                int length2 = bArr2.length - i11;
                System.arraycopy(bArr2, i11, this.f2410v, 0, length2);
                System.arraycopy(this.f2407s, 0, this.f2410v, length2, i5 - length2);
            }
        }
        x1.c.c("sizeToOutput is not aligned to frame size: " + i5, i5 % this.f2402n == 0);
        x1.c.i(this.f2408t < this.f2407s.length);
        byte[] bArr3 = this.f2410v;
        x1.c.c("byteOutput size is not aligned to frame size " + i5, i5 % this.f2402n == 0);
        if (i6 != 3) {
            for (int i13 = 0; i13 < i5; i13 += 2) {
                int i14 = i13 + 1;
                int i15 = (bArr3[i14] << 8) | (bArr3[i13] & 255);
                int i16 = this.f2399k;
                if (i6 == 0) {
                    i16 = ((((i13 * 1000) / (i5 - 1)) * (i16 - 100)) / 1000) + 100;
                } else if (i6 == 2) {
                    i16 += (((i13 * 1000) * (100 - i16)) / (i5 - 1)) / 1000;
                }
                int i17 = (i15 * i16) / 100;
                if (i17 >= 32767) {
                    bArr3[i13] = -1;
                    bArr3[i14] = Byte.MAX_VALUE;
                } else if (i17 <= -32768) {
                    bArr3[i13] = 0;
                    bArr3[i14] = Byte.MIN_VALUE;
                } else {
                    bArr3[i13] = (byte) (i17 & 255);
                    bArr3[i14] = (byte) (i17 >> 8);
                }
            }
        }
        l(i5).put(bArr3, 0, i5).flip();
    }
}
