package p;

import s3.InterfaceC1491g;

/* renamed from: p.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1254i {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13398a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48};

    public static int a(int i5, int i6, int i7) {
        return (Integer.hashCode(i5) + i6) * i7;
    }

    public static /* synthetic */ void b(InterfaceC1491g interfaceC1491g) {
        if (interfaceC1491g != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ int c(int i5) {
        if (i5 != 0) {
            return i5 - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] d(int i5) {
        int[] iArr = new int[i5];
        System.arraycopy(f13398a, 0, iArr, 0, i5);
        return iArr;
    }
}
