package N;

/* loaded from: classes.dex */
public final class J implements X0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0341a0 f5533a;

    public J(C0357i0 c0357i0) {
        this.f5533a = c0357i0;
    }

    @Override // N.X0
    public final Object a(InterfaceC0365m0 interfaceC0365m0) {
        return this.f5533a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof J) && C3.l.a(this.f5533a, ((J) obj).f5533a);
    }

    public final int hashCode() {
        return this.f5533a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f5533a + ')';
    }
}
