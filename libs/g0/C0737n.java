package g0;

import B2.C0055t;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* renamed from: g0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0737n extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public B3.c f9675A;

    public C0737n(B3.c cVar) {
        this.f9675A = cVar;
    }

    @Override // Z.n
    public final boolean E0() {
        return false;
    }

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(j5);
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new C0055t(b5, 20, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f9675A + ')';
    }
}
