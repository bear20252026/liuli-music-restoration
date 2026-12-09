package Q1;

import A1.InterfaceC0007h;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import u1.InterfaceC1523j;

/* renamed from: Q1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0439k implements p {

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC1523j f6620o;

    /* renamed from: p, reason: collision with root package name */
    public final long f6621p;

    /* renamed from: q, reason: collision with root package name */
    public long f6622q;

    /* renamed from: s, reason: collision with root package name */
    public int f6624s;

    /* renamed from: t, reason: collision with root package name */
    public int f6625t;

    /* renamed from: r, reason: collision with root package name */
    public byte[] f6623r = new byte[65536];

    /* renamed from: n, reason: collision with root package name */
    public final byte[] f6619n = new byte[4096];

    static {
        u1.H.a("media3.extractor");
    }

    public C0439k(InterfaceC0007h interfaceC0007h, long j5, long j6) {
        this.f6620o = interfaceC0007h;
        this.f6622q = j5;
        this.f6621p = j6;
    }

    @Override // Q1.p
    public final boolean a(byte[] bArr, int i5, int i6, boolean z4) {
        int min;
        int i7 = this.f6625t;
        if (i7 == 0) {
            min = 0;
        } else {
            min = Math.min(i7, i6);
            System.arraycopy(this.f6623r, 0, bArr, i5, min);
            t(min);
        }
        int i8 = min;
        while (i8 < i6 && i8 != -1) {
            i8 = r(bArr, i5, i6, i8, z4);
        }
        if (i8 != -1) {
            this.f6622q += i8;
        }
        return i8 != -1;
    }

    @Override // Q1.p
    public final long b() {
        return this.f6621p;
    }

    @Override // Q1.p
    public final void e() {
        this.f6624s = 0;
    }

    @Override // Q1.p
    public final void f(int i5) {
        int min = Math.min(this.f6625t, i5);
        t(min);
        int i6 = min;
        while (i6 < i5 && i6 != -1) {
            i6 = r(this.f6619n, -i6, Math.min(i5, this.f6619n.length + i6), i6, false);
        }
        if (i6 != -1) {
            this.f6622q += i6;
        }
    }

    @Override // Q1.p
    public final boolean i(byte[] bArr, int i5, int i6, boolean z4) {
        if (!k(i6, z4)) {
            return false;
        }
        System.arraycopy(this.f6623r, this.f6624s - i6, bArr, i5, i6);
        return true;
    }

    @Override // Q1.p
    public final long j() {
        return this.f6622q + this.f6624s;
    }

    public final boolean k(int i5, boolean z4) {
        p(i5);
        int i6 = this.f6625t - this.f6624s;
        while (i6 < i5) {
            i6 = r(this.f6623r, this.f6624s, i5, i6, z4);
            if (i6 == -1) {
                return false;
            }
            this.f6625t = this.f6624s + i6;
        }
        this.f6624s += i5;
        return true;
    }

    @Override // Q1.p
    public final void l(byte[] bArr, int i5, int i6) {
        i(bArr, i5, i6, false);
    }

    @Override // Q1.p
    public final void m(int i5) {
        k(i5, false);
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        int i7 = this.f6625t;
        int i8 = 0;
        if (i7 != 0) {
            int min = Math.min(i7, i6);
            System.arraycopy(this.f6623r, 0, bArr, i5, min);
            t(min);
            i8 = min;
        }
        if (i8 == 0) {
            i8 = r(bArr, i5, i6, 0, true);
        }
        if (i8 != -1) {
            this.f6622q += i8;
        }
        return i8;
    }

    @Override // Q1.p
    public final long o() {
        return this.f6622q;
    }

    public final void p(int i5) {
        int i6 = this.f6624s + i5;
        byte[] bArr = this.f6623r;
        if (i6 > bArr.length) {
            this.f6623r = Arrays.copyOf(this.f6623r, x1.y.i(bArr.length * 2, 65536 + i6, i6 + 524288));
        }
    }

    public final int q(byte[] bArr, int i5, int i6) {
        int min;
        p(i6);
        int i7 = this.f6625t;
        int i8 = this.f6624s;
        int i9 = i7 - i8;
        if (i9 == 0) {
            min = r(this.f6623r, i8, i6, 0, true);
            if (min == -1) {
                return -1;
            }
            this.f6625t += min;
        } else {
            min = Math.min(i6, i9);
        }
        System.arraycopy(this.f6623r, this.f6624s, bArr, i5, min);
        this.f6624s += min;
        return min;
    }

    public final int r(byte[] bArr, int i5, int i6, int i7, boolean z4) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int n5 = this.f6620o.n(bArr, i5 + i7, i6 - i7);
        if (n5 != -1) {
            return i7 + n5;
        }
        if (i7 == 0 && z4) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // Q1.p
    public final void readFully(byte[] bArr, int i5, int i6) {
        a(bArr, i5, i6, false);
    }

    public final int s(int i5) {
        int min = Math.min(this.f6625t, i5);
        t(min);
        if (min == 0) {
            byte[] bArr = this.f6619n;
            min = r(bArr, 0, Math.min(i5, bArr.length), 0, true);
        }
        if (min != -1) {
            this.f6622q += min;
        }
        return min;
    }

    public final void t(int i5) {
        int i6 = this.f6625t - i5;
        this.f6625t = i6;
        this.f6624s = 0;
        byte[] bArr = this.f6623r;
        byte[] bArr2 = i6 < bArr.length - 524288 ? new byte[65536 + i6] : bArr;
        System.arraycopy(bArr, i5, bArr2, 0, i6);
        this.f6623r = bArr2;
    }
}
