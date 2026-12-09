package K;

import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.AbstractC1753f;
import y0.InterfaceC1758k;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class O extends Z.n implements InterfaceC1758k, InterfaceC1769w {
    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        float f5 = 0;
        float k5 = m4.d.k(((T0.e) AbstractC1753f.i(this, M.f3712a)).f7195n, f5);
        AbstractC1624S b5 = interfaceC1615I.b(j5);
        boolean z4 = this.f7945z && (Float.isNaN(k5) ^ true) && Float.compare(k5, f5) > 0;
        int Q4 = true ^ Float.isNaN(k5) ? interfaceC1618L.Q(k5) : 0;
        int max = z4 ? Math.max(b5.f16034n, Q4) : b5.f16034n;
        int max2 = z4 ? Math.max(b5.f16035o, Q4) : b5.f16035o;
        return interfaceC1618L.l(max, max2, C1315w.f13648n, new D.c(max, max2, b5));
    }
}
