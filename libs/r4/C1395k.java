package r4;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import p3.AbstractC1304l;

/* renamed from: r4.k */
/* loaded from: classes.dex */
public class C1395k implements Serializable, Comparable {

    /* renamed from: q */
    public static final C1395k f14155q = new C1395k(new byte[0]);

    /* renamed from: n */
    public final byte[] f14156n;

    /* renamed from: o */
    public transient int f14157o;

    /* renamed from: p */
    public transient String f14158p;

    public C1395k(byte[] bArr) {
        C3.l.f(bArr, "data");
        this.f14156n = bArr;
    }

    public static int g(C1395k c1395k, C1395k c1395k2) {
        c1395k.getClass();
        C3.l.f(c1395k2, "other");
        return c1395k.f(c1395k2.f14156n, 0);
    }

    public static int k(C1395k c1395k, C1395k c1395k2) {
        c1395k.getClass();
        C3.l.f(c1395k2, "other");
        return c1395k.j(c1395k2.f14156n, -1234567890);
    }

    public static /* synthetic */ C1395k o(C1395k c1395k, int i5, int i6, int i7) {
        if ((i7 & 1) != 0) {
            i5 = 0;
        }
        if ((i7 & 2) != 0) {
            i6 = -1234567890;
        }
        return c1395k.n(i5, i6);
    }

