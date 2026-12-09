package Q1;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6542a;

    /* renamed from: b, reason: collision with root package name */
    public int f6543b;

    /* renamed from: c, reason: collision with root package name */
    public int f6544c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f6545d;

    /* renamed from: e, reason: collision with root package name */
    public int f6546e;

    public K() {
        this.f6542a = 2;
        this.f6545d = x1.y.f16725f;
    }

    public void a() {
        int i5;
        int i6;
        switch (this.f6542a) {
            case 2:
                int i7 = this.f6543b;
                x1.c.i(i7 >= 0 && (i7 < (i5 = this.f6546e) || (i7 == i5 && this.f6544c == 0)));
                return;
            default:
                int i8 = this.f6544c;
                x1.c.i(i8 >= 0 && (i8 < (i6 = this.f6543b) || (i8 == i6 && this.f6546e == 0)));
                return;
        }
    }

    public int b() {
        return ((this.f6546e - this.f6543b) * 8) - this.f6544c;
    }

    public void c() {
        if (this.f6544c == 0) {
            return;
        }
        this.f6544c = 0;
        this.f6543b++;
        a();
    }

    public boolean d(int i5) {
        int i6 = this.f6544c;
        int i7 = i5 / 8;
        int i8 = i6 + i7;
        int i9 = (this.f6546e + i5) - (i7 * 8);
        if (i9 > 7) {
            i8++;
            i9 -= 8;
        }
        while (true) {
            i6++;
            if (i6 > i8 || i8 >= this.f6543b) {
                break;
            }
            if (r(i6)) {
                i8++;
                i6 += 2;
            }
        }
        int i10 = this.f6543b;
        if (i8 >= i10) {
            return i8 == i10 && i9 == 0;
        }
        return true;
    }

    public boolean e() {
        int i5 = this.f6544c;
        int i6 = this.f6546e;
        int i7 = 0;
        while (this.f6544c < this.f6543b && !h()) {
            i7++;
        }
        boolean z4 = this.f6544c == this.f6543b;
        this.f6544c = i5;
        this.f6546e = i6;
        return !z4 && d((i7 * 2) + 1);
    }

    public int f() {
        x1.c.i(this.f6544c == 0);
        return this.f6543b;
    }

    public int g() {
        return (this.f6543b * 8) + this.f6544c;
    }

    public boolean h() {
        switch (this.f6542a) {
            case 0:
                boolean z4 = (((this.f6545d[this.f6544c] & 255) >> this.f6546e) & 1) == 1;
                t(1);
                return z4;
            case 1:
            default:
                boolean z5 = (this.f6545d[this.f6544c] & (128 >> this.f6546e)) != 0;
                s();
                return z5;
            case 2:
                boolean z6 = (this.f6545d[this.f6543b] & (128 >> this.f6544c)) != 0;
                s();
                return z6;
        }
    }

    public int i(int i5) {
        switch (this.f6542a) {
            case 0:
                int i6 = this.f6544c;
                int min = Math.min(i5, 8 - this.f6546e);
                int i7 = i6 + 1;
                byte[] bArr = this.f6545d;
                int i8 = ((bArr[i6] & 255) >> this.f6546e) & (255 >> (8 - min));
                while (min < i5) {
                    i8 |= (bArr[i7] & 255) << min;
                    min += 8;
                    i7++;
                }
                int i9 = i8 & ((-1) >>> (32 - i5));
                t(i5);
                return i9;
            case 1:
            default:
                this.f6546e += i5;
                int i10 = 0;
                while (true) {
                    int i11 = this.f6546e;
                    if (i11 <= 8) {
                        byte[] bArr2 = this.f6545d;
                        int i12 = this.f6544c;
                        int i13 = ((-1) >>> (32 - i5)) & (i10 | ((bArr2[i12] & 255) >> (8 - i11)));
                        if (i11 == 8) {
                            this.f6546e = 0;
                            this.f6544c = i12 + (r(i12 + 1) ? 2 : 1);
                        }
                        a();
                        return i13;
                    }
                    int i14 = i11 - 8;
                    this.f6546e = i14;
                    byte[] bArr3 = this.f6545d;
                    int i15 = this.f6544c;
                    i10 |= (bArr3[i15] & 255) << i14;
                    if (!r(i15 + 1)) {
                        r3 = 1;
                    }
                    this.f6544c = i15 + r3;
                }
            case 2:
                if (i5 == 0) {
                    return 0;
                }
                this.f6544c += i5;
                int i16 = 0;
                while (true) {
                    int i17 = this.f6544c;
                    if (i17 <= 8) {
                        byte[] bArr4 = this.f6545d;
                        int i18 = this.f6543b;
                        int i19 = ((-1) >>> (32 - i5)) & (i16 | ((bArr4[i18] & 255) >> (8 - i17)));
                        if (i17 == 8) {
                            this.f6544c = 0;
                            this.f6543b = i18 + 1;
                        }
                        a();
                        return i19;
                    }
                    int i20 = i17 - 8;
                    this.f6544c = i20;
                    byte[] bArr5 = this.f6545d;
                    int i21 = this.f6543b;
                    this.f6543b = i21 + 1;
                    i16 |= (bArr5[i21] & 255) << i20;
                }
        }
    }

    public void j(byte[] bArr, int i5) {
        int i6 = i5 >> 3;
        for (int i7 = 0; i7 < i6; i7++) {
            byte[] bArr2 = this.f6545d;
            int i8 = this.f6543b;
            int i9 = i8 + 1;
            this.f6543b = i9;
            byte b5 = bArr2[i8];
            int i10 = this.f6544c;
            byte b6 = (byte) (b5 << i10);
            bArr[i7] = b6;
            bArr[i7] = (byte) (((255 & bArr2[i9]) >> (8 - i10)) | b6);
        }
        int i11 = i5 & 7;
        if (i11 == 0) {
            return;
        }
        byte b7 = (byte) (bArr[i6] & (255 >> i11));
        bArr[i6] = b7;
        int i12 = this.f6544c;
        if (i12 + i11 > 8) {
            byte[] bArr3 = this.f6545d;
            int i13 = this.f6543b;
            this.f6543b = i13 + 1;
            bArr[i6] = (byte) (b7 | ((bArr3[i13] & 255) << i12));
            this.f6544c = i12 - 8;
        }
        int i14 = this.f6544c + i11;
        this.f6544c = i14;
        byte[] bArr4 = this.f6545d;
        int i15 = this.f6543b;
        bArr[i6] = (byte) (((byte) (((255 & bArr4[i15]) >> (8 - i14)) << (8 - i11))) | bArr[i6]);
        if (i14 == 8) {
            this.f6544c = 0;
            this.f6543b = i15 + 1;
        }
        a();
    }

    public long k(int i5) {
        if (i5 <= 32) {
            int i6 = i(i5);
            int i7 = x1.y.f16720a;
            return 4294967295L & i6;
        }
        int i8 = i(i5 - 32);
        int i9 = i(32);
        int i10 = x1.y.f16720a;
        return (4294967295L & i9) | ((i8 & 4294967295L) << 32);
    }

    public void l(byte[] bArr, int i5) {
        x1.c.i(this.f6544c == 0);
        System.arraycopy(this.f6545d, this.f6543b, bArr, 0, i5);
        this.f6543b += i5;
        a();
    }

    public int m() {
        int i5 = 0;
        while (!h()) {
            i5++;
        }
        return ((1 << i5) - 1) + (i5 > 0 ? i(i5) : 0);
    }

    public int n() {
        int m2 = m();
        return ((m2 + 1) / 2) * (m2 % 2 == 0 ? -1 : 1);
    }

    public void o(x1.r rVar) {
        p(rVar.f16706a, rVar.f16708c);
        q(rVar.f16707b * 8);
    }

    public void p(byte[] bArr, int i5) {
        this.f6545d = bArr;
        this.f6543b = 0;
        this.f6544c = 0;
        this.f6546e = i5;
    }

    public void q(int i5) {
        int i6 = i5 / 8;
        this.f6543b = i6;
        this.f6544c = i5 - (i6 * 8);
        a();
    }

    public boolean r(int i5) {
        if (2 <= i5 && i5 < this.f6543b) {
            byte[] bArr = this.f6545d;
            if (bArr[i5] == 3 && bArr[i5 - 2] == 0 && bArr[i5 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public void s() {
        switch (this.f6542a) {
            case 2:
                int i5 = this.f6544c + 1;
                this.f6544c = i5;
                if (i5 == 8) {
                    this.f6544c = 0;
                    this.f6543b++;
                }
                a();
                return;
            default:
                int i6 = this.f6546e + 1;
                this.f6546e = i6;
                if (i6 == 8) {
                    this.f6546e = 0;
                    int i7 = this.f6544c;
                    this.f6544c = i7 + (r(i7 + 1) ? 2 : 1);
                }
                a();
                return;
        }
    }

    public void t(int i5) {
        int i6;
        switch (this.f6542a) {
            case 0:
                int i7 = i5 / 8;
                int i8 = this.f6544c + i7;
                this.f6544c = i8;
                int i9 = (i5 - (i7 * 8)) + this.f6546e;
                this.f6546e = i9;
                boolean z4 = true;
                if (i9 > 7) {
                    this.f6544c = i8 + 1;
                    this.f6546e = i9 - 8;
                }
                int i10 = this.f6544c;
                if (i10 < 0 || (i10 >= (i6 = this.f6543b) && (i10 != i6 || this.f6546e != 0))) {
                    z4 = false;
                }
                x1.c.i(z4);
                return;
            case 1:
            default:
                int i11 = this.f6544c;
                int i12 = i5 / 8;
                int i13 = i11 + i12;
                this.f6544c = i13;
                int i14 = (i5 - (i12 * 8)) + this.f6546e;
                this.f6546e = i14;
                if (i14 > 7) {
                    this.f6544c = i13 + 1;
                    this.f6546e = i14 - 8;
                }
                while (true) {
                    i11++;
                    if (i11 > this.f6544c) {
                        a();
                        return;
                    } else if (r(i11)) {
                        this.f6544c++;
                        i11 += 2;
                    }
                }
            case 2:
                int i15 = i5 / 8;
                int i16 = this.f6543b + i15;
                this.f6543b = i16;
                int i17 = (i5 - (i15 * 8)) + this.f6544c;
                this.f6544c = i17;
                if (i17 > 7) {
                    this.f6543b = i16 + 1;
                    this.f6544c = i17 - 8;
                }
                a();
                return;
        }
    }

    public void u(int i5) {
        x1.c.i(this.f6544c == 0);
        this.f6543b += i5;
        a();
    }

    public K(byte[] bArr) {
        this.f6542a = 0;
        this.f6545d = bArr;
        this.f6543b = bArr.length;
    }

    public K(byte[] bArr, int i5, int i6) {
        this.f6542a = 3;
        this.f6545d = bArr;
        this.f6544c = i5;
        this.f6543b = i6;
        this.f6546e = 0;
        a();
    }

    public K(byte[] bArr, int i5) {
        this.f6542a = 2;
        this.f6545d = bArr;
        this.f6546e = i5;
    }

    public K(int i5, int i6) {
        this.f6542a = 1;
        this.f6543b = i5;
        this.f6544c = i6;
        this.f6545d = new byte[(i6 * 2) - 1];
        this.f6546e = 0;
    }
}
