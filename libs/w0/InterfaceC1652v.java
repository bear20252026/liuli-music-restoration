package w0;

/* renamed from: w0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1652v extends Z.m {
    default int b(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, 2, 2, 1), J2.a.t(i5, 0, 13)).d();
    }

    default int c(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, 2, 1, 1), J2.a.t(0, i5, 7)).l();
    }

    InterfaceC1617K e(InterfaceC1618L interfaceC1618L, InterfaceC1615I interfaceC1615I, long j5);

    default int f(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, 1, 2, 1), J2.a.t(i5, 0, 13)).d();
    }

    default int h(InterfaceC1647q interfaceC1647q, InterfaceC1615I interfaceC1615I, int i5) {
        return e(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), new C1643m(interfaceC1615I, 1, 1, 1), J2.a.t(0, i5, 7)).l();
    }
}
