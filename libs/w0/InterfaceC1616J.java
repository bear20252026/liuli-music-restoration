package w0;

import java.util.ArrayList;
import java.util.List;

/* renamed from: w0.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1616J {
    default int a(InterfaceC1647q interfaceC1647q, List list, int i5) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            int i7 = 2;
            arrayList.add(new C1643m((InterfaceC1615I) list.get(i6), i7, i7, 0));
        }
        return b(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), arrayList, J2.a.t(i5, 0, 13)).d();
    }

    InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5);

    default int d(InterfaceC1647q interfaceC1647q, List list, int i5) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new C1643m((InterfaceC1615I) list.get(i6), 2, 1, 0));
        }
        return b(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), arrayList, J2.a.t(0, i5, 7)).l();
    }

    default int g(InterfaceC1647q interfaceC1647q, List list, int i5) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            int i7 = 1;
            arrayList.add(new C1643m((InterfaceC1615I) list.get(i6), i7, i7, 0));
        }
        return b(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), arrayList, J2.a.t(0, i5, 7)).l();
    }

    default int h(InterfaceC1647q interfaceC1647q, List list, int i5) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new C1643m((InterfaceC1615I) list.get(i6), 1, 2, 0));
        }
        return b(new C1649s(interfaceC1647q, interfaceC1647q.getLayoutDirection()), arrayList, J2.a.t(i5, 0, 13)).d();
    }
}
