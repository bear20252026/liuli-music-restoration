package v;

import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class d0 extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public int f15664A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f15665B;

    /* renamed from: C, reason: collision with root package name */
    public B3.e f15666C;

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(J2.a.s(this.f15664A != 1 ? 0 : T0.a.j(j5), (this.f15664A == 1 || !this.f15665B) ? T0.a.h(j5) : Integer.MAX_VALUE, this.f15664A == 2 ? T0.a.i(j5) : 0, (this.f15664A == 2 || !this.f15665B) ? T0.a.g(j5) : Integer.MAX_VALUE));
        int q5 = m4.d.q(b5.f16034n, T0.a.j(j5), T0.a.h(j5));
        int q6 = m4.d.q(b5.f16035o, T0.a.i(j5), T0.a.g(j5));
        return interfaceC1618L.l(q5, q6, C1315w.f13648n, new c0(this, q5, b5, q6, interfaceC1618L));
    }
}
