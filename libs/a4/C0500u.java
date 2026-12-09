package a4;

import p3.AbstractC1291E;
import p3.AbstractC1306n;

/* renamed from: a4.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0500u extends U {

    /* renamed from: l, reason: collision with root package name */
    public final Y3.j f8173l;

    /* renamed from: m, reason: collision with root package name */
    public final o3.o f8174m;

    public C0500u(String str, int i5) {
        super(str, null, i5);
        this.f8173l = Y3.j.f7897n;
        this.f8174m = AbstractC1291E.u(new C0499t(i5, str, this));
    }

    @Override // a4.U, Y3.g
    public final m4.l c() {
        return this.f8173l;
    }

    @Override // a4.U
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Y3.g)) {
            return false;
        }
        Y3.g gVar = (Y3.g) obj;
        if (gVar.c() != Y3.j.f7897n) {
            return false;
        }
        return C3.l.a(this.f8090a, gVar.b()) && C3.l.a(S.b(this), S.b(gVar));
    }

    @Override // a4.U
    public final int hashCode() {
        int hashCode = this.f8090a.hashCode();
        Y3.i iVar = new Y3.i(this, 1);
        int i5 = 1;
        while (iVar.hasNext()) {
            int i6 = i5 * 31;
            String str = (String) iVar.next();
            i5 = i6 + (str != null ? str.hashCode() : 0);
        }
        return (hashCode * 31) + i5;
    }

    @Override // a4.U, Y3.g
    public final Y3.g k(int i5) {
        return ((Y3.g[]) this.f8174m.getValue())[i5];
    }

    @Override // a4.U
    public final String toString() {
        return AbstractC1306n.s0(new J3.p(1, this), ", ", B1.s.k(new StringBuilder(), this.f8090a, '('), ")", null, 56);
    }
}
