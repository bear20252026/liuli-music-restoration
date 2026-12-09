package Q1;

import java.util.Collections;
import u1.C1529p;
import u1.C1530q;
import u1.L;
import u1.M;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f6641a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6642b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6643c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6644d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6645e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6646f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6647g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6648h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6649i;

    /* renamed from: j, reason: collision with root package name */
    public final long f6650j;

    /* renamed from: k, reason: collision with root package name */
    public final E.v f6651k;

    /* renamed from: l, reason: collision with root package name */
    public final L f6652l;

    public u(byte[] bArr, int i5) {
        K k5 = new K(bArr, bArr.length);
        k5.q(i5 * 8);
        this.f6641a = k5.i(16);
        this.f6642b = k5.i(16);
        this.f6643c = k5.i(24);
        this.f6644d = k5.i(24);
        int i6 = k5.i(20);
        this.f6645e = i6;
        this.f6646f = d(i6);
        this.f6647g = k5.i(3) + 1;
        int i7 = k5.i(5) + 1;
        this.f6648h = i7;
        this.f6649i = a(i7);
        this.f6650j = k5.k(36);
        this.f6651k = null;
        this.f6652l = null;
    }

    public static int a(int i5) {
        if (i5 == 8) {
            return 1;
        }
        if (i5 == 12) {
            return 2;
        }
        if (i5 == 16) {
            return 4;
        }
        if (i5 != 20) {
            return i5 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int d(int i5) {
        switch (i5) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j5 = this.f6650j;
        if (j5 == 0) {
            return -9223372036854775807L;
        }
        return (j5 * 1000000) / this.f6645e;
    }

    public final C1530q c(byte[] bArr, L l5) {
        bArr[4] = Byte.MIN_VALUE;
        int i5 = this.f6644d;
        if (i5 <= 0) {
            i5 = -1;
        }
        L l6 = this.f6652l;
        if (l6 != null) {
            l5 = l6.d(l5);
        }
        C1529p c1529p = new C1529p();
        c1529p.f15406m = M.i("audio/flac");
        c1529p.f15407n = i5;
        c1529p.f15386A = this.f6647g;
        c1529p.f15387B = this.f6645e;
        c1529p.f15388C = x1.y.u(this.f6648h);
        c1529p.f15409p = Collections.singletonList(bArr);
        c1529p.f15403j = l5;
        return new C1530q(c1529p);
    }

    public u(int i5, int i6, int i7, int i8, int i9, int i10, int i11, long j5, E.v vVar, L l5) {
        this.f6641a = i5;
        this.f6642b = i6;
        this.f6643c = i7;
        this.f6644d = i8;
        this.f6645e = i9;
        this.f6646f = d(i9);
        this.f6647g = i10;
        this.f6648h = i11;
        this.f6649i = a(i11);
        this.f6650j = j5;
        this.f6651k = vVar;
        this.f6652l = l5;
    }
}
