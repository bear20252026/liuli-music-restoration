package q;

import N.C0351f0;
import X.AbstractC0472g;
import p3.C1315w;
import s.EnumC1418c0;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class I0 extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public H0 f13703A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f13704B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f13705C;

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return this.f13705C ? interfaceC1615I.c(i5) : interfaceC1615I.c(Integer.MAX_VALUE);
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return this.f13705C ? interfaceC1615I.e0(Integer.MAX_VALUE) : interfaceC1615I.e0(i5);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        e3.g.w(j5, this.f13705C ? EnumC1418c0.f14418n : EnumC1418c0.f14419o);
        AbstractC1624S b5 = interfaceC1615I.b(T0.a.a(j5, 0, this.f13705C ? T0.a.h(j5) : Integer.MAX_VALUE, 0, this.f13705C ? Integer.MAX_VALUE : T0.a.g(j5), 5));
        int i5 = b5.f16034n;
        int h5 = T0.a.h(j5);
        if (i5 > h5) {
            i5 = h5;
        }
        int i6 = b5.f16035o;
        int g5 = T0.a.g(j5);
        if (i6 > g5) {
            i6 = g5;
        }
        int i7 = b5.f16035o - i6;
        int i8 = b5.f16034n - i5;
        if (!this.f13705C) {
            i7 = i8;
        }
        H0 h02 = this.f13703A;
        C0351f0 c0351f0 = h02.f13696d;
        C0351f0 c0351f02 = h02.f13693a;
        c0351f0.k(i7);
        AbstractC0472g c5 = X.t.c();
        B3.c f5 = c5 != null ? c5.f() : null;
        AbstractC0472g d5 = X.t.d(c5);
        try {
            if (c0351f02.j() > i7) {
                c0351f02.k(i7);
            }
            X.t.f(c5, d5, f5);
            this.f13703A.f13694b.k(this.f13705C ? i6 : i5);
            return interfaceC1618L.l(i5, i6, C1315w.f13648n, new C.y0(this, i7, b5, 2));
        } catch (Throwable th) {
            X.t.f(c5, d5, f5);
            throw th;
        }
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return this.f13705C ? interfaceC1615I.g0(i5) : interfaceC1615I.g0(Integer.MAX_VALUE);
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return this.f13705C ? interfaceC1615I.a0(Integer.MAX_VALUE) : interfaceC1615I.a0(i5);
    }
}
