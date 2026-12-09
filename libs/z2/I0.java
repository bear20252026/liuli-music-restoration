package z2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class I0 implements InterfaceC1910r0 {

    /* renamed from: n, reason: collision with root package name */
    public final A2.k0 f17836n;

    public I0(A2.k0 k0Var) {
        this.f17836n = k0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != I0.class) {
            return false;
        }
        return x1.y.a(this.f17836n, ((I0) obj).f17836n);
    }

    public final int hashCode() {
        return Objects.hash(this.f17836n);
    }
}
