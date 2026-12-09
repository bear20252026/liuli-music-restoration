package u1;

import c3.AbstractC0582K;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final String f15254c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f15255d;

    /* renamed from: a, reason: collision with root package name */
    public final h0 f15256a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0582K f15257b;

    static {
        int i5 = x1.y.f16720a;
        f15254c = Integer.toString(0, 36);
        f15255d = Integer.toString(1, 36);
    }

    public i0(h0 h0Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= h0Var.f15235a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f15256a = h0Var;
        this.f15257b = AbstractC0582K.k(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i0.class != obj.getClass()) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f15256a.equals(i0Var.f15256a) && this.f15257b.equals(i0Var.f15257b);
    }

    public final int hashCode() {
        return (this.f15257b.hashCode() * 31) + this.f15256a.hashCode();
    }
}
