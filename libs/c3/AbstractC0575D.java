package c3;

import java.util.Collection;

/* renamed from: c3.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0575D extends AbstractC0584M {
    @Override // c3.AbstractC0584M
    public final AbstractC0577F e() {
        throw new AssertionError("should never be called");
    }

    @Override // c3.AbstractC0584M
    /* renamed from: g */
    public final AbstractC0577F values() {
        e0 e0Var = ((e0) this).f8857u;
        AbstractC0586O abstractC0586O = e0Var.f8811o;
        if (abstractC0586O != null) {
            return abstractC0586O;
        }
        i0 d5 = e0Var.d();
        e0Var.f8811o = d5;
        return d5;
    }

    @Override // c3.AbstractC0584M, java.util.Map
    public final Collection values() {
        e0 e0Var = ((e0) this).f8857u;
        AbstractC0586O abstractC0586O = e0Var.f8811o;
        if (abstractC0586O != null) {
            return abstractC0586O;
        }
        i0 d5 = e0Var.d();
        e0Var.f8811o = d5;
        return d5;
    }
}
