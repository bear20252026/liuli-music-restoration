package K1;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final N1.e f4443a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4444b;

    /* renamed from: c, reason: collision with root package name */
    public final x1.r f4445c;

    /* renamed from: d, reason: collision with root package name */
    public S f4446d;

    /* renamed from: e, reason: collision with root package name */
    public S f4447e;

    /* renamed from: f, reason: collision with root package name */
    public S f4448f;

    /* renamed from: g, reason: collision with root package name */
    public long f4449g;

    public T(N1.e eVar) {
        this.f4443a = eVar;
        int i5 = eVar.f5918b;
        this.f4444b = i5;
        this.f4445c = new x1.r(32);
        S s5 = new S(0L, i5);
        this.f4446d = s5;
        this.f4447e = s5;
        this.f4448f = s5;
    }

    public static S c(S s5, long j5, ByteBuffer byteBuffer, int i5) {
        while (j5 >= s5.f4440o) {
            s5 = (S) s5.f4442q;
        }
        while (i5 > 0) {
            int min = Math.min(i5, (int) (s5.f4440o - j5));
            N1.a aVar = (N1.a) s5.f4441p;
            byteBuffer.put(aVar.f5911a, ((int) (j5 - s5.f4439n)) + aVar.f5912b, min);
            i5 -= min;
            j5 += min;
            if (j5 == s5.f4440o) {
                s5 = (S) s5.f4442q;
            }
        }
        return s5;
    }

    public static S d(S s5, long j5, byte[] bArr, int i5) {
        while (j5 >= s5.f4440o) {
            s5 = (S) s5.f4442q;
        }
        int i6 = i5;
        while (i6 > 0) {
            int min = Math.min(i6, (int) (s5.f4440o - j5));
            N1.a aVar = (N1.a) s5.f4441p;
            System.arraycopy(aVar.f5911a, ((int) (j5 - s5.f4439n)) + aVar.f5912b, bArr, i5 - i6, min);
            i6 -= min;
            j5 += min;
            if (j5 == s5.f4440o) {
                s5 = (S) s5.f4442q;
            }
        }
        return s5;
    }

    public static S e(S s5, C1.g gVar, H1.g gVar2, x1.r rVar) {
        int i5;
        if (gVar.c(1073741824)) {
            long j5 = gVar2.f3003b;
            rVar.D(1);
            S d5 = d(s5, j5, rVar.f16706a, 1);
            long j6 = j5 + 1;
            byte b5 = rVar.f16706a[0];
            boolean z4 = (b5 & 128) != 0;
            int i6 = b5 & Byte.MAX_VALUE;
            C1.c cVar = gVar.f1141q;
            byte[] bArr = cVar.f1130a;
            if (bArr == null) {
                cVar.f1130a = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            s5 = d(d5, j6, cVar.f1130a, i6);
            long j7 = j6 + i6;
            if (z4) {
                rVar.D(2);
                s5 = d(s5, j7, rVar.f16706a, 2);
                j7 += 2;
                i5 = rVar.A();
            } else {
                i5 = 1;
            }
            int[] iArr = cVar.f1133d;
            if (iArr == null || iArr.length < i5) {
                iArr = new int[i5];
            }
            int[] iArr2 = cVar.f1134e;
            if (iArr2 == null || iArr2.length < i5) {
                iArr2 = new int[i5];
            }
            if (z4) {
                int i7 = i5 * 6;
                rVar.D(i7);
                s5 = d(s5, j7, rVar.f16706a, i7);
                j7 += i7;
                rVar.G(0);
                for (int i8 = 0; i8 < i5; i8++) {
                    iArr[i8] = rVar.A();
                    iArr2[i8] = rVar.y();
                }
            } else {
                iArr[0] = 0;
                iArr2[0] = gVar2.f3002a - ((int) (j7 - gVar2.f3003b));
            }
            Q1.H h5 = (Q1.H) gVar2.f3004c;
            int i9 = x1.y.f16720a;
            byte[] bArr2 = h5.f6532b;
            byte[] bArr3 = cVar.f1130a;
            cVar.f1135f = i5;
            cVar.f1133d = iArr;
            cVar.f1134e = iArr2;
            cVar.f1131b = bArr2;
            cVar.f1130a = bArr3;
            int i10 = h5.f6531a;
            cVar.f1132c = i10;
            int i11 = h5.f6533c;
            cVar.f1136g = i11;
            int i12 = h5.f6534d;
            cVar.f1137h = i12;
            MediaCodec.CryptoInfo cryptoInfo = cVar.f1138i;
            cryptoInfo.numSubSamples = i5;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr2;
            cryptoInfo.iv = bArr3;
            cryptoInfo.mode = i10;
            if (x1.y.f16720a >= 24) {
                E.v vVar = cVar.f1139j;
                vVar.getClass();
                MediaCodec.CryptoInfo.Pattern pattern = (MediaCodec.CryptoInfo.Pattern) vVar.f1835p;
                pattern.set(i11, i12);
                ((MediaCodec.CryptoInfo) vVar.f1834o).setPattern(pattern);
            }
            long j8 = gVar2.f3003b;
            int i13 = (int) (j7 - j8);
            gVar2.f3003b = j8 + i13;
            gVar2.f3002a -= i13;
        }
        if (!gVar.c(268435456)) {
            gVar.g(gVar2.f3002a);
            return c(s5, gVar2.f3003b, gVar.f1142r, gVar2.f3002a);
        }
        rVar.D(4);
        S d6 = d(s5, gVar2.f3003b, rVar.f16706a, 4);
        int y2 = rVar.y();
        gVar2.f3003b += 4;
        gVar2.f3002a -= 4;
        gVar.g(y2);
        S c5 = c(d6, gVar2.f3003b, gVar.f1142r, y2);
        gVar2.f3003b += y2;
        int i14 = gVar2.f3002a - y2;
        gVar2.f3002a = i14;
        ByteBuffer byteBuffer = gVar.f1145u;
        if (byteBuffer == null || byteBuffer.capacity() < i14) {
            gVar.f1145u = ByteBuffer.allocate(i14);
        } else {
            gVar.f1145u.clear();
        }
        return c(c5, gVar2.f3003b, gVar.f1145u, gVar2.f3002a);
    }

    public final void a(long j5) {
        S s5;
        if (j5 == -1) {
            return;
        }
        while (true) {
            s5 = this.f4446d;
            if (j5 < s5.f4440o) {
                break;
            }
            N1.e eVar = this.f4443a;
            N1.a aVar = (N1.a) s5.f4441p;
            synchronized (eVar) {
                N1.a[] aVarArr = eVar.f5922f;
                int i5 = eVar.f5921e;
                eVar.f5921e = i5 + 1;
                aVarArr[i5] = aVar;
                eVar.f5920d--;
                eVar.notifyAll();
            }
            S s6 = this.f4446d;
            s6.f4441p = null;
            S s7 = (S) s6.f4442q;
            s6.f4442q = null;
            this.f4446d = s7;
        }
        if (this.f4447e.f4439n < s5.f4439n) {
            this.f4447e = s5;
        }
    }

    public final int b(int i5) {
        N1.a aVar;
        S s5 = this.f4448f;
        if (((N1.a) s5.f4441p) == null) {
            N1.e eVar = this.f4443a;
            synchronized (eVar) {
                try {
                    int i6 = eVar.f5920d + 1;
                    eVar.f5920d = i6;
                    int i7 = eVar.f5921e;
                    if (i7 > 0) {
                        N1.a[] aVarArr = eVar.f5922f;
                        int i8 = i7 - 1;
                        eVar.f5921e = i8;
                        aVar = aVarArr[i8];
                        aVar.getClass();
                        eVar.f5922f[eVar.f5921e] = null;
                    } else {
                        N1.a aVar2 = new N1.a(new byte[eVar.f5918b], 0);
                        N1.a[] aVarArr2 = eVar.f5922f;
                        if (i6 > aVarArr2.length) {
                            eVar.f5922f = (N1.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                        }
                        aVar = aVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            S s6 = new S(this.f4448f.f4440o, this.f4444b);
            s5.f4441p = aVar;
            s5.f4442q = s6;
        }
        return Math.min(i5, (int) (this.f4448f.f4440o - this.f4449g));
    }
}
