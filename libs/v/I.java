package v;

import C.C0076h;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import y0.InterfaceC1769w;

/* loaded from: classes.dex */
public final class I extends Z.n implements InterfaceC1769w {

    /* renamed from: A, reason: collision with root package name */
    public float f15589A;

    /* renamed from: B, reason: collision with root package name */
    public float f15590B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f15591C;

    @Override // y0.InterfaceC1769w
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        AbstractC1624S b5 = interfaceC1615I.b(j5);
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new C0076h(this, b5, interfaceC1618L, 15));
    }
}
