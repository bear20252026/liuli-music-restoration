package B2;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1304l;
import p3.AbstractC1308p;
import p3.C1314v;

/* loaded from: classes.dex */
public final class S extends Z {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f545k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S(int i5, boolean z4) {
        super(z4);
        this.f545k = i5;
    }

    public static float[] i(String str) {
        return new float[]{Float.valueOf(Float.parseFloat(str)).floatValue()};
    }

    public static int[] j(String str) {
        return new int[]{((Number) Z.f552a.d(str)).intValue()};
    }

    public static long[] k(String str) {
        return new long[]{((Number) Z.f554c.d(str)).longValue()};
    }

    public static boolean[] l(String str) {
        return new boolean[]{((Boolean) Z.f558g.d(str)).booleanValue()};
    }

    @Override // B2.Z
    public final Object a(String str, Bundle bundle) {
        switch (this.f545k) {
            case 0:
                return (boolean[]) B1.s.d(bundle, "bundle", str, "key", str);
            case 1:
                return (float[]) B1.s.d(bundle, "bundle", str, "key", str);
            case 2:
                return (int[]) B1.s.d(bundle, "bundle", str, "key", str);
            case 3:
                return (long[]) B1.s.d(bundle, "bundle", str, "key", str);
            default:
                return (String[]) B1.s.d(bundle, "bundle", str, "key", str);
        }
    }

    @Override // B2.Z
    public final String b() {
        switch (this.f545k) {
            case 0:
                return "boolean[]";
            case 1:
                return "float[]";
            case 2:
                return "integer[]";
            case 3:
                return "long[]";
            default:
                return "string[]";
        }
    }

