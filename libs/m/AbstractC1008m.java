package m;

import java.util.ConcurrentModificationException;
import n.AbstractC1140a;

/* renamed from: m.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1008m {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f11577a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object[] f11578b = new Object[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object f11579c = new Object();

    public static final void a(C0994H c0994h) {
        int i5 = c0994h.f11548q;
        int[] iArr = c0994h.f11546o;
        Object[] objArr = c0994h.f11547p;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (obj != f11579c) {
                if (i7 != i6) {
                    iArr[i6] = iArr[i7];
                    objArr[i6] = obj;
                    objArr[i7] = null;
                }
                i6++;
            }
        }
        c0994h.f11545n = false;
        c0994h.f11548q = i6;
    }

    public static final void b(C1001f c1001f, int i5) {
        C3.l.f(c1001f, "<this>");
        c1001f.f11565n = new int[i5];
        c1001f.f11566o = new Object[i5];
    }

    public static final int c(C1001f c1001f, Object obj, int i5) {
        C3.l.f(c1001f, "<this>");
        int i6 = c1001f.f11567p;
        if (i6 == 0) {
            return -1;
        }
        try {
            int a5 = AbstractC1140a.a(c1001f.f11565n, c1001f.f11567p, i5);
            if (a5 < 0 || C3.l.a(obj, c1001f.f11566o[a5])) {
                return a5;
            }
            int i7 = a5 + 1;
            while (i7 < i6 && c1001f.f11565n[i7] == i5) {
                if (C3.l.a(obj, c1001f.f11566o[i7])) {
                    return i7;
                }
                i7++;
            }
            for (int i8 = a5 - 1; i8 >= 0 && c1001f.f11565n[i8] == i5; i8--) {
                if (C3.l.a(obj, c1001f.f11566o[i8])) {
                    return i8;
                }
            }
            return ~i7;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
