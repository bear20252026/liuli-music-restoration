package m1;

import android.util.SparseArray;

/* renamed from: m1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1058s {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f11880a;

    /* renamed from: b, reason: collision with root package name */
    public C1059t f11881b;

    public C1058s(int i5) {
        this.f11880a = new SparseArray(i5);
    }

    public final void a(C1059t c1059t, int i5, int i6) {
        int a5 = c1059t.a(i5);
        SparseArray sparseArray = this.f11880a;
        C1058s c1058s = sparseArray == null ? null : (C1058s) sparseArray.get(a5);
        if (c1058s == null) {
            c1058s = new C1058s(1);
            sparseArray.put(c1059t.a(i5), c1058s);
        }
        if (i6 > i5) {
            c1058s.a(c1059t, i5 + 1, i6);
        } else {
            c1058s.f11881b = c1059t;
        }
    }
}
