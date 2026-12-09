package c3;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: c3.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0573B extends d0 implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Comparator[] f8793n;

    public C0573B(C0613q c0613q, C0613q c0613q2) {
        this.f8793n = new Comparator[]{c0613q, c0613q2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i5 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f8793n;
            if (i5 >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i5].compare(obj, obj2);
            if (compare != 0) {
                return compare;
            }
            i5++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0573B) {
            return Arrays.equals(this.f8793n, ((C0573B) obj).f8793n);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8793n);
    }

    public final String toString() {
        return B1.s.l(new StringBuilder("Ordering.compound("), Arrays.toString(this.f8793n), ")");
    }
}
