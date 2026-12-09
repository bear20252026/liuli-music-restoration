package u1;

import android.util.SparseBooleanArray;

/* renamed from: u1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1527n {

    /* renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f15372a;

    public C1527n(SparseBooleanArray sparseBooleanArray) {
        this.f15372a = sparseBooleanArray;
    }

    public final boolean a(int... iArr) {
        for (int i5 : iArr) {
            if (this.f15372a.get(i5)) {
                return true;
            }
        }
        return false;
    }

    public final int b(int i5) {
        SparseBooleanArray sparseBooleanArray = this.f15372a;
        x1.c.f(i5, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1527n)) {
            return false;
        }
        C1527n c1527n = (C1527n) obj;
        int i5 = x1.y.f16720a;
        SparseBooleanArray sparseBooleanArray = this.f15372a;
        if (i5 >= 24) {
            return sparseBooleanArray.equals(c1527n.f15372a);
        }
        if (sparseBooleanArray.size() != c1527n.f15372a.size()) {
            return false;
        }
        for (int i6 = 0; i6 < sparseBooleanArray.size(); i6++) {
            if (b(i6) != c1527n.b(i6)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i5 = x1.y.f16720a;
        SparseBooleanArray sparseBooleanArray = this.f15372a;
        if (i5 >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i6 = 0; i6 < sparseBooleanArray.size(); i6++) {
            size = (size * 31) + b(i6);
        }
        return size;
    }
}
