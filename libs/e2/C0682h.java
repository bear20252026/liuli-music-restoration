package e2;

import G.C0188q;
import Q1.K;
import b3.AbstractC0545d;
import c3.AbstractC0582K;
import c3.C0579H;
import c3.f0;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import u1.L;
import u1.M;
import x1.r;
import x1.y;

/* renamed from: e2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0682h extends E3.a {

    /* renamed from: k, reason: collision with root package name */
    public static final C0188q f9271k = new C0188q(19);

    /* renamed from: j, reason: collision with root package name */
    public final C0188q f9272j;

    public C0682h(C0188q c0188q) {
        this.f9272j = c0188q;
    }

    public static o A0(int i5, r rVar) {
        if (i5 < 1) {
            return null;
        }
        int u4 = rVar.u();
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        rVar.e(bArr, 0, i6);
        int G02 = G0(bArr, 0, u4);
        return new o("TXXX", new String(bArr, 0, G02, E0(u4)), z0(bArr, u4, D0(u4) + G02));
    }

    public static p B0(int i5, String str, r rVar) {
        byte[] bArr = new byte[i5];
        rVar.e(bArr, 0, i5);
        return new p(str, null, new String(bArr, 0, H0(bArr, 0), AbstractC0545d.f8669b));
    }

    public static p C0(int i5, r rVar) {
        if (i5 < 1) {
            return null;
        }
        int u4 = rVar.u();
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        rVar.e(bArr, 0, i6);
        int G02 = G0(bArr, 0, u4);
        String str = new String(bArr, 0, G02, E0(u4));
        int D02 = D0(u4) + G02;
        return new p("WXXX", str, x0(bArr, D02, H0(bArr, D02), AbstractC0545d.f8669b));
    }

    public static int D0(int i5) {
        return (i5 == 0 || i5 == 3) ? 1 : 2;
    }

    public static Charset E0(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? AbstractC0545d.f8669b : AbstractC0545d.f8670c : AbstractC0545d.f8671d : AbstractC0545d.f8673f;
    }

    public static String F0(int i5, int i6, int i7, int i8, int i9) {
        return i5 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
    }

    public static int G0(byte[] bArr, int i5, int i6) {
        int H02 = H0(bArr, i5);
        if (i6 == 0 || i6 == 3) {
            return H02;
        }
        while (H02 < bArr.length - 1) {
            if ((H02 - i5) % 2 == 0 && bArr[H02 + 1] == 0) {
                return H02;
            }
            H02 = H0(bArr, H02 + 1);
        }
        return bArr.length;
    }

    public static int H0(byte[] bArr, int i5) {
        while (i5 < bArr.length) {
            if (bArr[i5] == 0) {
                return i5;
            }
            i5++;
        }
        return bArr.length;
    }

    public static int I0(int i5, r rVar) {
        byte[] bArr = rVar.f16706a;
        int i6 = rVar.f16707b;
        int i7 = i6;
        while (true) {
            int i8 = i7 + 1;
            if (i8 >= i6 + i5) {
                return i5;
            }
            if ((bArr[i7] & 255) == 255 && bArr[i8] == 0) {
                System.arraycopy(bArr, i7 + 2, bArr, i8, (i5 - (i7 - i6)) - 2);
                i5--;
            }
            i7 = i8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if ((r10 & 1) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0087, code lost:
    
        if ((r10 & 128) != 0) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean J0(x1.r r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r1.f16707b
        L6:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L20
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lac
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L23
            int r7 = r18.g()     // Catch: java.lang.Throwable -> L20
            long r8 = r18.w()     // Catch: java.lang.Throwable -> L20
            int r10 = r18.A()     // Catch: java.lang.Throwable -> L20
            goto L2d
        L20:
            r0 = move-exception
            goto Lb0
        L23:
            int r7 = r18.x()     // Catch: java.lang.Throwable -> L20
            int r8 = r18.x()     // Catch: java.lang.Throwable -> L20
            long r8 = (long) r8
            r10 = r6
        L2d:
            r11 = 0
            if (r7 != 0) goto L3b
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3b
            if (r10 != 0) goto L3b
            r1.G(r2)
            return r4
        L3b:
            r7 = 4
            if (r0 != r7) goto L6c
            if (r21 != 0) goto L6c
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4c
            r1.G(r2)
            return r6
        L4c:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6c:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L74
            r3 = r4
            goto L75
        L74:
            r3 = r6
        L75:
            r7 = r10 & 1
            if (r7 == 0) goto L7a
            goto L8c
        L7a:
            r4 = r6
            goto L8c
        L7c:
            if (r0 != r3) goto L8a
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = r4
            goto L85
        L84:
            r3 = r6
        L85:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L7a
            goto L8c
        L8a:
            r3 = r6
            r4 = r3
        L8c:
            if (r4 == 0) goto L90
            int r3 = r3 + 4
        L90:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L99
            r1.G(r2)
            return r6
        L99:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> L20
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La6
            r1.G(r2)
            return r6
        La6:
            int r3 = (int) r8
            r1.H(r3)     // Catch: java.lang.Throwable -> L20
            goto L6
        Lac:
            r1.G(r2)
            return r4
        Lb0:
            r1.G(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.C0682h.J0(x1.r, int, int, boolean):boolean");
    }

    public static C0675a p0(r rVar, int i5, int i6) {
        int H02;
        String concat;
        int u4 = rVar.u();
        Charset E02 = E0(u4);
        int i7 = i5 - 1;
        byte[] bArr = new byte[i7];
        rVar.e(bArr, 0, i7);
        if (i6 == 2) {
            concat = "image/" + android.support.v4.media.session.b.D(new String(bArr, 0, 3, AbstractC0545d.f8669b));
            if ("image/jpg".equals(concat)) {
                concat = "image/jpeg";
            }
            H02 = 2;
        } else {
            H02 = H0(bArr, 0);
            String D4 = android.support.v4.media.session.b.D(new String(bArr, 0, H02, AbstractC0545d.f8669b));
            concat = D4.indexOf(47) == -1 ? "image/".concat(D4) : D4;
        }
        int i8 = bArr[H02 + 1] & 255;
        int i9 = H02 + 2;
        int G02 = G0(bArr, i9, u4);
        String str = new String(bArr, i9, G02 - i9, E02);
        int D02 = D0(u4) + G02;
        return new C0675a(concat, str, i8, i7 <= D02 ? y.f16725f : Arrays.copyOfRange(bArr, D02, i7));
    }

    public static C0677c q0(r rVar, int i5, int i6, boolean z4, int i7, C0188q c0188q) {
        int i8 = rVar.f16707b;
        int H02 = H0(rVar.f16706a, i8);
        String str = new String(rVar.f16706a, i8, H02 - i8, AbstractC0545d.f8669b);
        rVar.G(H02 + 1);
        int g5 = rVar.g();
        int g6 = rVar.g();
        long w4 = rVar.w();
        long j5 = w4 == 4294967295L ? -1L : w4;
        long w5 = rVar.w();
        long j6 = w5 == 4294967295L ? -1L : w5;
        ArrayList arrayList = new ArrayList();
        int i9 = i8 + i5;
        while (rVar.f16707b < i9) {
            AbstractC0683i t02 = t0(i6, rVar, z4, i7, c0188q);
            if (t02 != null) {
                arrayList.add(t02);
            }
        }
        return new C0677c(str, g5, g6, j5, j6, (AbstractC0683i[]) arrayList.toArray(new AbstractC0683i[0]));
    }

    public static C0678d r0(r rVar, int i5, int i6, boolean z4, int i7, C0188q c0188q) {
        int i8 = rVar.f16707b;
        int H02 = H0(rVar.f16706a, i8);
        String str = new String(rVar.f16706a, i8, H02 - i8, AbstractC0545d.f8669b);
        rVar.G(H02 + 1);
        int u4 = rVar.u();
        boolean z5 = (u4 & 2) != 0;
        boolean z6 = (u4 & 1) != 0;
        int u5 = rVar.u();
        String[] strArr = new String[u5];
        for (int i9 = 0; i9 < u5; i9++) {
            int i10 = rVar.f16707b;
            int H03 = H0(rVar.f16706a, i10);
            strArr[i9] = new String(rVar.f16706a, i10, H03 - i10, AbstractC0545d.f8669b);
            rVar.G(H03 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i11 = i8 + i5;
        while (rVar.f16707b < i11) {
            AbstractC0683i t02 = t0(i6, rVar, z4, i7, c0188q);
            if (t02 != null) {
                arrayList.add(t02);
            }
        }
        return new C0678d(str, z5, z6, strArr, (AbstractC0683i[]) arrayList.toArray(new AbstractC0683i[0]));
    }

    public static C0679e s0(int i5, r rVar) {
        if (i5 < 4) {
            return null;
        }
        int u4 = rVar.u();
        Charset E02 = E0(u4);
        byte[] bArr = new byte[3];
        rVar.e(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i6 = i5 - 4;
        byte[] bArr2 = new byte[i6];
        rVar.e(bArr2, 0, i6);
        int G02 = G0(bArr2, 0, u4);
        String str2 = new String(bArr2, 0, G02, E02);
        int D02 = D0(u4) + G02;
        return new C0679e(str, str2, x0(bArr2, D02, G0(bArr2, D02, u4), E02));
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x0189, code lost:
    
        if (r13 == 67) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static e2.AbstractC0683i t0(int r19, x1.r r20, boolean r21, int r22, G.C0188q r23) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.C0682h.t0(int, x1.r, boolean, int, G.q):e2.i");
    }

    public static C0680f u0(int i5, r rVar) {
        int u4 = rVar.u();
        Charset E02 = E0(u4);
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        rVar.e(bArr, 0, i6);
        int H02 = H0(bArr, 0);
        String i7 = M.i(new String(bArr, 0, H02, AbstractC0545d.f8669b));
        int i8 = H02 + 1;
        int G02 = G0(bArr, i8, u4);
        String x02 = x0(bArr, i8, G02, E02);
        int D02 = D0(u4) + G02;
        int G03 = G0(bArr, D02, u4);
        String x03 = x0(bArr, D02, G03, E02);
        int D03 = D0(u4) + G03;
        return new C0680f(i7, x02, x03, i6 <= D03 ? y.f16725f : Arrays.copyOfRange(bArr, D03, i6));
    }

    public static C0687m v0(int i5, r rVar) {
        int A4 = rVar.A();
        int x4 = rVar.x();
        int x5 = rVar.x();
        int u4 = rVar.u();
        int u5 = rVar.u();
        K k5 = new K();
        k5.o(rVar);
        int i6 = ((i5 - 10) * 8) / (u4 + u5);
        int[] iArr = new int[i6];
        int[] iArr2 = new int[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = k5.i(u4);
            int i9 = k5.i(u5);
            iArr[i7] = i8;
            iArr2[i7] = i9;
        }
        return new C0687m(A4, x4, x5, iArr, iArr2);
    }

    public static n w0(int i5, r rVar) {
        byte[] bArr = new byte[i5];
        rVar.e(bArr, 0, i5);
        int H02 = H0(bArr, 0);
        String str = new String(bArr, 0, H02, AbstractC0545d.f8669b);
        int i6 = H02 + 1;
        return new n(str, i5 <= i6 ? y.f16725f : Arrays.copyOfRange(bArr, i6, i5));
    }

    public static String x0(byte[] bArr, int i5, int i6, Charset charset) {
        return (i6 <= i5 || i6 > bArr.length) ? "" : new String(bArr, i5, i6 - i5, charset);
    }

    public static o y0(int i5, String str, r rVar) {
        if (i5 < 1) {
            return null;
        }
        int u4 = rVar.u();
        int i6 = i5 - 1;
        byte[] bArr = new byte[i6];
        rVar.e(bArr, 0, i6);
        return new o(str, null, z0(bArr, u4, 0));
    }

    public static f0 z0(byte[] bArr, int i5, int i6) {
        if (i6 >= bArr.length) {
            return AbstractC0582K.p("");
        }
        C0579H j5 = AbstractC0582K.j();
        int G02 = G0(bArr, i6, i5);
        while (i6 < G02) {
            j5.a(new String(bArr, i6, G02 - i6, E0(i5)));
            i6 = D0(i5) + G02;
            G02 = G0(bArr, i6, i5);
        }
        f0 h5 = j5.h();
        return h5.isEmpty() ? AbstractC0582K.p("") : h5;
    }

    @Override // E3.a
    public final L L(Z1.a aVar, ByteBuffer byteBuffer) {
        return o0(byteBuffer.array(), byteBuffer.limit());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final u1.L o0(byte[] r13, int r14) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e2.C0682h.o0(byte[], int):u1.L");
    }
}
