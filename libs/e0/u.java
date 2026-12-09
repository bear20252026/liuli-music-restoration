package e0;

import java.util.Arrays;
import java.util.Comparator;
import p3.AbstractC1304l;
import y0.AbstractC1753f;
import y0.D;

/* loaded from: classes.dex */
public final class u implements Comparator {

    /* renamed from: n, reason: collision with root package name */
    public static final u f9243n = new Object();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        s sVar = (s) obj;
        s sVar2 = (s) obj2;
        int i5 = 0;
        if (!AbstractC0661d.t(sVar) || !AbstractC0661d.t(sVar2)) {
            if (AbstractC0661d.t(sVar)) {
                return -1;
            }
            return AbstractC0661d.t(sVar2) ? 1 : 0;
        }
        D t4 = AbstractC1753f.t(sVar);
        D t5 = AbstractC1753f.t(sVar2);
        if (C3.l.a(t4, t5)) {
            return 0;
        }
        Object[] objArr = new D[16];
        int i6 = 0;
        while (t4 != null) {
            int i7 = i6 + 1;
            if (objArr.length < i7) {
                objArr = Arrays.copyOf(objArr, Math.max(i7, objArr.length * 2));
                C3.l.e(objArr, "copyOf(this, newSize)");
            }
            if (i6 != 0) {
                AbstractC1304l.I(0 + 1, 0, i6, objArr, objArr);
            }
            objArr[0] = t4;
            i6++;
            t4 = t4.s();
        }
        Object[] objArr2 = new D[16];
        int i8 = 0;
        while (t5 != null) {
            int i9 = i8 + 1;
            if (objArr2.length < i9) {
                objArr2 = Arrays.copyOf(objArr2, Math.max(i9, objArr2.length * 2));
                C3.l.e(objArr2, "copyOf(this, newSize)");
            }
            if (i8 != 0) {
                AbstractC1304l.I(0 + 1, 0, i8, objArr2, objArr2);
            }
            objArr2[0] = t5;
            i8++;
            t5 = t5.s();
        }
        int min = Math.min(i6 - 1, i8 - 1);
        if (min >= 0) {
            while (C3.l.a(objArr[i5], objArr2[i5])) {
                if (i5 != min) {
                    i5++;
                }
            }
            return C3.l.g(((D) objArr[i5]).t(), ((D) objArr2[i5]).t());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.".toString());
    }
}
