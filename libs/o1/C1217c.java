package o1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: o1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1217c {

    /* renamed from: a, reason: collision with root package name */
    public final int f12995a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12996b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12997c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f12998d;

    public C1217c(byte[] bArr, int i5, int i6) {
        this(-1L, bArr, i5, i6);
    }

    public static C1217c a(long j5, ByteOrder byteOrder) {
        long[] jArr = {j5};
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1221g.f13007C[4]]);
        wrap.order(byteOrder);
        wrap.putInt((int) jArr[0]);
        return new C1217c(wrap.array(), 4, 1);
    }

    public static C1217c b(C1219e c1219e, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1221g.f13007C[5]]);
        wrap.order(byteOrder);
        C1219e c1219e2 = new C1219e[]{c1219e}[0];
        wrap.putInt((int) c1219e2.f13003a);
        wrap.putInt((int) c1219e2.f13004b);
        return new C1217c(wrap.array(), 5, 1);
    }

    public static C1217c c(int i5, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C1221g.f13007C[3]]);
        wrap.order(byteOrder);
        wrap.putShort((short) new int[]{i5}[0]);
        return new C1217c(wrap.array(), 3, 1);
    }

    public final double d(ByteOrder byteOrder) {
        Object g5 = g(byteOrder);
        if (g5 == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (g5 instanceof String) {
            return Double.parseDouble((String) g5);
        }
        if (g5 instanceof long[]) {
            if (((long[]) g5).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (g5 instanceof int[]) {
            if (((int[]) g5).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (g5 instanceof double[]) {
            double[] dArr = (double[]) g5;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(g5 instanceof C1219e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C1219e[] c1219eArr = (C1219e[]) g5;
        if (c1219eArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C1219e c1219e = c1219eArr[0];
        return c1219e.f13003a / c1219e.f13004b;
    }

    public final int e(ByteOrder byteOrder) {
        Object g5 = g(byteOrder);
        if (g5 == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (g5 instanceof String) {
            return Integer.parseInt((String) g5);
        }
        if (g5 instanceof long[]) {
            long[] jArr = (long[]) g5;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(g5 instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) g5;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String f(ByteOrder byteOrder) {
        Object g5 = g(byteOrder);
        if (g5 == null) {
            return null;
        }
        if (g5 instanceof String) {
            return (String) g5;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        if (g5 instanceof long[]) {
            long[] jArr = (long[]) g5;
            while (i5 < jArr.length) {
                sb.append(jArr[i5]);
                i5++;
                if (i5 != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (g5 instanceof int[]) {
            int[] iArr = (int[]) g5;
            while (i5 < iArr.length) {
                sb.append(iArr[i5]);
                i5++;
                if (i5 != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (g5 instanceof double[]) {
            double[] dArr = (double[]) g5;
            while (i5 < dArr.length) {
                sb.append(dArr[i5]);
                i5++;
                if (i5 != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(g5 instanceof C1219e[])) {
            return null;
        }
        C1219e[] c1219eArr = (C1219e[]) g5;
        while (i5 < c1219eArr.length) {
            sb.append(c1219eArr[i5].f13003a);
            sb.append('/');
            sb.append(c1219eArr[i5].f13004b);
            i5++;
            if (i5 != c1219eArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:89|(2:91|(2:92|(2:94|(2:97|98)(1:96))(2:99|100)))|101|(2:103|(6:112|113|114|115|116|117)(3:105|(2:107|108)(2:110|111)|109))|121|114|115|116|117) */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0128, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0129, code lost:
    
        android.util.Log.e("ExifInterface", "IOException occurred while closing InputStream", r0);
     */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0032: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:158:0x0032 */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v23, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v24, types: [long[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v25, types: [o1.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v26, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v27, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v28, types: [o1.e[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v29, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v30, types: [double[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable g(java.nio.ByteOrder r15) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C1217c.g(java.nio.ByteOrder):java.io.Serializable");
    }

    public final String toString() {
        return "(" + C1221g.f13006B[this.f12995a] + ", data length:" + this.f12998d.length + ")";
    }

    public C1217c(long j5, byte[] bArr, int i5, int i6) {
        this.f12995a = i5;
        this.f12996b = i6;
        this.f12997c = j5;
        this.f12998d = bArr;
    }
}
