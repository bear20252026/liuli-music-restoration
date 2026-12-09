package c3;

import java.util.Objects;

/* renamed from: c3.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0585N extends AbstractC0576E {
    @Override // c3.AbstractC0576E
    public final /* bridge */ /* synthetic */ AbstractC0576E b(Object obj) {
        h(obj);
        return this;
    }

    public final void h(Object obj) {
        obj.getClass();
        a(obj);
    }

    public final AbstractC0586O i() {
        int i5 = this.f8795b;
        if (i5 == 0) {
            int i6 = AbstractC0586O.f8813p;
            return l0.f8887w;
        }
        if (i5 != 1) {
            AbstractC0586O j5 = AbstractC0586O.j(i5, this.f8794a);
            this.f8795b = j5.size();
            this.f8796c = true;
            return j5;
        }
        Object obj = this.f8794a[0];
        Objects.requireNonNull(obj);
        int i7 = AbstractC0586O.f8813p;
        return new s0(obj);
    }
}
