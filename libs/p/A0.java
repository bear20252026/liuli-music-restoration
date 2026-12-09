package p;

import k2.C0882e;

/* loaded from: classes.dex */
public final class A0 implements InterfaceC1273y {

    /* renamed from: a, reason: collision with root package name */
    public final int f13177a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13178b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1274z f13179c;

    public A0(int i5, InterfaceC1274z interfaceC1274z, int i6) {
        this((i6 & 1) != 0 ? 300 : i5, 0, (i6 & 4) != 0 ? AbstractC1232A.f13175a : interfaceC1274z);
    }

    @Override // p.InterfaceC1233B, p.InterfaceC1260l
    public final F0 a(B0 b02) {
        B0 b03 = C0.f13182a;
        return new C0882e(this.f13177a, this.f13178b, this.f13179c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A0)) {
            return false;
        }
        A0 a02 = (A0) obj;
        return a02.f13177a == this.f13177a && a02.f13178b == this.f13178b && C3.l.a(a02.f13179c, this.f13179c);
    }

    public final int hashCode() {
        return ((this.f13179c.hashCode() + (this.f13177a * 31)) * 31) + this.f13178b;
    }

    public A0(int i5, int i6, InterfaceC1274z interfaceC1274z) {
        this.f13177a = i5;
        this.f13178b = i6;
        this.f13179c = interfaceC1274z;
    }

    @Override // p.InterfaceC1260l
    public final D0 a(B0 b02) {
        return new C0882e(this.f13177a, this.f13178b, this.f13179c);
    }

    @Override // p.InterfaceC1273y, p.InterfaceC1233B, p.InterfaceC1260l
    public final E0 a(B0 b02) {
        return new C0882e(this.f13177a, this.f13178b, this.f13179c);
    }
}
