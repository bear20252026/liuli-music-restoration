package p3;

import e4.AbstractC0691c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: p3.l */
/* loaded from: classes.dex */
public abstract class AbstractC1304l extends AbstractC0691c {
    public static List C(Object[] objArr) {
        C3.l.f(objArr, "<this>");
        List asList = Arrays.asList(objArr);
        C3.l.e(asList, "asList(...)");
        return asList;
    }

    public static boolean D(long[] jArr, long j5) {
        int length = jArr.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                i5 = -1;
                break;
            }
            if (j5 == jArr[i5]) {
                break;
            }
            i5++;
        }
        return i5 >= 0;
    }

    public static boolean E(Object[] objArr, Object obj) {
        C3.l.f(objArr, "<this>");
        return S(objArr, obj) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [long[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v6, types: [short[]] */
    public static boolean F(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            Object obj = objArr[i5];
            Object obj2 = objArr2[i5];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!F((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof o3.r) && (obj2 instanceof o3.r)) {
                    o3.r rVar = (o3.r) obj2;
                    byte[] bArr = ((o3.r) obj).f13158n;
                    if (bArr == null) {
                        bArr = null;
                    }
                    byte[] bArr2 = rVar.f13158n;
                    if (!Arrays.equals(bArr, bArr2 != null ? bArr2 : null)) {
                        return false;
                    }
                } else if ((obj instanceof o3.y) && (obj2 instanceof o3.y)) {
                    o3.y yVar = (o3.y) obj2;
                    short[] sArr = ((o3.y) obj).f13165n;
                    if (sArr == null) {
                        sArr = null;
                    }
                    ?? r5 = yVar.f13165n;
                    if (!Arrays.equals(sArr, (short[]) (r5 != 0 ? r5 : null))) {
                        return false;
                    }
                } else if ((obj instanceof o3.t) && (obj2 instanceof o3.t)) {
                    o3.t tVar = (o3.t) obj2;
                    int[] iArr = ((o3.t) obj).f13160n;
                    if (iArr == null) {
                        iArr = null;
                    }
                    ?? r52 = tVar.f13160n;
                    if (!Arrays.equals(iArr, (int[]) (r52 != 0 ? r52 : null))) {
                        return false;
                    }
                } else if ((obj instanceof o3.v) && (obj2 instanceof o3.v)) {
                    o3.v vVar = (o3.v) obj2;
                    long[] jArr = ((o3.v) obj).f13162n;
                    if (jArr == null) {
                        jArr = null;
                    }
                    ?? r53 = vVar.f13162n;
                    if (!Arrays.equals(jArr, (long[]) (r53 != 0 ? r53 : null))) {
                        return false;
                    }
                } else if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void G(int i5, int i6, int i7, byte[] bArr, byte[] bArr2) {
        C3.l.f(bArr, "<this>");
        C3.l.f(bArr2, "destination");
        System.arraycopy(bArr, i6, bArr2, i5, i7 - i6);
    }

    public static void H(int i5, int i6, int i7, int[] iArr, int[] iArr2) {
        C3.l.f(iArr, "<this>");
        C3.l.f(iArr2, "destination");
        System.arraycopy(iArr, i6, iArr2, i5, i7 - i6);
    }

    public static void I(int i5, int i6, int i7, Object[] objArr, Object[] objArr2) {
        C3.l.f(objArr, "<this>");
        C3.l.f(objArr2, "destination");
        System.arraycopy(objArr, i6, objArr2, i5, i7 - i6);
    }

    public static void J(char[] cArr, char[] cArr2, int i5, int i6, int i7) {
        C3.l.f(cArr, "<this>");
        C3.l.f(cArr2, "destination");
        System.arraycopy(cArr, i6, cArr2, i5, i7 - i6);
    }

    public static /* synthetic */ void K(int i5, int i6, int i7, int[] iArr, int[] iArr2) {
        if ((i7 & 2) != 0) {
            i5 = 0;
        }
        if ((i7 & 8) != 0) {
            i6 = iArr.length;
        }
        H(i5, 0, i6, iArr, iArr2);
    }

    public static /* synthetic */ void L(int i5, int i6, int i7, Object[] objArr, Object[] objArr2) {
        if ((i7 & 4) != 0) {
            i5 = 0;
        }
        if ((i7 & 8) != 0) {
            i6 = objArr.length;
        }
        I(0, i5, i6, objArr, objArr2);
    }

    public static byte[] M(byte[] bArr, int i5, int i6) {
        C3.l.f(bArr, "<this>");
        AbstractC0691c.r(i6, bArr.length);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, i5, i6);
        C3.l.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static Object[] N(Object[] objArr, int i5, int i6) {
        C3.l.f(objArr, "<this>");
        AbstractC0691c.r(i6, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i5, i6);
        C3.l.e(copyOfRange, "copyOfRange(...)");
        return copyOfRange;
    }

    public static void O(int i5, int i6, Object obj, Object[] objArr) {
        C3.l.f(objArr, "<this>");
        Arrays.fill(objArr, i5, i6, obj);
    }

    public static void P(long[] jArr) {
        int length = jArr.length;
        C3.l.f(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static /* synthetic */ void Q(Object[] objArr, Object obj) {
        O(0, objArr.length, obj, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [H3.d, H3.b] */
    public static H3.d R(int[] iArr) {
        return new H3.b(0, iArr.length - 1, 1);
    }

    public static int S(Object[] objArr, Object obj) {
        C3.l.f(objArr, "<this>");
        int i5 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i5 < length) {
                if (objArr[i5] == null) {
                    return i5;
                }
                i5++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i5 < length2) {
            if (obj.equals(objArr[i5])) {
                return i5;
            }
            i5++;
        }
        return -1;
    }

    public static char T(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static List U(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? new ArrayList(new C1302j(objArr, false)) : e4.l.G(objArr[0]) : C1314v.f13647n;
    }
}
