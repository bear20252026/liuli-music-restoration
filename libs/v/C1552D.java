package v;

import N.C0346d;
import N.C0357i0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1652v;
import x0.C1732g;
import x0.InterfaceC1730e;
import x0.InterfaceC1731f;

/* renamed from: v.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1552D implements InterfaceC1652v, InterfaceC1730e, Z.m {

    /* renamed from: b, reason: collision with root package name */
    public final X f15576b;

    /* renamed from: c, reason: collision with root package name */
    public final C0357i0 f15577c;

    /* renamed from: d, reason: collision with root package name */
    public final C0357i0 f15578d;

    public C1552D(X x4) {
        this.f15576b = x4;
        N.V v4 = N.V.f5595s;
        this.f15577c = C0346d.Q(x4, v4);
        this.f15578d = C0346d.Q(x4, v4);
    }

    @Override // w0.InterfaceC1652v
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        C0357i0 c0357i0 = this.f15577c;
        int a5 = ((X) c0357i0.getValue()).a(interfaceC1618L, interfaceC1618L.getLayoutDirection());
        int c5 = ((X) c0357i0.getValue()).c(interfaceC1618L);
        int b5 = ((X) c0357i0.getValue()).b(interfaceC1618L, interfaceC1618L.getLayoutDirection()) + a5;
        int d5 = ((X) c0357i0.getValue()).d(interfaceC1618L) + c5;
        AbstractC1624S b6 = interfaceC1615I.b(J2.a.k0(-b5, -d5, j5));
        return interfaceC1618L.l(J2.a.N(j5, b6.f16034n + b5), J2.a.M(j5, b6.f16035o + d5), C1315w.f13648n, new D.c(b6, a5, c5, 3));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1552D) {
            return C3.l.a(((C1552D) obj).f15576b, this.f15576b);
        }
        return false;
    }

    @Override // x0.InterfaceC1730e
    public final C1732g getKey() {
        return a0.f15649a;
    }

    @Override // x0.InterfaceC1730e
    public final Object getValue() {
        return (X) this.f15578d.getValue();
    }

    public final int hashCode() {
        return this.f15576b.hashCode();
    }

    public final void j(InterfaceC1731f interfaceC1731f) {
        X x4 = (X) interfaceC1731f.i(a0.f15649a);
        X x5 = this.f15576b;
        this.f15577c.setValue(new C1578y(x5, x4));
        this.f15578d.setValue(new U(x4, x5));
    }
}
