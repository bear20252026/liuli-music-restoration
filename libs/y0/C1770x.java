package y0;

import w0.AbstractC1624S;
import w0.C1646p;

/* renamed from: y0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1770x extends N {

    /* renamed from: E, reason: collision with root package name */
    public final /* synthetic */ C1771y f17212E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1770x(C1771y c1771y) {
        super(c1771y);
        this.f17212E = c1771y;
    }

    @Override // w0.InterfaceC1615I
    public final int a0(int i5) {
        C1771y c1771y = this.f17212E;
        InterfaceC1769w interfaceC1769w = c1771y.f17214Y;
        Y y2 = c1771y.f17111A;
        C3.l.c(y2);
        N V0 = y2.V0();
        C3.l.c(V0);
        return interfaceC1769w.h(this, V0, i5);
    }

    @Override // w0.InterfaceC1615I
    public final AbstractC1624S b(long j5) {
        p0(j5);
        new T0.a(j5);
        C1771y c1771y = this.f17212E;
        c1771y.getClass();
        InterfaceC1769w interfaceC1769w = c1771y.f17214Y;
        Y y2 = c1771y.f17111A;
        C3.l.c(y2);
        N V0 = y2.V0();
        C3.l.c(V0);
        N.L0(this, interfaceC1769w.e(this, V0, j5));
        return this;
    }

    @Override // w0.InterfaceC1615I
    public final int c(int i5) {
        C1771y c1771y = this.f17212E;
        InterfaceC1769w interfaceC1769w = c1771y.f17214Y;
        Y y2 = c1771y.f17111A;
        C3.l.c(y2);
        N V0 = y2.V0();
        C3.l.c(V0);
        return interfaceC1769w.b(this, V0, i5);
    }

    @Override // w0.InterfaceC1615I
    public final int e0(int i5) {
        C1771y c1771y = this.f17212E;
        InterfaceC1769w interfaceC1769w = c1771y.f17214Y;
        Y y2 = c1771y.f17111A;
        C3.l.c(y2);
        N V0 = y2.V0();
        C3.l.c(V0);
        return interfaceC1769w.c(this, V0, i5);
    }

    @Override // w0.InterfaceC1615I
    public final int g0(int i5) {
        C1771y c1771y = this.f17212E;
        InterfaceC1769w interfaceC1769w = c1771y.f17214Y;
        Y y2 = c1771y.f17111A;
        C3.l.c(y2);
        N V0 = y2.V0();
        C3.l.c(V0);
        return interfaceC1769w.f(this, V0, i5);
    }

    @Override // y0.M
    public final int q0(C1646p c1646p) {
        int c5 = AbstractC1753f.c(this, c1646p);
        this.f17068D.put(c1646p, Integer.valueOf(c5));
        return c5;
    }
}
