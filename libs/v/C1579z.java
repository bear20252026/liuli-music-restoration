package v;

import C.P0;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* renamed from: v.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1579z extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public int f15721A;

    /* renamed from: B, reason: collision with root package name */
    public float f15722B;

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        int j6;
        int h5;
        int g5;
        int i5;
        if (!T0.a.d(j5) || this.f15721A == 1) {
            j6 = T0.a.j(j5);
            h5 = T0.a.h(j5);
        } else {
            j6 = m4.d.q(Math.round(T0.a.h(j5) * this.f15722B), T0.a.j(j5), T0.a.h(j5));
            h5 = j6;
        }
        if (!T0.a.c(j5) || this.f15721A == 2) {
            int i6 = T0.a.i(j5);
            g5 = T0.a.g(j5);
            i5 = i6;
        } else {
            i5 = m4.d.q(Math.round(T0.a.g(j5) * this.f15722B), T0.a.i(j5), T0.a.g(j5));
            g5 = i5;
        }
        AbstractC1624S b5 = interfaceC1615I.b(J2.a.s(j6, h5, i5, g5));
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new P0(b5, 9));
    }
}
