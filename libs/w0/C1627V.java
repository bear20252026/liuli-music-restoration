package w0;

import C.P0;
import java.util.ArrayList;
import java.util.List;
import p3.C1315w;

/* renamed from: w0.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1627V extends y0.B {

    /* renamed from: b, reason: collision with root package name */
    public static final C1627V f16044b = new y0.B("Undefined intrinsics block and it is required");

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        boolean isEmpty = list.isEmpty();
        C1315w c1315w = C1315w.f13648n;
        if (isEmpty) {
            return interfaceC1618L.l(T0.a.j(j5), T0.a.i(j5), c1315w, C1625T.f16040q);
        }
        if (list.size() == 1) {
            AbstractC1624S b5 = ((InterfaceC1615I) list.get(0)).b(j5);
            return interfaceC1618L.l(J2.a.N(j5, b5.f16034n), J2.a.M(j5, b5.f16035o), c1315w, new P0(b5, 13));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(((InterfaceC1615I) list.get(i5)).b(j5));
        }
        int size2 = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size2; i8++) {
            AbstractC1624S abstractC1624S = (AbstractC1624S) arrayList.get(i8);
            i6 = Math.max(abstractC1624S.f16034n, i6);
            i7 = Math.max(abstractC1624S.f16035o, i7);
        }
        return interfaceC1618L.l(J2.a.N(j5, i6), J2.a.M(j5, i7), c1315w, new G.J(25, arrayList));
    }
}
