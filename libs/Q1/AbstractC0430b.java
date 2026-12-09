package Q1;

import A2.C0032v;
import android.util.Base64;
import b3.AbstractC0545d;
import c2.C0570a;
import c2.C0571b;
import f1.AbstractC0703a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import u1.L;
import u1.N;
import v.AbstractC1557c;

/* renamed from: Q1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0430b {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f6550a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f6551b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f6552c = {1, 2, 3, 6};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f6553d = {48000, 44100, 32000};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f6554e = {24000, 22050, 16000};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f6555f = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f6556g = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f6557h = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f6558i = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f6559j = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f6560k = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f6561l = {64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f6562m = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f6563n = {5, 8, 10, 12};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f6564o = {6, 9, 12, 15};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f6565p = {2, 4, 6, 8};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f6566q = {9, 11, 13, 16};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f6567r = {5, 8, 10, 12};

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f6568s = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f6569t = {44100, 48000, 32000};

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f6570u = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f6571v = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f6572w = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f6573x = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f6574y = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    public static ArrayList a(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0088, code lost:
    
        if (r13 == r21.f6646f) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0097, code lost:
    
        if ((r20.u() * 1000) == r1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a5, code lost:
    
        if (r6 == r1) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(x1.r r20, Q1.u r21, int r22, Q1.s r23) {
        /*
            Method dump skipped, instructions count: 197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.AbstractC0430b.b(x1.r, Q1.u, int, Q1.s):boolean");
    }

    public static void c(String str, boolean z4) {
        if (!z4) {
            throw N.a(null, str);
        }
    }

    public static void d(long j5, x1.r rVar, I[] iArr) {
        int i5;
        while (true) {
            if (rVar.a() <= 1) {
                return;
            }
            int i6 = 0;
            while (true) {
                if (rVar.a() == 0) {
                    i5 = -1;
                    break;
                }
                int u4 = rVar.u();
                i6 += u4;
                if (u4 != 255) {
                    i5 = i6;
                    break;
                }
            }
            int i7 = 0;
            while (true) {
                if (rVar.a() == 0) {
                    i7 = -1;
                    break;
                }
                int u5 = rVar.u();
                i7 += u5;
                if (u5 != 255) {
                    break;
                }
            }
            int i8 = rVar.f16707b + i7;
            if (i7 == -1 || i7 > rVar.a()) {
                x1.c.x("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i8 = rVar.f16708c;
            } else if (i5 == 4 && i7 >= 8) {
                int u6 = rVar.u();
                int A4 = rVar.A();
                int g5 = A4 == 49 ? rVar.g() : 0;
                int u7 = rVar.u();
                if (A4 == 47) {
                    rVar.H(1);
                }
                boolean z4 = u6 == 181 && (A4 == 49 || A4 == 47) && u7 == 3;
                if (A4 == 49) {
                    z4 &= g5 == 1195456820;
                }
                if (z4) {
                    e(j5, rVar, iArr);
                }
            }
            rVar.G(i8);
        }
    }

    public static void e(long j5, x1.r rVar, I[] iArr) {
        int u4 = rVar.u();
        if ((u4 & 64) != 0) {
            rVar.H(1);
            int i5 = (u4 & 31) * 3;
            int i6 = rVar.f16707b;
            for (I i7 : iArr) {
                rVar.G(i6);
                i7.c(rVar, i5, 0);
                x1.c.i(j5 != -9223372036854775807L);
                i7.b(j5, 1, i5, 0, null);
            }
        }
    }

    public static int f(int i5, int i6) {
        int i7 = i6 / 2;
        if (i5 < 0 || i5 >= 3 || i6 < 0 || i7 >= 19) {
            return -1;
        }
        int i8 = f6553d[i5];
        if (i8 == 44100) {
            return ((i6 % 2) + f6557h[i7]) * 2;
        }
        int i9 = f6556g[i7];
        return i8 == 32000 ? i9 * 6 : i9 * 4;
    }

    public static void g(int i5, x1.r rVar) {
        rVar.D(7);
        byte[] bArr = rVar.f16706a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i5 >> 16) & 255);
        bArr[5] = (byte) ((i5 >> 8) & 255);
        bArr[6] = (byte) (i5 & 255);
    }

    public static int h(int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (!((i5 & (-2097152)) == -2097152) || (i6 = (i5 >>> 19) & 3) == 1 || (i7 = (i5 >>> 17) & 3) == 0 || (i8 = (i5 >>> 12) & 15) == 0 || i8 == 15 || (i9 = (i5 >>> 10) & 3) == 3) {
            return -1;
        }
        int i10 = f6569t[i9];
        if (i6 == 2) {
            i10 /= 2;
        } else if (i6 == 0) {
            i10 /= 4;
        }
        int i11 = (i5 >>> 9) & 1;
        if (i7 == 3) {
            return ((((i6 == 3 ? f6570u[i8 - 1] : f6571v[i8 - 1]) * 12) / i10) + i11) * 4;
        }
        int i12 = i6 == 3 ? i7 == 2 ? f6572w[i8 - 1] : f6573x[i8 - 1] : f6574y[i8 - 1];
        if (i6 == 3) {
            return ((i12 * 144) / i10) + i11;
        }
        return (((i7 == 1 ? 72 : 144) * i12) / i10) + i11;
    }

    public static K i(byte[] bArr) {
        byte b5 = bArr[0];
        if (b5 == Byte.MAX_VALUE || b5 == 100 || b5 == 64 || b5 == 113) {
            return new K(bArr, bArr.length);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        byte b6 = copyOf[0];
        if (b6 == -2 || b6 == -1 || b6 == 37 || b6 == -14 || b6 == -24) {
            for (int i5 = 0; i5 < copyOf.length - 1; i5 += 2) {
                byte b7 = copyOf[i5];
                int i6 = i5 + 1;
                copyOf[i5] = copyOf[i6];
                copyOf[i6] = b7;
            }
        }
        K k5 = new K(copyOf, copyOf.length);
        if (copyOf[0] == 31) {
            K k6 = new K(copyOf, copyOf.length);
            while (k6.b() >= 16) {
                k6.t(2);
                int i7 = k6.i(14) & 16383;
                int min = Math.min(8 - k5.f6544c, 14);
                int i8 = k5.f6544c;
                int i9 = (8 - i8) - min;
                byte[] bArr2 = k5.f6545d;
                int i10 = k5.f6543b;
                byte b8 = (byte) (((65280 >> i8) | ((1 << i9) - 1)) & bArr2[i10]);
                bArr2[i10] = b8;
                int i11 = 14 - min;
                bArr2[i10] = (byte) (b8 | ((i7 >>> i11) << i9));
                int i12 = i10 + 1;
                while (i11 > 8) {
                    k5.f6545d[i12] = (byte) (i7 >>> (i11 - 8));
                    i11 -= 8;
                    i12++;
                }
                int i13 = 8 - i11;
                byte[] bArr3 = k5.f6545d;
                byte b9 = (byte) (bArr3[i12] & ((1 << i13) - 1));
                bArr3[i12] = b9;
                bArr3[i12] = (byte) (((i7 & ((1 << i11) - 1)) << i13) | b9);
                k5.t(14);
                k5.a();
            }
        }
        k5.p(copyOf, copyOf.length);
        return k5;
    }

    public static long j(byte b5, byte b6) {
        int i5;
        int i6 = b5 & 255;
        int i7 = b5 & 3;
        if (i7 != 0) {
            i5 = 2;
            if (i7 != 1 && i7 != 2) {
                i5 = b6 & 63;
            }
        } else {
            i5 = 1;
        }
        int i8 = i6 >> 3;
        return i5 * (i8 >= 16 ? 2500 << r6 : i8 >= 12 ? 10000 << (i8 & 1) : (i8 & 3) == 3 ? 60000 : 10000 << r6);
    }

    public static int k(K k5) {
        int i5 = k5.i(4);
        if (i5 == 15) {
            if (k5.b() >= 24) {
                return k5.i(24);
            }
            throw N.a(null, "AAC header insufficient data");
        }
        if (i5 < 13) {
            return f6550a[i5];
        }
        throw N.a(null, "AAC header wrong Sampling Frequency Index");
    }

    public static int l(int i5) {
        int i6 = 0;
        while (i5 > 0) {
            i6++;
            i5 >>>= 1;
        }
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        if (r9.h() != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r2 = r9.i(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r9.h() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r9.i(3) <= 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        r9.t(2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r9.h() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r5 = 48000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        r9 = r9.i(4);
        r8 = Q1.AbstractC0430b.f6558i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (r5 != 44100) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r9 != 13) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        r9 = r8[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0098, code lost:
    
        return new O1.j(r5, r0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        if (r5 != 48000) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        if (r9 >= 14) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        r6 = r8[r9];
        r2 = r2 % 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
    
        if (r2 == 1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        if (r2 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r2 == 3) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        if (r2 == 4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        if (r9 == 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        if (r9 == 8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0083, code lost:
    
        r9 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0090, code lost:
    
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0086, code lost:
    
        if (r9 == 8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (r9 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008b, code lost:
    
        if (r9 == 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008d, code lost:
    
        if (r9 != 8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0055, code lost:
    
        r5 = 44100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r9.i(2) == 3) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r9.i(2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static O1.j m(Q1.K r9) {
        /*
            r0 = 16
            int r1 = r9.i(r0)
            int r0 = r9.i(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r9.i(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r1 = 2
            int r2 = r9.i(r1)
            r4 = 3
            if (r2 != r4) goto L32
        L29:
            r9.i(r1)
            boolean r2 = r9.h()
            if (r2 != 0) goto L29
        L32:
            r2 = 10
            int r2 = r9.i(r2)
            boolean r5 = r9.h()
            if (r5 == 0) goto L47
            int r5 = r9.i(r4)
            if (r5 <= 0) goto L47
            r9.t(r1)
        L47:
            boolean r5 = r9.h()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r5 == 0) goto L55
            r5 = r7
            goto L56
        L55:
            r5 = r6
        L56:
            int r9 = r9.i(r3)
            int[] r8 = Q1.AbstractC0430b.f6558i
            if (r5 != r6) goto L65
            r6 = 13
            if (r9 != r6) goto L65
            r9 = r8[r9]
            goto L93
        L65:
            if (r5 != r7) goto L92
            r6 = 14
            if (r9 >= r6) goto L92
            r6 = r8[r9]
            int r2 = r2 % 5
            r7 = 1
            r8 = 8
            if (r2 == r7) goto L8b
            r7 = 11
            if (r2 == r1) goto L86
            if (r2 == r4) goto L8b
            if (r2 == r3) goto L7d
            goto L90
        L7d:
            if (r9 == r4) goto L83
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
        L83:
            int r9 = r6 + 1
            goto L93
        L86:
            if (r9 == r8) goto L83
            if (r9 != r7) goto L90
            goto L83
        L8b:
            if (r9 == r4) goto L83
            if (r9 != r8) goto L90
            goto L83
        L90:
            r9 = r6
            goto L93
        L92:
            r9 = 0
        L93:
            O1.j r1 = new O1.j
            r1.<init>(r5, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Q1.AbstractC0430b.m(Q1.K):O1.j");
    }

    public static C0429a n(K k5, boolean z4) {
        int i5 = k5.i(5);
        if (i5 == 31) {
            i5 = k5.i(6) + 32;
        }
        int k6 = k(k5);
        int i6 = k5.i(4);
        String g5 = AbstractC0703a.g("mp4a.40.", i5);
        if (i5 == 5 || i5 == 29) {
            k6 = k(k5);
            int i7 = k5.i(5);
            if (i7 == 31) {
                i7 = k5.i(6) + 32;
            }
            i5 = i7;
            if (i5 == 22) {
                i6 = k5.i(4);
            }
        }
        if (z4) {
            if (i5 != 1 && i5 != 2 && i5 != 3 && i5 != 4 && i5 != 6 && i5 != 7 && i5 != 17) {
                switch (i5) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw N.b("Unsupported audio object type: " + i5);
                }
            }
            if (k5.h()) {
                x1.c.x("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (k5.h()) {
                k5.t(14);
            }
            boolean h5 = k5.h();
            if (i6 == 0) {
                throw new UnsupportedOperationException();
            }
            if (i5 == 6 || i5 == 20) {
                k5.t(3);
            }
            if (h5) {
                if (i5 == 22) {
                    k5.t(16);
                }
                if (i5 == 17 || i5 == 19 || i5 == 20 || i5 == 23) {
                    k5.t(3);
                }
                k5.t(1);
            }
            switch (i5) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int i8 = k5.i(2);
                    if (i8 == 2 || i8 == 3) {
                        throw N.b("Unsupported epConfig: " + i8);
                    }
            }
        }
        int i9 = f6551b[i6];
        if (i9 != -1) {
            return new C0429a(k6, i9, g5);
        }
        throw N.a(null, null);
    }

    public static int o(K k5, int[] iArr) {
        int i5 = 0;
        for (int i6 = 0; i6 < 3 && k5.h(); i6++) {
            i5++;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            i7 += 1 << iArr[i8];
        }
        return k5.i(iArr[i5]) + i7;
    }

    public static L p(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            String str = (String) list.get(i5);
            int i6 = x1.y.f16720a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                x1.c.x("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C0570a.a(new x1.r(Base64.decode(split[1], 0))));
                } catch (RuntimeException e5) {
                    x1.c.y("VorbisUtil", "Failed to parse vorbis picture", e5);
                }
            } else {
                arrayList.add(new C0571b(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new L(arrayList);
    }

    public static int q(int i5, x1.r rVar) {
        switch (i5) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case AbstractC1557c.f15657f /* 5 */:
                return 576 << (i5 - 2);
            case AbstractC1557c.f15655d /* 6 */:
                return rVar.u() + 1;
            case 7:
                return rVar.A() + 1;
            case 8:
            case AbstractC1557c.f15654c /* 9 */:
            case AbstractC1557c.f15656e /* 10 */:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i5 - 8);
            default:
                return -1;
        }
    }

    public static E.v r(x1.r rVar) {
        rVar.H(1);
        int x4 = rVar.x();
        long j5 = rVar.f16707b + x4;
        int i5 = x4 / 18;
        long[] jArr = new long[i5];
        long[] jArr2 = new long[i5];
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                break;
            }
            long o5 = rVar.o();
            if (o5 == -1) {
                jArr = Arrays.copyOf(jArr, i6);
                jArr2 = Arrays.copyOf(jArr2, i6);
                break;
            }
            jArr[i6] = o5;
            jArr2[i6] = rVar.o();
            rVar.H(2);
            i6++;
        }
        rVar.H((int) (j5 - rVar.f16707b));
        return new E.v(jArr, 20, jArr2);
    }

    public static C0032v s(x1.r rVar, boolean z4, boolean z5) {
        if (z4) {
            t(3, rVar, false);
        }
        rVar.s((int) rVar.l(), AbstractC0545d.f8670c);
        long l5 = rVar.l();
        String[] strArr = new String[(int) l5];
        for (int i5 = 0; i5 < l5; i5++) {
            strArr[i5] = rVar.s((int) rVar.l(), AbstractC0545d.f8670c);
        }
        if (z5 && (rVar.u() & 1) == 0) {
            throw N.a(null, "framing bit expected to be set");
        }
        return new C0032v(strArr);
    }

    public static boolean t(int i5, x1.r rVar, boolean z4) {
        if (rVar.a() < 7) {
            if (z4) {
                return false;
            }
            throw N.a(null, "too short header: " + rVar.a());
        }
        if (rVar.u() != i5) {
            if (z4) {
                return false;
            }
            throw N.a(null, "expected header type " + Integer.toHexString(i5));
        }
        if (rVar.u() == 118 && rVar.u() == 111 && rVar.u() == 114 && rVar.u() == 98 && rVar.u() == 105 && rVar.u() == 115) {
            return true;
        }
        if (z4) {
            return false;
        }
        throw N.a(null, "expected characters 'vorbis'");
    }
}
