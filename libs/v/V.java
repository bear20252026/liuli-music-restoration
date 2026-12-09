package v;

import C.P0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class V extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public float f15618A;

    /* renamed from: B, reason: collision with root package name */
    public float f15619B;

    @Override // y0.InterfaceC1769w
    public final int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        int c5 = interfaceC1615I.c(i5);
        int Q4 = !T0.e.a(this.f15619B, Float.NaN) ? interfaceC1647q.Q(this.f15619B) : 0;
        return c5 < Q4 ? Q4 : c5;
    }

    @Override // y0.InterfaceC1769w
    public final int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        int e02 = interfaceC1615I.e0(i5);
        int Q4 = !T0.e.a(this.f15618A, Float.NaN) ? interfaceC1647q.Q(this.f15618A) : 0;
        return e02 < Q4 ? Q4 : e02;
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        int j6;
        int i5 = 0;
        if (T0.e.a(this.f15618A, Float.NaN) || T0.a.j(j5) != 0) {
            j6 = T0.a.j(j5);
        } else {
            j6 = interfaceC1618L.Q(this.f15618A);
            int h5 = T0.a.h(j5);
            if (j6 > h5) {
                j6 = h5;
            }
            if (j6 < 0) {
                j6 = 0;
            }
        }
        int h6 = T0.a.h(j5);
        if (T0.e.a(this.f15619B, Float.NaN) || T0.a.i(j5) != 0) {
            i5 = T0.a.i(j5);
        } else {
            int Q4 = interfaceC1618L.Q(this.f15619B);
            int g5 = T0.a.g(j5);
            if (Q4 > g5) {
                Q4 = g5;
            }
            if (Q4 >= 0) {
                i5 = Q4;
            }
        }
        AbstractC1624S b5 = interfaceC1615I.b(J2.a.s(j6, h6, i5, T0.a.g(j5)));
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new P0(b5, 12));
    }

    @Override // y0.InterfaceC1769w
    public final int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        int g02 = interfaceC1615I.g0(i5);
        int Q4 = !T0.e.a(this.f15619B, Float.NaN) ? interfaceC1647q.Q(this.f15619B) : 0;
        return g02 < Q4 ? Q4 : g02;
    }

    @Override // y0.InterfaceC1769w
    public final int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        int a02 = interfaceC1615I.a0(i5);
        int Q4 = !T0.e.a(this.f15618A, Float.NaN) ? interfaceC1647q.Q(this.f15618A) : 0;
        return a02 < Q4 ? Q4 : a02;
    }
}