    @Override // B2.Z
    public final Object c(Object obj, String str) {
        switch (this.f545k) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return l(str);
                }
                boolean[] l5 = l(str);
                int length = zArr.length;
                boolean[] copyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(l5, 0, copyOf, length, 1);
                C3.l.c(copyOf);
                return copyOf;
            case 1:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return i(str);
                }
                float[] i5 = i(str);
                int length2 = fArr.length;
                float[] copyOf2 = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(i5, 0, copyOf2, length2, 1);
                C3.l.c(copyOf2);
                return copyOf2;
            case 2:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return j(str);
                }
                int[] j5 = j(str);
                int length3 = iArr.length;
                int[] copyOf3 = Arrays.copyOf(iArr, length3 + 1);
                System.arraycopy(j5, 0, copyOf3, length3, 1);
                C3.l.c(copyOf3);
                return copyOf3;
            case 3:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return k(str);
                }
                long[] k5 = k(str);
                int length4 = jArr.length;
                long[] copyOf4 = Arrays.copyOf(jArr, length4 + 1);
                System.arraycopy(k5, 0, copyOf4, length4, 1);
                C3.l.c(copyOf4);
                return copyOf4;
            default:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return new String[]{str};
                }
                int length5 = strArr.length;
                Object[] copyOf5 = Arrays.copyOf(strArr, length5 + 1);
                System.arraycopy(new String[]{str}, 0, copyOf5, length5, 1);
                C3.l.c(copyOf5);
                return (String[]) copyOf5;
        }
    }

    @Override // B2.Z
    public final Object d(String str) {
        switch (this.f545k) {
            case 0:
                return l(str);
            case 1:
                return i(str);
            case 2:
                return j(str);
            case 3:
                return k(str);
            default:
                return new String[]{str};
        }
    }

    @Override // B2.Z
    public final void e(Bundle bundle, String str, Object obj) {
        switch (this.f545k) {
            case 0:
                C3.l.f(str, "key");
                bundle.putBooleanArray(str, (boolean[]) obj);
                return;
            case 1:
                C3.l.f(str, "key");
                bundle.putFloatArray(str, (float[]) obj);
                return;
            case 2:
                C3.l.f(str, "key");
                bundle.putIntArray(str, (int[]) obj);
                return;
            case 3:
                C3.l.f(str, "key");
                bundle.putLongArray(str, (long[]) obj);
                return;
            default:
                C3.l.f(str, "key");
                bundle.putStringArray(str, (String[]) obj);
                return;
        }
    }

    @Override // B2.Z
    public final boolean g(Object obj, Object obj2) {
        Boolean[] boolArr;
        Float[] fArr;
        Integer[] numArr;
        Long[] lArr;
        switch (this.f545k) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                Boolean[] boolArr2 = null;
                if (zArr != null) {
                    boolArr = new Boolean[zArr.length];
                    int length = zArr.length;
                    for (int i5 = 0; i5 < length; i5++) {
                        boolArr[i5] = Boolean.valueOf(zArr[i5]);
                    }
                } else {
                    boolArr = null;
                }
                if (zArr2 != null) {
                    boolArr2 = new Boolean[zArr2.length];
                    int length2 = zArr2.length;
                    for (int i6 = 0; i6 < length2; i6++) {
                        boolArr2[i6] = Boolean.valueOf(zArr2[i6]);
                    }
                }
                return AbstractC1304l.F(boolArr, boolArr2);
            case 1:
                float[] fArr2 = (float[]) obj;
                float[] fArr3 = (float[]) obj2;
                Float[] fArr4 = null;
                if (fArr2 != null) {
                    fArr = new Float[fArr2.length];
                    int length3 = fArr2.length;
                    for (int i7 = 0; i7 < length3; i7++) {
                        fArr[i7] = Float.valueOf(fArr2[i7]);
                    }
                } else {
                    fArr = null;
                }
                if (fArr3 != null) {
                    fArr4 = new Float[fArr3.length];
                    int length4 = fArr3.length;
                    for (int i8 = 0; i8 < length4; i8++) {
                        fArr4[i8] = Float.valueOf(fArr3[i8]);
                    }
                }
                return AbstractC1304l.F(fArr, fArr4);
            case 2:
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                Integer[] numArr2 = null;
                if (iArr != null) {
                    numArr = new Integer[iArr.length];
                    int length5 = iArr.length;
                    for (int i9 = 0; i9 < length5; i9++) {
                        numArr[i9] = Integer.valueOf(iArr[i9]);
                    }
                } else {
                    numArr = null;
                }
                if (iArr2 != null) {
                    numArr2 = new Integer[iArr2.length];
                    int length6 = iArr2.length;
                    for (int i10 = 0; i10 < length6; i10++) {
                        numArr2[i10] = Integer.valueOf(iArr2[i10]);
                    }
                }
                return AbstractC1304l.F(numArr, numArr2);
            case 3:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                Long[] lArr2 = null;
                if (jArr != null) {
                    lArr = new Long[jArr.length];
                    int length7 = jArr.length;
                    for (int i11 = 0; i11 < length7; i11++) {
                        lArr[i11] = Long.valueOf(jArr[i11]);
                    }
                } else {
                    lArr = null;
                }
                if (jArr2 != null) {
                    lArr2 = new Long[jArr2.length];
                    int length8 = jArr2.length;
                    for (int i12 = 0; i12 < length8; i12++) {
                        lArr2[i12] = Long.valueOf(jArr2[i12]);
                    }
                }
                return AbstractC1304l.F(lArr, lArr2);
            default:
                return AbstractC1304l.F((String[]) obj, (String[]) obj2);
        }
    }

    public final Object h() {
        switch (this.f545k) {
            case 0:
                return new boolean[0];
            case 1:
                return new float[0];
            case 2:
                return new int[0];
            case 3:
                return new long[0];
            default:
                return new String[0];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v17, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v24, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public final List m(Object obj) {
        ?? r02;
        ?? r03;
        ?? r04;
        ?? r05;
        switch (this.f545k) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return C1314v.f13647n;
                }
                C3.l.f(zArr, "<this>");
                int length = zArr.length;
                if (length != 0) {
                    if (length != 1) {
                        r02 = new ArrayList(zArr.length);
                        for (boolean z4 : zArr) {
                            r02.add(Boolean.valueOf(z4));
                        }
                    } else {
                        r02 = e4.l.G(Boolean.valueOf(zArr[0]));
                    }
                } else {
                    r02 = C1314v.f13647n;
                }
                ArrayList arrayList = new ArrayList(AbstractC1308p.c0(r02, 10));
                Iterator it = r02.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
                }
                return arrayList;
            case 1:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return C1314v.f13647n;
                }
                C3.l.f(fArr, "<this>");
                int length2 = fArr.length;
                if (length2 != 0) {
                    if (length2 != 1) {
                        r03 = new ArrayList(fArr.length);
                        for (float f5 : fArr) {
                            r03.add(Float.valueOf(f5));
                        }
                    } else {
                        r03 = e4.l.G(Float.valueOf(fArr[0]));
                    }
                } else {
                    r03 = C1314v.f13647n;
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(r03, 10));
                Iterator it2 = r03.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(String.valueOf(((Number) it2.next()).floatValue()));
                }
                return arrayList2;
            case 2:
                int[] iArr = (int[]) obj;
                if (iArr == null) {
                    return C1314v.f13647n;
                }
                C3.l.f(iArr, "<this>");
                int length3 = iArr.length;
                if (length3 != 0) {
                    if (length3 != 1) {
                        r04 = new ArrayList(iArr.length);
                        for (int i5 : iArr) {
                            r04.add(Integer.valueOf(i5));
                        }
                    } else {
                        r04 = e4.l.G(Integer.valueOf(iArr[0]));
                    }
                } else {
                    r04 = C1314v.f13647n;
                }
                ArrayList arrayList3 = new ArrayList(AbstractC1308p.c0(r04, 10));
                Iterator it3 = r04.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(String.valueOf(((Number) it3.next()).intValue()));
                }
                return arrayList3;
            case 3:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return C1314v.f13647n;
                }
                C3.l.f(jArr, "<this>");
                int length4 = jArr.length;
                if (length4 != 0) {
                    if (length4 != 1) {
                        r05 = new ArrayList(jArr.length);
                        for (long j5 : jArr) {
                            r05.add(Long.valueOf(j5));
                        }
                    } else {
                        r05 = e4.l.G(Long.valueOf(jArr[0]));
                    }
                } else {
                    r05 = C1314v.f13647n;
                }
                ArrayList arrayList4 = new ArrayList(AbstractC1308p.c0(r05, 10));
                Iterator it4 = r05.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(String.valueOf(((Number) it4.next()).longValue()));
                }
                return arrayList4;
            default:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return C1314v.f13647n;
                }
                ArrayList arrayList5 = new ArrayList(strArr.length);
                for (String str : strArr) {
                    arrayList5.add(Uri.encode(str));
                }
                return arrayList5;
        }
    }
}
