package r4;

import f1.AbstractC0703a;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import p3.AbstractC1304l;

/* renamed from: r4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1392h implements InterfaceC1394j, InterfaceC1393i, Cloneable, ByteChannel {

    /* renamed from: n, reason: collision with root package name */
    public C f14153n;

    /* renamed from: o, reason: collision with root package name */
    public long f14154o;

    public final String A(long j5, Charset charset) {
        C3.l.f(charset, "charset");
        if (j5 < 0 || j5 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount: ").toString());
        }
        if (this.f14154o < j5) {
            throw new EOFException();
        }
        if (j5 == 0) {
            return "";
        }
        C c5 = this.f14153n;
        C3.l.c(c5);
        int i5 = c5.f14116b;
        if (i5 + j5 > c5.f14117c) {
            return new String(x(j5), charset);
        }
        int i6 = (int) j5;
        String str = new String(c5.f14115a, i5, i6, charset);
        int i7 = c5.f14116b + i6;
        c5.f14116b = i7;
        this.f14154o -= j5;
        if (i7 == c5.f14117c) {
            this.f14153n = c5.a();
            D.a(c5);
        }
        return str;
    }

    public final C1395k B(int i5) {
        if (i5 == 0) {
            return C1395k.f14155q;
        }
        e3.d.H(this.f14154o, 0L, i5);
        C c5 = this.f14153n;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            C3.l.c(c5);
            int i9 = c5.f14117c;
            int i10 = c5.f14116b;
            if (i9 == i10) {
                throw new AssertionError("s.limit == s.pos");
            }
            i7 += i9 - i10;
            i8++;
            c5 = c5.f14120f;
        }
        byte[][] bArr = new byte[i8];
        int[] iArr = new int[i8 * 2];
        C c6 = this.f14153n;
        int i11 = 0;
        while (i6 < i5) {
            C3.l.c(c6);
            bArr[i11] = c6.f14115a;
            i6 += c6.f14117c - c6.f14116b;
            iArr[i11] = Math.min(i6, i5);
            iArr[i11 + i8] = c6.f14116b;
            c6.f14118d = true;
            i11++;
            c6 = c6.f14120f;
        }
        return new E(bArr, iArr);
    }

    public final C C(int i5) {
        if (i5 < 1 || i5 > 8192) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        C c5 = this.f14153n;
        if (c5 == null) {
            C b5 = D.b();
            this.f14153n = b5;
            b5.f14121g = b5;
            b5.f14120f = b5;
            return b5;
        }
        C c6 = c5.f14121g;
        C3.l.c(c6);
        if (c6.f14117c + i5 <= 8192 && c6.f14119e) {
            return c6;
        }
        C b6 = D.b();
        c6.b(b6);
        return b6;
    }

    @Override // r4.InterfaceC1394j
    public final long D() {
        long j5;
        if (this.f14154o < 8) {
            throw new EOFException();
        }
        C c5 = this.f14153n;
        C3.l.c(c5);
        int i5 = c5.f14116b;
        int i6 = c5.f14117c;
        if (i6 - i5 < 8) {
            j5 = ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        } else {
            byte[] bArr = c5.f14115a;
            int i7 = i5 + 7;
            long j6 = ((bArr[i5] & 255) << 56) | ((bArr[i5 + 1] & 255) << 48) | ((bArr[i5 + 2] & 255) << 40) | ((bArr[i5 + 3] & 255) << 32) | ((bArr[i5 + 4] & 255) << 24) | ((bArr[i5 + 5] & 255) << 16) | ((bArr[i5 + 6] & 255) << 8);
            int i8 = i5 + 8;
            long j7 = j6 | (bArr[i7] & 255);
            this.f14154o -= 8;
            if (i8 == i6) {
                this.f14153n = c5.a();
                D.a(c5);
            } else {
                c5.f14116b = i8;
            }
            j5 = j7;
        }
        return ((j5 & 255) << 56) | (((-72057594037927936L) & j5) >>> 56) | ((71776119061217280L & j5) >>> 40) | ((280375465082880L & j5) >>> 24) | ((1095216660480L & j5) >>> 8) | ((4278190080L & j5) << 8) | ((16711680 & j5) << 24) | ((65280 & j5) << 40);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [r4.h, java.lang.Object] */
    @Override // r4.InterfaceC1394j
    public final String E(long j5) {
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "limit < 0: ").toString());
        }
        long j6 = j5 != Long.MAX_VALUE ? j5 + 1 : Long.MAX_VALUE;
        long i5 = i((byte) 10, 0L, j6);
        if (i5 != -1) {
            return s4.a.a(this, i5);
        }
        if (j6 < this.f14154o && g(j6 - 1) == 13 && g(j6) == 10) {
            return s4.a.a(this, j6);
        }
        ?? obj = new Object();
        f(obj, 0L, Math.min(32, this.f14154o));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f14154o, j5) + " content=" + obj.k(obj.f14154o).e() + (char) 8230);
    }

    public final void F(C1395k c1395k) {
        C3.l.f(c1395k, "byteString");
        c1395k.r(this, c1395k.d());
    }

    @Override // r4.H
    public final long G(C1392h c1392h, long j5) {
        C3.l.f(c1392h, "sink");
        if (j5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount < 0: ").toString());
        }
        long j6 = this.f14154o;
        if (j6 == 0) {
            return -1L;
        }
        if (j5 > j6) {
            j5 = j6;
        }
        c1392h.e(this, j5);
        return j5;
    }

    public final void H(byte[] bArr, int i5, int i6) {
        C3.l.f(bArr, "source");
        long j5 = i6;
        e3.d.H(bArr.length, i5, j5);
        int i7 = i6 + i5;
        while (i5 < i7) {
            C C4 = C(1);
            int min = Math.min(i7 - i5, 8192 - C4.f14117c);
            int i8 = i5 + min;
            AbstractC1304l.G(C4.f14117c, i5, i8, bArr, C4.f14115a);
            C4.f14117c += min;
            i5 = i8;
        }
        this.f14154o += j5;
    }

    public final void I(H h5) {
        C3.l.f(h5, "source");
        do {
        } while (h5.G(this, 8192L) != -1);
    }

    @Override // r4.InterfaceC1394j
    public final void J(long j5) {
        if (this.f14154o < j5) {
            throw new EOFException();
        }
    }

    @Override // r4.InterfaceC1393i
    public final /* bridge */ /* synthetic */ InterfaceC1393i K(String str) {
        X(str);
        return this;
    }

    @Override // r4.InterfaceC1394j
    public final int L(x xVar) {
        C3.l.f(xVar, "options");
        int b5 = s4.a.b(this, xVar, false);
        if (b5 == -1) {
            return -1;
        }
        l(xVar.f14188n[b5].d());
        return b5;
    }

    @Override // r4.InterfaceC1393i
    public final /* bridge */ /* synthetic */ InterfaceC1393i M(long j5) {
        S(j5);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a8 A[EDGE_INSN: B:40:0x00a8->B:37:0x00a8 BREAK  A[LOOP:0: B:4:0x0012->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0  */
    /* JADX WARN: Type inference failed for: r1v9, types: [r4.h, java.lang.Object] */
    @Override // r4.InterfaceC1394j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long N() {
        /*
            r18 = this;
            r0 = r18
            r1 = 4
            r2 = 48
            r3 = 0
            r4 = 1
            long r5 = r0.f14154o
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto Laf
            r9 = r3
            r10 = r9
            r5 = r7
        L12:
            r4.C r11 = r0.f14153n
            C3.l.c(r11)
            int r12 = r11.f14116b
            int r13 = r11.f14117c
        L1b:
            if (r12 >= r13) goto L94
            byte[] r14 = r11.f14115a
            r14 = r14[r12]
            if (r14 < r2) goto L2a
            r15 = 57
            if (r14 > r15) goto L2a
            int r15 = r14 + (-48)
            goto L3f
        L2a:
            r15 = 97
            if (r14 < r15) goto L35
            r15 = 102(0x66, float:1.43E-43)
            if (r14 > r15) goto L35
            int r15 = r14 + (-87)
            goto L3f
        L35:
            r15 = 65
            if (r14 < r15) goto L6c
            r15 = 70
            if (r14 > r15) goto L6c
            int r15 = r14 + (-55)
        L3f:
            r16 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r16 = r5 & r16
            int r16 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
            if (r16 != 0) goto L4d
            long r5 = r5 << r1
            long r14 = (long) r15
            long r5 = r5 | r14
            int r12 = r12 + r4
            int r9 = r9 + r4
            goto L1b
        L4d:
            r4.h r1 = new r4.h
            r1.<init>()
            r1.T(r5)
            r1.Q(r14)
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            long r3 = r1.f14154o
            java.nio.charset.Charset r5 = K3.a.f4666a
            java.lang.String r1 = r1.A(r3, r5)
            java.lang.String r3 = "Number too large: "
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        L6c:
            if (r9 == 0) goto L70
            r10 = r4
            goto L94
        L70:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            char[] r5 = s4.b.f14701a
            int r1 = r14 >> 4
            r1 = r1 & 15
            char r1 = r5[r1]
            r6 = r14 & 15
            char r5 = r5[r6]
            r6 = 2
            char[] r6 = new char[r6]
            r6[r3] = r1
            r6[r4] = r5
            java.lang.String r1 = new java.lang.String
            r1.<init>(r6)
            java.lang.String r3 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        L94:
            if (r12 != r13) goto La0
            r4.C r12 = r11.a()
            r0.f14153n = r12
            r4.D.a(r11)
            goto La2
        La0:
            r11.f14116b = r12
        La2:
            if (r10 != 0) goto La8
            r4.C r11 = r0.f14153n
            if (r11 != 0) goto L12
        La8:
            long r1 = r0.f14154o
            long r3 = (long) r9
            long r1 = r1 - r3
            r0.f14154o = r1
            return r5
        Laf:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.C1392h.N():long");
    }

    @Override // r4.InterfaceC1394j
    public final long O(A a5) {
        long j5 = this.f14154o;
        if (j5 > 0) {
            a5.e(this, j5);
        }
        return j5;
    }

    @Override // r4.InterfaceC1394j
    public final String P(Charset charset) {
        return A(this.f14154o, charset);
    }

    public final void Q(int i5) {
        C C4 = C(1);
        int i6 = C4.f14117c;
        C4.f14117c = i6 + 1;
        C4.f14115a[i6] = (byte) i5;
        this.f14154o++;
    }

    @Override // r4.InterfaceC1394j
    public final InputStream R() {
        return new C1391g(this, 0);
    }

    public final void S(long j5) {
        boolean z4;
        byte[] bArr;
        if (j5 == 0) {
            Q(48);
            return;
        }
        int i5 = 1;
        if (j5 < 0) {
            j5 = -j5;
            if (j5 < 0) {
                X("-9223372036854775808");
                return;
            }
            z4 = true;
        } else {
            z4 = false;
        }
        if (j5 >= 100000000) {
            i5 = j5 < 1000000000000L ? j5 < 10000000000L ? j5 < 1000000000 ? 9 : 10 : j5 < 100000000000L ? 11 : 12 : j5 < 1000000000000000L ? j5 < 10000000000000L ? 13 : j5 < 100000000000000L ? 14 : 15 : j5 < 100000000000000000L ? j5 < 10000000000000000L ? 16 : 17 : j5 < 1000000000000000000L ? 18 : 19;
        } else if (j5 >= 10000) {
            i5 = j5 < 1000000 ? j5 < 100000 ? 5 : 6 : j5 < 10000000 ? 7 : 8;
        } else if (j5 >= 100) {
            i5 = j5 < 1000 ? 3 : 4;
        } else if (j5 >= 10) {
            i5 = 2;
        }
        if (z4) {
            i5++;
        }
        C C4 = C(i5);
        int i6 = C4.f14117c + i5;
        while (true) {
            bArr = C4.f14115a;
            if (j5 == 0) {
                break;
            }
            long j6 = 10;
            i6--;
            bArr[i6] = s4.a.f14700a[(int) (j5 % j6)];
            j5 /= j6;
        }
        if (z4) {
            bArr[i6 - 1] = 45;
        }
        C4.f14117c += i5;
        this.f14154o += i5;
    }

    public final void T(long j5) {
        if (j5 == 0) {
            Q(48);
            return;
        }
        long j6 = (j5 >>> 1) | j5;
        long j7 = j6 | (j6 >>> 2);
        long j8 = j7 | (j7 >>> 4);
        long j9 = j8 | (j8 >>> 8);
        long j10 = j9 | (j9 >>> 16);
        long j11 = j10 | (j10 >>> 32);
        long j12 = j11 - ((j11 >>> 1) & 6148914691236517205L);
        long j13 = ((j12 >>> 2) & 3689348814741910323L) + (j12 & 3689348814741910323L);
        long j14 = ((j13 >>> 4) + j13) & 1085102592571150095L;
        long j15 = j14 + (j14 >>> 8);
        long j16 = j15 + (j15 >>> 16);
        int i5 = (int) ((((j16 & 63) + ((j16 >>> 32) & 63)) + 3) / 4);
        C C4 = C(i5);
        int i6 = C4.f14117c;
        for (int i7 = (i6 + i5) - 1; i7 >= i6; i7--) {
            C4.f14115a[i7] = s4.a.f14700a[(int) (15 & j5)];
            j5 >>>= 4;
        }
        C4.f14117c += i5;
        this.f14154o += i5;
    }

    public final void U(int i5) {
        C C4 = C(4);
        int i6 = C4.f14117c;
        byte[] bArr = C4.f14115a;
        bArr[i6] = (byte) ((i5 >>> 24) & 255);
        bArr[i6 + 1] = (byte) ((i5 >>> 16) & 255);
        bArr[i6 + 2] = (byte) ((i5 >>> 8) & 255);
        bArr[i6 + 3] = (byte) (i5 & 255);
        C4.f14117c = i6 + 4;
        this.f14154o += 4;
    }

    public final void V(int i5) {
        C C4 = C(2);
        int i6 = C4.f14117c;
        byte[] bArr = C4.f14115a;
        bArr[i6] = (byte) ((i5 >>> 8) & 255);
        bArr[i6 + 1] = (byte) (i5 & 255);
        C4.f14117c = i6 + 2;
        this.f14154o += 2;
    }

    public final void W(int i5, int i6, String str) {
        char charAt;
        C3.l.f(str, "string");
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC0703a.g("beginIndex < 0: ", i5).toString());
        }
        if (i6 < i5) {
            throw new IllegalArgumentException(B1.s.e(i6, i5, "endIndex < beginIndex: ", " < ").toString());
        }
        if (i6 > str.length()) {
            StringBuilder j5 = AbstractC0703a.j("endIndex > string.length: ", i6, " > ");
            j5.append(str.length());
            throw new IllegalArgumentException(j5.toString().toString());
        }
        while (i5 < i6) {
            char charAt2 = str.charAt(i5);
            if (charAt2 < 128) {
                C C4 = C(1);
                int i7 = C4.f14117c - i5;
                int min = Math.min(i6, 8192 - i7);
                int i8 = i5 + 1;
                byte[] bArr = C4.f14115a;
                bArr[i5 + i7] = (byte) charAt2;
                while (true) {
                    i5 = i8;
                    if (i5 >= min || (charAt = str.charAt(i5)) >= 128) {
                        break;
                    }
                    i8 = i5 + 1;
                    bArr[i5 + i7] = (byte) charAt;
                }
                int i9 = C4.f14117c;
                int i10 = (i7 + i5) - i9;
                C4.f14117c = i9 + i10;
                this.f14154o += i10;
            } else {
                if (charAt2 < 2048) {
                    C C5 = C(2);
                    int i11 = C5.f14117c;
                    byte[] bArr2 = C5.f14115a;
                    bArr2[i11] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i11 + 1] = (byte) ((charAt2 & '?') | 128);
                    C5.f14117c = i11 + 2;
                    this.f14154o += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    C C6 = C(3);
                    int i12 = C6.f14117c;
                    byte[] bArr3 = C6.f14115a;
                    bArr3[i12] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i12 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i12 + 2] = (byte) ((charAt2 & '?') | 128);
                    C6.f14117c = i12 + 3;
                    this.f14154o += 3;
                } else {
                    int i13 = i5 + 1;
                    char charAt3 = i13 < i6 ? str.charAt(i13) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        Q(63);
                        i5 = i13;
                    } else {
                        int i14 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        C C7 = C(4);
                        int i15 = C7.f14117c;
                        byte[] bArr4 = C7.f14115a;
                        bArr4[i15] = (byte) ((i14 >> 18) | 240);
                        bArr4[i15 + 1] = (byte) (((i14 >> 12) & 63) | 128);
                        bArr4[i15 + 2] = (byte) (((i14 >> 6) & 63) | 128);
                        bArr4[i15 + 3] = (byte) ((i14 & 63) | 128);
                        C7.f14117c = i15 + 4;
                        this.f14154o += 4;
                        i5 += 2;
                    }
                }
                i5++;
            }
        }
    }

    public final void X(String str) {
        C3.l.f(str, "string");
        W(0, str.length(), str);
    }

    public final void Y(int i5) {
        if (i5 < 128) {
            Q(i5);
            return;
        }
        if (i5 < 2048) {
            C C4 = C(2);
            int i6 = C4.f14117c;
            byte[] bArr = C4.f14115a;
            bArr[i6] = (byte) ((i5 >> 6) | 192);
            bArr[i6 + 1] = (byte) ((i5 & 63) | 128);
            C4.f14117c = i6 + 2;
            this.f14154o += 2;
            return;
        }
        if (55296 <= i5 && i5 < 57344) {
            Q(63);
            return;
        }
        if (i5 < 65536) {
            C C5 = C(3);
            int i7 = C5.f14117c;
            byte[] bArr2 = C5.f14115a;
            bArr2[i7] = (byte) ((i5 >> 12) | 224);
            bArr2[i7 + 1] = (byte) (((i5 >> 6) & 63) | 128);
            bArr2[i7 + 2] = (byte) ((i5 & 63) | 128);
            C5.f14117c = i7 + 3;
            this.f14154o += 3;
            return;
        }
        if (i5 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x".concat(e3.d.b0(i5)));
        }
        C C6 = C(4);
        int i8 = C6.f14117c;
        byte[] bArr3 = C6.f14115a;
        bArr3[i8] = (byte) ((i5 >> 18) | 240);
        bArr3[i8 + 1] = (byte) (((i5 >> 12) & 63) | 128);
        bArr3[i8 + 2] = (byte) (((i5 >> 6) & 63) | 128);
        bArr3[i8 + 3] = (byte) ((i5 & 63) | 128);
        C6.f14117c = i8 + 4;
        this.f14154o += 4;
    }

    @Override // r4.H
    public final J a() {
        return J.f14128d;
    }

    public final void b() {
        l(this.f14154o);
    }

    public final long c() {
        long j5 = this.f14154o;
        if (j5 == 0) {
            return 0L;
        }
        C c5 = this.f14153n;
        C3.l.c(c5);
        C c6 = c5.f14121g;
        C3.l.c(c6);
        if (c6.f14117c < 8192 && c6.f14119e) {
            j5 -= r3 - c6.f14116b;
        }
        return j5;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [r4.h, java.lang.Object] */
    public final Object clone() {
        ?? obj = new Object();
        if (this.f14154o != 0) {
            C c5 = this.f14153n;
            C3.l.c(c5);
            C c6 = c5.c();
            obj.f14153n = c6;
            c6.f14121g = c6;
            c6.f14120f = c6;
            for (C c7 = c5.f14120f; c7 != c5; c7 = c7.f14120f) {
                C c8 = c6.f14121g;
                C3.l.c(c8);
                C3.l.c(c7);
                c8.b(c7.c());
            }
            obj.f14154o = this.f14154o;
        }
        return obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, r4.F
    public final void close() {
    }

    @Override // r4.InterfaceC1393i
    public final /* bridge */ /* synthetic */ InterfaceC1393i d(C1395k c1395k) {
        F(c1395k);
        return this;
    }

    @Override // r4.F
    public final void e(C1392h c1392h, long j5) {
        C b5;
        C3.l.f(c1392h, "source");
        if (c1392h == this) {
            throw new IllegalArgumentException("source == this".toString());
        }
        e3.d.H(c1392h.f14154o, 0L, j5);
        while (j5 > 0) {
            C c5 = c1392h.f14153n;
            C3.l.c(c5);
            int i5 = c5.f14117c;
            C c6 = c1392h.f14153n;
            C3.l.c(c6);
            long j6 = i5 - c6.f14116b;
            int i6 = 0;
            if (j5 < j6) {
                C c7 = this.f14153n;
                C c8 = c7 != null ? c7.f14121g : null;
                if (c8 != null && c8.f14119e) {
                    if ((c8.f14117c + j5) - (c8.f14118d ? 0 : c8.f14116b) <= 8192) {
                        C c9 = c1392h.f14153n;
                        C3.l.c(c9);
                        c9.d(c8, (int) j5);
                        c1392h.f14154o -= j5;
                        this.f14154o += j5;
                        return;
                    }
                }
                C c10 = c1392h.f14153n;
                C3.l.c(c10);
                int i7 = (int) j5;
                if (i7 <= 0 || i7 > c10.f14117c - c10.f14116b) {
                    throw new IllegalArgumentException("byteCount out of range".toString());
                }
                if (i7 >= 1024) {
                    b5 = c10.c();
                } else {
                    b5 = D.b();
                    int i8 = c10.f14116b;
                    AbstractC1304l.G(0, i8, i8 + i7, c10.f14115a, b5.f14115a);
                }
                b5.f14117c = b5.f14116b + i7;
                c10.f14116b += i7;
                C c11 = c10.f14121g;
                C3.l.c(c11);
                c11.b(b5);
                c1392h.f14153n = b5;
            }
            C c12 = c1392h.f14153n;
            C3.l.c(c12);
            long j7 = c12.f14117c - c12.f14116b;
            c1392h.f14153n = c12.a();
            C c13 = this.f14153n;
            if (c13 == null) {
                this.f14153n = c12;
                c12.f14121g = c12;
                c12.f14120f = c12;
            } else {
                C c14 = c13.f14121g;
                C3.l.c(c14);
                c14.b(c12);
                C c15 = c12.f14121g;
                if (c15 == c12) {
                    throw new IllegalStateException("cannot compact".toString());
                }
                C3.l.c(c15);
                if (c15.f14119e) {
                    int i9 = c12.f14117c - c12.f14116b;
                    C c16 = c12.f14121g;
                    C3.l.c(c16);
                    int i10 = 8192 - c16.f14117c;
                    C c17 = c12.f14121g;
                    C3.l.c(c17);
                    if (!c17.f14118d) {
                        C c18 = c12.f14121g;
                        C3.l.c(c18);
                        i6 = c18.f14116b;
                    }
                    if (i9 <= i10 + i6) {
                        C c19 = c12.f14121g;
                        C3.l.c(c19);
                        c12.d(c19, i9);
                        c12.a();
                        D.a(c12);
                    }
                }
            }
            c1392h.f14154o -= j7;
            this.f14154o += j7;
            j5 -= j7;
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1392h) {
                long j5 = this.f14154o;
                C1392h c1392h = (C1392h) obj;
                if (j5 == c1392h.f14154o) {
                    if (j5 != 0) {
                        C c5 = this.f14153n;
                        C3.l.c(c5);
                        C c6 = c1392h.f14153n;
                        C3.l.c(c6);
                        int i5 = c5.f14116b;
                        int i6 = c6.f14116b;
                        long j6 = 0;
                        while (j6 < this.f14154o) {
                            long min = Math.min(c5.f14117c - i5, c6.f14117c - i6);
                            long j7 = 0;
                            while (j7 < min) {
                                int i7 = i5 + 1;
                                byte b5 = c5.f14115a[i5];
                                int i8 = i6 + 1;
                                if (b5 == c6.f14115a[i6]) {
                                    j7++;
                                    i6 = i8;
                                    i5 = i7;
                                }
                            }
                            if (i5 == c5.f14117c) {
                                C c7 = c5.f14120f;
                                C3.l.c(c7);
                                i5 = c7.f14116b;
                                c5 = c7;
                            }
                            if (i6 == c6.f14117c) {
                                c6 = c6.f14120f;
                                C3.l.c(c6);
                                i6 = c6.f14116b;
                            }
                            j6 += min;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void f(C1392h c1392h, long j5, long j6) {
        C3.l.f(c1392h, "out");
        e3.d.H(this.f14154o, j5, j6);
        if (j6 == 0) {
            return;
        }
        c1392h.f14154o += j6;
        C c5 = this.f14153n;
        while (true) {
            C3.l.c(c5);
            long j7 = c5.f14117c - c5.f14116b;
            if (j5 < j7) {
                break;
            }
            j5 -= j7;
            c5 = c5.f14120f;
        }
        while (j6 > 0) {
            C3.l.c(c5);
            C c6 = c5.c();
            int i5 = c6.f14116b + ((int) j5);
            c6.f14116b = i5;
            c6.f14117c = Math.min(i5 + ((int) j6), c6.f14117c);
            C c7 = c1392h.f14153n;
            if (c7 == null) {
                c6.f14121g = c6;
                c6.f14120f = c6;
                c1392h.f14153n = c6;
            } else {
                C c8 = c7.f14121g;
                C3.l.c(c8);
                c8.b(c6);
            }
            j6 -= c6.f14117c - c6.f14116b;
            c5 = c5.f14120f;
            j5 = 0;
        }
    }

    @Override // r4.InterfaceC1393i, r4.F, java.io.Flushable
    public final void flush() {
    }

    public final byte g(long j5) {
        e3.d.H(this.f14154o, j5, 1L);
        C c5 = this.f14153n;
        if (c5 == null) {
            C3.l.c(null);
            throw null;
        }
        long j6 = this.f14154o;
        if (j6 - j5 < j5) {
            while (j6 > j5) {
                c5 = c5.f14121g;
                C3.l.c(c5);
                j6 -= c5.f14117c - c5.f14116b;
            }
            return c5.f14115a[(int) ((c5.f14116b + j5) - j6)];
        }
        long j7 = 0;
        while (true) {
            int i5 = c5.f14117c;
            int i6 = c5.f14116b;
            long j8 = (i5 - i6) + j7;
            if (j8 > j5) {
                return c5.f14115a[(int) ((i6 + j5) - j7)];
            }
            c5 = c5.f14120f;
            C3.l.c(c5);
            j7 = j8;
        }
    }

    @Override // r4.InterfaceC1393i
    public final /* bridge */ /* synthetic */ InterfaceC1393i h(long j5) {
        T(j5);
        return this;
    }

    public final int hashCode() {
        C c5 = this.f14153n;
        if (c5 == null) {
            return 0;
        }
        int i5 = 1;
        do {
            int i6 = c5.f14117c;
            for (int i7 = c5.f14116b; i7 < i6; i7++) {
                i5 = (i5 * 31) + c5.f14115a[i7];
            }
            c5 = c5.f14120f;
            C3.l.c(c5);
        } while (c5 != this.f14153n);
        return i5;
    }

    public final long i(byte b5, long j5, long j6) {
        C c5;
        long j7 = 0;
        if (0 > j5 || j5 > j6) {
            throw new IllegalArgumentException(("size=" + this.f14154o + " fromIndex=" + j5 + " toIndex=" + j6).toString());
        }
        long j8 = this.f14154o;
        if (j6 > j8) {
            j6 = j8;
        }
        if (j5 == j6 || (c5 = this.f14153n) == null) {
            return -1L;
        }
        if (j8 - j5 < j5) {
            while (j8 > j5) {
                c5 = c5.f14121g;
                C3.l.c(c5);
                j8 -= c5.f14117c - c5.f14116b;
            }
            while (j8 < j6) {
                int min = (int) Math.min(c5.f14117c, (c5.f14116b + j6) - j8);
                for (int i5 = (int) ((c5.f14116b + j5) - j8); i5 < min; i5++) {
                    if (c5.f14115a[i5] == b5) {
                        return (i5 - c5.f14116b) + j8;
                    }
                }
                j8 += c5.f14117c - c5.f14116b;
                c5 = c5.f14120f;
                C3.l.c(c5);
                j5 = j8;
            }
            return -1L;
        }
        while (true) {
            long j9 = (c5.f14117c - c5.f14116b) + j7;
            if (j9 > j5) {
                break;
            }
            c5 = c5.f14120f;
            C3.l.c(c5);
            j7 = j9;
        }
        while (j7 < j6) {
            int min2 = (int) Math.min(c5.f14117c, (c5.f14116b + j6) - j7);
            for (int i6 = (int) ((c5.f14116b + j5) - j7); i6 < min2; i6++) {
                if (c5.f14115a[i6] == b5) {
                    return (i6 - c5.f14116b) + j7;
                }
            }
            j7 += c5.f14117c - c5.f14116b;
            c5 = c5.f14120f;
            C3.l.c(c5);
            j5 = j7;
        }
        return -1L;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final long j(C1395k c1395k) {
        int i5;
        int i6;
        C3.l.f(c1395k, "targetBytes");
        C c5 = this.f14153n;
        if (c5 == null) {
            return -1L;
        }
        long j5 = this.f14154o;
        long j6 = 0;
        byte[] bArr = c1395k.f14156n;
        if (j5 < 0) {
            while (j5 > 0) {
                c5 = c5.f14121g;
                C3.l.c(c5);
                j5 -= c5.f14117c - c5.f14116b;
            }
            if (bArr.length == 2) {
                byte b5 = bArr[0];
                byte b6 = bArr[1];
                while (j5 < this.f14154o) {
                    i5 = (int) ((c5.f14116b + j6) - j5);
                    int i7 = c5.f14117c;
                    while (i5 < i7) {
                        byte b7 = c5.f14115a[i5];
                        if (b7 != b5 && b7 != b6) {
                            i5++;
                        }
                        i6 = c5.f14116b;
                    }
                    j6 = (c5.f14117c - c5.f14116b) + j5;
                    c5 = c5.f14120f;
                    C3.l.c(c5);
                    j5 = j6;
                }
                return -1L;
            }
            while (j5 < this.f14154o) {
                i5 = (int) ((c5.f14116b + j6) - j5);
                int i8 = c5.f14117c;
                while (i5 < i8) {
                    byte b8 = c5.f14115a[i5];
                    for (byte b9 : bArr) {
                        if (b8 == b9) {
                            i6 = c5.f14116b;
                        }
                    }
                    i5++;
                }
                j6 = (c5.f14117c - c5.f14116b) + j5;
                c5 = c5.f14120f;
                C3.l.c(c5);
                j5 = j6;
            }
            return -1L;
        }
        j5 = 0;
        while (true) {
            long j7 = (c5.f14117c - c5.f14116b) + j5;
            if (j7 > 0) {
                break;
            }
            c5 = c5.f14120f;
            C3.l.c(c5);
            j5 = j7;
        }
        if (bArr.length == 2) {
            byte b10 = bArr[0];
            byte b11 = bArr[1];
            while (j5 < this.f14154o) {
                i5 = (int) ((c5.f14116b + j6) - j5);
                int i9 = c5.f14117c;
                while (i5 < i9) {
                    byte b12 = c5.f14115a[i5];
                    if (b12 != b10 && b12 != b11) {
                        i5++;
                    }
                    i6 = c5.f14116b;
                }
                j6 = (c5.f14117c - c5.f14116b) + j5;
                c5 = c5.f14120f;
                C3.l.c(c5);
                j5 = j6;
            }
            return -1L;
        }
        while (j5 < this.f14154o) {
            i5 = (int) ((c5.f14116b + j6) - j5);
            int i10 = c5.f14117c;
            while (i5 < i10) {
                byte b13 = c5.f14115a[i5];
                for (byte b14 : bArr) {
                    if (b13 == b14) {
                        i6 = c5.f14116b;
                    }
                }
                i5++;
            }
            j6 = (c5.f14117c - c5.f14116b) + j5;
            c5 = c5.f14120f;
            C3.l.c(c5);
            j5 = j6;
        }
        return -1L;
        return (i5 - i6) + j5;
    }

    @Override // r4.InterfaceC1394j
    public final C1395k k(long j5) {
        if (j5 < 0 || j5 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount: ").toString());
        }
        if (this.f14154o < j5) {
            throw new EOFException();
        }
        if (j5 < 4096) {
            return new C1395k(x(j5));
        }
        C1395k B4 = B((int) j5);
        l(j5);
        return B4;
    }

    @Override // r4.InterfaceC1394j
    public final void l(long j5) {
        while (j5 > 0) {
            C c5 = this.f14153n;
            if (c5 == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j5, c5.f14117c - c5.f14116b);
            long j6 = min;
            this.f14154o -= j6;
            j5 -= j6;
            int i5 = c5.f14116b + min;
            c5.f14116b = i5;
            if (i5 == c5.f14117c) {
                this.f14153n = c5.a();
                D.a(c5);
            }
        }
    }

    @Override // r4.InterfaceC1393i
    public final /* bridge */ /* synthetic */ InterfaceC1393i m(int i5) {
        V(i5);
        return this;
    }

    @Override // r4.InterfaceC1394j
    public final boolean n(long j5) {
        return this.f14154o >= j5;
    }

    public final boolean o(C1395k c1395k) {
        C3.l.f(c1395k, "bytes");
        byte[] bArr = c1395k.f14156n;
        int length = bArr.length;
        if (length < 0 || this.f14154o < length || bArr.length < length) {
            return false;
        }
        for (int i5 = 0; i5 < length; i5++) {
            if (g(i5) != bArr[i5]) {
                return false;
            }
        }
        return true;
    }

    @Override // r4.InterfaceC1393i
    public final /* bridge */ /* synthetic */ InterfaceC1393i p(int i5) {
        U(i5);
        return this;
    }

    public final int q(byte[] bArr, int i5, int i6) {
        C3.l.f(bArr, "sink");
        e3.d.H(bArr.length, i5, i6);
        C c5 = this.f14153n;
        if (c5 == null) {
            return -1;
        }
        int min = Math.min(i6, c5.f14117c - c5.f14116b);
        int i7 = c5.f14116b;
        AbstractC1304l.G(i5, i7, i7 + min, c5.f14115a, bArr);
        int i8 = c5.f14116b + min;
        c5.f14116b = i8;
        this.f14154o -= min;
        if (i8 == c5.f14117c) {
            this.f14153n = c5.a();
            D.a(c5);
        }
        return min;
    }

    @Override // r4.InterfaceC1394j
    public final String r() {
        return E(Long.MAX_VALUE);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        C3.l.f(byteBuffer, "sink");
        C c5 = this.f14153n;
        if (c5 == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), c5.f14117c - c5.f14116b);
        byteBuffer.put(c5.f14115a, c5.f14116b, min);
        int i5 = c5.f14116b + min;
        c5.f14116b = i5;
        this.f14154o -= min;
        if (i5 == c5.f14117c) {
            this.f14153n = c5.a();
            D.a(c5);
        }
        return min;
    }

    @Override // r4.InterfaceC1394j
    public final byte readByte() {
        if (this.f14154o == 0) {
            throw new EOFException();
        }
        C c5 = this.f14153n;
        C3.l.c(c5);
        int i5 = c5.f14116b;
        int i6 = c5.f14117c;
        int i7 = i5 + 1;
        byte b5 = c5.f14115a[i5];
        this.f14154o--;
        if (i7 == i6) {
            this.f14153n = c5.a();
            D.a(c5);
        } else {
            c5.f14116b = i7;
        }
        return b5;
    }

    @Override // r4.InterfaceC1394j
    public final int readInt() {
        if (this.f14154o < 4) {
            throw new EOFException();
        }
        C c5 = this.f14153n;
        C3.l.c(c5);
        int i5 = c5.f14116b;
        int i6 = c5.f14117c;
        if (i6 - i5 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c5.f14115a;
        int i7 = i5 + 3;
        int i8 = ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5] & 255) << 24) | ((bArr[i5 + 2] & 255) << 8);
        int i9 = i5 + 4;
        int i10 = i8 | (bArr[i7] & 255);
        this.f14154o -= 4;
        if (i9 == i6) {
            this.f14153n = c5.a();
            D.a(c5);
        } else {
            c5.f14116b = i9;
        }
        return i10;
    }

    @Override // r4.InterfaceC1394j
    public final short readShort() {
        if (this.f14154o < 2) {
            throw new EOFException();
        }
        C c5 = this.f14153n;
        C3.l.c(c5);
        int i5 = c5.f14116b;
        int i6 = c5.f14117c;
        if (i6 - i5 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        int i7 = i5 + 1;
        byte[] bArr = c5.f14115a;
        int i8 = (bArr[i5] & 255) << 8;
        int i9 = i5 + 2;
        int i10 = (bArr[i7] & 255) | i8;
        this.f14154o -= 2;
        if (i9 == i6) {
            this.f14153n = c5.a();
            D.a(c5);
        } else {
            c5.f14116b = i9;
        }
        return (short) i10;
    }

    @Override // r4.InterfaceC1394j
    public final byte[] s() {
        return x(this.f14154o);
    }

    @Override // r4.InterfaceC1394j
    public final int t() {
        int readInt = readInt();
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    public final String toString() {
        long j5 = this.f14154o;
        if (j5 <= 2147483647L) {
            return B((int) j5).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f14154o).toString());
    }

    @Override // r4.InterfaceC1394j
    public final C1392h u() {
        return this;
    }

    @Override // r4.InterfaceC1394j
    public final boolean v() {
        return this.f14154o == 0;
    }

    @Override // r4.InterfaceC1393i
    public final /* bridge */ /* synthetic */ InterfaceC1393i w(int i5) {
        Q(i5);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        C3.l.f(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i5 = remaining;
        while (i5 > 0) {
            C C4 = C(1);
            int min = Math.min(i5, 8192 - C4.f14117c);
            byteBuffer.get(C4.f14115a, C4.f14117c, min);
            i5 -= min;
            C4.f14117c += min;
        }
        this.f14154o += remaining;
        return remaining;
    }

    public final byte[] x(long j5) {
        if (j5 < 0 || j5 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC0703a.f(j5, "byteCount: ").toString());
        }
        if (this.f14154o < j5) {
            throw new EOFException();
        }
        int i5 = (int) j5;
        byte[] bArr = new byte[i5];
        int i6 = 0;
        while (i6 < i5) {
            int q5 = q(bArr, i6, i5 - i6);
            if (q5 == -1) {
                throw new EOFException();
            }
            i6 += q5;
        }
        return bArr;
    }

    @Override // r4.InterfaceC1393i
    public final InterfaceC1393i y(byte[] bArr) {
        H(bArr, 0, bArr.length);
        return this;
    }

    public final short z() {
        short readShort = readShort();
        return (short) (((readShort & 255) << 8) | ((65280 & readShort) >>> 8));
    }
}
