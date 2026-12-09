package N;

import s.C1423f;

/* loaded from: classes.dex */
public final class A implements X0 {

    /* renamed from: a, reason: collision with root package name */
    public final B3.c f5458a = C1423f.f14445p;

    @Override // N.X0
    public final Object a(InterfaceC0365m0 interfaceC0365m0) {
        return this.f5458a.invoke(interfaceC0365m0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A) && C3.l.a(this.f5458a, ((A) obj).f5458a);
    }

    public final int hashCode() {
        return this.f5458a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f5458a + ')';
    }
}
