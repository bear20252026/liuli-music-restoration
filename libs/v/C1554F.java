package v;

import C.P0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import y0.InterfaceC1769w;

/* renamed from: v.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1554F extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public int f15583A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f15584B;

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.c(i5);
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return this.f15583A == 1 ? interfaceC1615I.a0(i5) : interfaceC1615I.e0(i5);
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        int a02 = this.f15583A == 1 ? interfaceC1615I.a0(T0.a.g(j5)) : interfaceC1615I.e0(T0.a.g(j5));
        if (a02 < 0) {
            a02 = 0;
        }
        if (a02 >= 0) {
            long O4 = J2.a.O(a02, a02, 0, Integer.MAX_VALUE);
            if (this.f15584B) {
                O4 = J2.a.L(j5, O4);
            }
            AbstractC1624S b5 = interfaceC1615I.b(O4);
            return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new P0(b5, 10));
        }
        m4.d.Q("width(" + a02 + ") must be >= 0");
        throw null;
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return interfaceC1615I.g0(i5);
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return this.f15583A == 1 ? interfaceC1615I.a0(i5) : interfaceC1615I.e0(i5);
    }
}
