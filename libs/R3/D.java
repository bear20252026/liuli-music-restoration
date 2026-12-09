package R3;

import Q3.F;
import Q3.Q;

/* loaded from: classes.dex */
public final class D extends F implements Q {
    @Override // Q3.Q
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            Object[] objArr = this.f6773u;
            C3.l.c(objArr);
            valueOf = Integer.valueOf(((Number) objArr[((int) ((this.f6774v + ((int) ((q() + this.f6776x) - this.f6774v))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return valueOf;
    }

    public final void x(int i5) {
        synchronized (this) {
            Object[] objArr = this.f6773u;
            C3.l.c(objArr);
            f(Integer.valueOf(((Number) objArr[((int) ((this.f6774v + ((int) ((q() + this.f6776x) - this.f6774v))) - 1)) & (objArr.length - 1)]).intValue() + i5));
        }
    }
}
