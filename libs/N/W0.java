package N;

/* loaded from: classes.dex */
public final class W0 implements X0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5598a;

    public W0(Object obj) {
        this.f5598a = obj;
    }

    @Override // N.X0
    public final Object a(InterfaceC0365m0 interfaceC0365m0) {
        return this.f5598a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof W0) && C3.l.a(this.f5598a, ((W0) obj).f5598a);
    }

    public final int hashCode() {
        Object obj = this.f5598a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f5598a + ')';
    }
}
