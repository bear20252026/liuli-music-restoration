package y0;

import w0.C1643m;
import w0.C1649s;
import w0.InterfaceC1615I;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;

/* renamed from: y0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1769w extends InterfaceC1759l {
    default int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        int i6 = 2;
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, i6, i6, 2), J2.a.t(i5, 0, 13)).d();
    }

    default int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, 2, 1, 2), J2.a.t(0, i5, 7)).l();
    }

    InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5);

    default int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, 1, 2, 2), J2.a.t(i5, 0, 13)).d();
    }

    default int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        int i6 = 1;
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, i6, i6, 2), J2.a.t(0, i5, 7)).l();
    }
}
