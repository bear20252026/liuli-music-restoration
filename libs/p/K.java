package p;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13245a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1274z f13246b;

    /* renamed from: c, reason: collision with root package name */
    public int f13247c;

    public K(Float f5, InterfaceC1274z interfaceC1274z) {
        this.f13245a = f5;
        this.f13246b = interfaceC1274z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof K)) {
            return false;
        }
        K k5 = (K) obj;
        return C3.l.a(k5.f13245a, this.f13245a) && C3.l.a(k5.f13246b, this.f13246b) && k5.f13247c == this.f13247c;
    }

    public final int hashCode() {
        Object obj = this.f13245a;
        return this.f13246b.hashCode() + AbstractC1254i.a(this.f13247c, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
