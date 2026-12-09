package p;

/* renamed from: p.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1253h0 implements InterfaceC1260l {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1260l f13396a;

    /* renamed from: b, reason: collision with root package name */
    public final long f13397b;

    public C1253h0(InterfaceC1233B interfaceC1233B, long j5) {
        this.f13396a = interfaceC1233B;
        this.f13397b = j5;
    }

    @Override // p.InterfaceC1260l
    public final D0 a(B0 b02) {
        return new C1255i0(this.f13396a.a(b02), this.f13397b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1253h0)) {
            return false;
        }
        C1253h0 c1253h0 = (C1253h0) obj;
        return c1253h0.f13397b == this.f13397b && C3.l.a(c1253h0.f13396a, this.f13396a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f13397b) + (this.f13396a.hashCode() * 31);
    }
}
