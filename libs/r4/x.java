package r4;

import java.util.RandomAccess;
import p3.AbstractC1297e;

/* loaded from: classes.dex */
public final class x extends AbstractC1297e implements RandomAccess {

    /* renamed from: n, reason: collision with root package name */
    public final C1395k[] f14188n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f14189o;

    public x(C1395k[] c1395kArr, int[] iArr) {
        this.f14188n = c1395kArr;
        this.f14189o = iArr;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        return this.f14188n.length;
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1395k) {
            return super.contains((C1395k) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        return this.f14188n[i5];
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C1395k) {
            return super.indexOf((C1395k) obj);
        }
        return -1;
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C1395k) {
            return super.lastIndexOf((C1395k) obj);
        }
        return -1;
    }
}
