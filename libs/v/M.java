package v;

import C.C0076h;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class M extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public L f15603A;

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        float f5 = 0;
        if (Float.compare(this.f15603A.b(interfaceC1618L.getLayoutDirection()), f5) < 0 || Float.compare(this.f15603A.d(), f5) < 0 || Float.compare(this.f15603A.c(interfaceC1618L.getLayoutDirection()), f5) < 0 || Float.compare(this.f15603A.a(), f5) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative".toString());
        }
        int Q4 = interfaceC1618L.Q(this.f15603A.c(interfaceC1618L.getLayoutDirection())) + interfaceC1618L.Q(this.f15603A.b(interfaceC1618L.getLayoutDirection()));
        int Q5 = interfaceC1618L.Q(this.f15603A.a()) + interfaceC1618L.Q(this.f15603A.d());
        AbstractC1624S b5 = interfaceC1615I.b(J2.a.k0(-Q4, -Q5, j5));
        return interfaceC1618L.l(J2.a.N(j5, b5.f16034n + Q4), J2.a.M(j5, b5.f16035o + Q5), C1315w.f13648n, new C0076h(b5, interfaceC1618L, this, 18));
    }
}
