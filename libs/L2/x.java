package L2;

import Q3.AbstractC0448i;
import Q3.T;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1652v;

/* loaded from: classes.dex */
public final class x implements W2.h, InterfaceC1652v {

    /* renamed from: b, reason: collision with root package name */
    public final T f4975b = AbstractC0448i.b(new T0.a(E.f4901a));

    @Override // w0.InterfaceC1652v
    public final InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5) {
        T0.a aVar = new T0.a(j5);
        T t4 = this.f4975b;
        t4.getClass();
        t4.m(null, aVar);
        AbstractC1624S b5 = interfaceC1615I.b(j5);
        return interfaceC1618L.l(b5.f16034n, b5.f16035o, C1315w.f13648n, new v(b5, 0));
    }

    @Override // W2.h
    public final Object j(K2.i iVar) {
        return AbstractC0448i.i(new q(this.f4975b, 1), iVar);
    }
}