    public String a() {
        byte[] bArr = AbstractC1385a.f14136a;
        byte[] bArr2 = this.f14156n;
        C3.l.f(bArr2, "<this>");
        C3.l.f(bArr, "map");
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            byte b5 = bArr2[i5];
            int i7 = i5 + 2;
            byte b6 = bArr2[i5 + 1];
            i5 += 3;
            byte b7 = bArr2[i7];
            bArr3[i6] = bArr[(b5 & 255) >> 2];
            bArr3[i6 + 1] = bArr[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            int i8 = i6 + 3;
            bArr3[i6 + 2] = bArr[((b6 & 15) << 2) | ((b7 & 255) >> 6)];
            i6 += 4;
            bArr3[i8] = bArr[b7 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b8 = bArr2[i5];
            bArr3[i6] = bArr[(b8 & 255) >> 2];
            bArr3[i6 + 1] = bArr[(b8 & 3) << 4];
            bArr3[i6 + 2] = 61;
            bArr3[i6 + 3] = 61;
        } else if (length2 == 2) {
            int i9 = i5 + 1;
            byte b9 = bArr2[i5];
            byte b10 = bArr2[i9];
            bArr3[i6] = bArr[(b9 & 255) >> 2];
            bArr3[i6 + 1] = bArr[((b9 & 3) << 4) | ((b10 & 255) >> 4)];
            bArr3[i6 + 2] = bArr[(b10 & 15) << 2];
            bArr3[i6 + 3] = 61;
        }
        return new String(bArr3, K3.a.f4666a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r0 < r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (r7 < r8) goto L29;
     */
    @Override // java.lang.Comparable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(r4.C1395k r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            C3.l.f(r10, r0)
            int r0 = r9.d()
            int r1 = r10.d()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2e
            byte r7 = r9.i(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.i(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L2c
        L2a:
            r3 = r5
            goto L34
        L2c:
            r3 = r6
            goto L34
        L2e:
            if (r0 != r1) goto L31
            goto L34
        L31:
            if (r0 >= r1) goto L2c
            goto L2a
        L34:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.C1395k.compareTo(r4.k):int");
    }

    public C1395k c(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f14156n, 0, d());
        byte[] digest = messageDigest.digest();
        C3.l.c(digest);
        return new C1395k(digest);
    }

    public int d() {
        return this.f14156n.length;
    }

    public String e() {
        byte[] bArr = this.f14156n;
        char[] cArr = new char[bArr.length * 2];
        int i5 = 0;
        for (byte b5 : bArr) {
            int i6 = i5 + 1;
            char[] cArr2 = s4.b.f14701a;
            cArr[i5] = cArr2[(b5 >> 4) & 15];
            i5 += 2;
            cArr[i6] = cArr2[b5 & 15];
        }
        return new String(cArr);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1395k) {
            C1395k c1395k = (C1395k) obj;
            int d5 = c1395k.d();
            byte[] bArr = this.f14156n;
            if (d5 == bArr.length && c1395k.l(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    public int f(byte[] bArr, int i5) {
        C3.l.f(bArr, "other");
        byte[] bArr2 = this.f14156n;
        int length = bArr2.length - bArr.length;
        int max = Math.max(i5, 0);
        if (max <= length) {
            while (!e3.d.C(max, 0, bArr.length, bArr2, bArr)) {
                if (max != length) {
                    max++;
                }
            }
            return max;
        }
        return -1;
    }

    public byte[] h() {
        return this.f14156n;
    }

    public int hashCode() {
        int i5 = this.f14157o;
        if (i5 != 0) {
            return i5;
        }
        int hashCode = Arrays.hashCode(this.f14156n);
        this.f14157o = hashCode;
        return hashCode;
    }

    public byte i(int i5) {
        return this.f14156n[i5];
    }

    public int j(byte[] bArr, int i5) {
        C3.l.f(bArr, "other");
        if (i5 == -1234567890) {
            i5 = d();
        }
        byte[] bArr2 = this.f14156n;
        for (int min = Math.min(i5, bArr2.length - bArr.length); -1 < min; min--) {
            if (e3.d.C(min, 0, bArr.length, bArr2, bArr)) {
                return min;
            }
        }
        return -1;
    }

    public boolean l(int i5, int i6, int i7, byte[] bArr) {
        C3.l.f(bArr, "other");
        if (i5 >= 0) {
            byte[] bArr2 = this.f14156n;
            if (i5 <= bArr2.length - i7 && i6 >= 0 && i6 <= bArr.length - i7 && e3.d.C(i5, i6, i7, bArr2, bArr)) {
                return true;
            }
        }
        return false;
    }

    public boolean m(int i5, C1395k c1395k, int i6) {
        C3.l.f(c1395k, "other");
        return c1395k.l(0, i5, i6, this.f14156n);
    }

    public C1395k n(int i5, int i6) {
        if (i6 == -1234567890) {
            i6 = d();
        }
        if (i5 < 0) {
            throw new IllegalArgumentException("beginIndex < 0".toString());
        }
        byte[] bArr = this.f14156n;
        if (i6 > bArr.length) {
            throw new IllegalArgumentException(B1.s.j(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (i6 - i5 >= 0) {
            return (i5 == 0 && i6 == bArr.length) ? this : new C1395k(AbstractC1304l.M(bArr, i5, i6));
        }
        throw new IllegalArgumentException("endIndex < beginIndex".toString());
    }

    public C1395k p() {
        int i5 = 0;
        while (true) {
            byte[] bArr = this.f14156n;
            if (i5 >= bArr.length) {
                return this;
            }
            byte b5 = bArr[i5];
            if (b5 >= 65 && b5 <= 90) {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                C3.l.e(copyOf, "copyOf(...)");
                copyOf[i5] = (byte) (b5 + 32);
                for (int i6 = i5 + 1; i6 < copyOf.length; i6++) {
                    byte b6 = copyOf[i6];
                    if (b6 >= 65 && b6 <= 90) {
                        copyOf[i6] = (byte) (b6 + 32);
                    }
                }
                return new C1395k(copyOf);
            }
            i5++;
        }
    }

    public final String q() {
        String str = this.f14158p;
        if (str != null) {
            return str;
        }
        byte[] h5 = h();
        C3.l.f(h5, "<this>");
        String str2 = new String(h5, K3.a.f4666a);
        this.f14158p = str2;
        return str2;
    }

    public void r(C1392h c1392h, int i5) {
        C3.l.f(c1392h, "buffer");
        c1392h.H(this.f14156n, 0, i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00e8, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0120, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0124, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00c8, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0163, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x016a, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x015c, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x019b, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x019e, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01a1, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0130, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01a4, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008b, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00b6, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x007a, code lost:
    
        if (r6 == 64) goto L428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f0, code lost:
    
        if (r6 == 64) goto L428;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r4.C1395k.toString():java.lang.String");
    }
}
