package G;

import java.util.ArrayList;
import java.util.List;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* loaded from: classes.dex */
public final class K implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public static final K f2536a = new Object();

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        Integer num = 0;
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(((InterfaceC1615I) list.get(i5)).b(j5));
        }
        int size2 = arrayList.size();
        Integer num2 = num;
        for (int i6 = 0; i6 < size2; i6++) {
            num2 = Integer.valueOf(Math.max(num2.intValue(), ((AbstractC1624S) arrayList.get(i6)).f16034n));
        }
        int intValue = num2.intValue();
        int size3 = arrayList.size();
        for (int i7 = 0; i7 < size3; i7++) {
            num = Integer.valueOf(Math.max(num.intValue(), ((AbstractC1624S) arrayList.get(i7)).f16035o));
        }
        return interfaceC1618L.l(intValue, num.intValue(), C1315w.f13648n, new J(0, arrayList));
    }
}
