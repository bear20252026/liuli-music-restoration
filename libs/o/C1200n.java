package o;

import B2.C0055t;
import B2.b0;
import N.InterfaceC0341a0;
import N.U0;
import p.q0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import w0.InterfaceC1652v;

/* renamed from: o.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1200n implements InterfaceC1652v {

    /* renamed from: b, reason: collision with root package name */
    public final q0 f12938b;

    /* renamed from: c, reason: collision with root package name */
    public final U0 f12939c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1201o f12940d;

    public C1200n(C1201o c1201o, q0 q0Var, InterfaceC0341a0 interfaceC0341a0) {
        this.f12940d = c1201o;
        this.f12938b = q0Var;
        this.f12939c = interfaceC0341a0;
    }

    @Override // w0.InterfaceC1652v
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.c(i5);
    }

    @Override // w0.InterfaceC1652v
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.e0(i5);
    }

    @Override // w0.InterfaceC1652v
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(j5);
        C1201o c1201o = this.f12940d;
        long d5 = interfaceC1618L.x() ? q0.c.d(b5.f16034n, b5.f16035o) : ((T0.j) this.f12938b.a(new C0055t(c1201o, 23, this), new b0(23, c1201o)).getValue()).f7204a;
        return interfaceC1618L.l((int) (d5 >> 32), (int) (4294967295L & d5), C1315w.f13648n, new C1199m(c1201o, b5, d5));
    }

    @Override // w0.InterfaceC1652v
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.g0(i5);
    }

    @Override // w0.InterfaceC1652v
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.a0(i5);
    }
}
