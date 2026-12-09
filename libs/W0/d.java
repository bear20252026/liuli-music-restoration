package W0;

import C.P0;
import G.J;
import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1307o;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;

/* loaded from: classes.dex */
public final class d implements InterfaceC1616J {

    /* renamed from: b, reason: collision with root package name */
    public static final d f7563b = new d(0);

    /* renamed from: c, reason: collision with root package name */
    public static final d f7564c = new d(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7565a;

    public /* synthetic */ d(int i5) {
        this.f7565a = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        Object obj;
        int i5;
        switch (this.f7565a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList.add(((InterfaceC1615I) list.get(i6)).b(j5));
                }
                int i7 = 1;
                AbstractC1624S abstractC1624S = null;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    obj = arrayList.get(0);
                    int i8 = ((AbstractC1624S) obj).f16034n;
                    int V4 = AbstractC1307o.V(arrayList);
                    if (1 <= V4) {
                        int i9 = 1;
                        while (true) {
                            Object obj2 = arrayList.get(i9);
                            int i10 = ((AbstractC1624S) obj2).f16034n;
                            if (i8 < i10) {
                                obj = obj2;
                                i8 = i10;
                            }
                            if (i9 != V4) {
                                i9++;
                            }
                        }
                    }
                }
                AbstractC1624S abstractC1624S2 = (AbstractC1624S) obj;
                int j6 = abstractC1624S2 != null ? abstractC1624S2.f16034n : T0.a.j(j5);
                if (!arrayList.isEmpty()) {
                    ?? r22 = arrayList.get(0);
                    int i11 = ((AbstractC1624S) r22).f16035o;
                    int V5 = AbstractC1307o.V(arrayList);
                    boolean z4 = r22;
                    if (1 <= V5) {
                        while (true) {
                            Object obj3 = arrayList.get(i7);
                            int i12 = ((AbstractC1624S) obj3).f16035o;
                            r22 = z4;
                            if (i11 < i12) {
                                r22 = obj3;
                                i11 = i12;
                            }
                            if (i7 != V5) {
                                i7++;
                                z4 = r22;
                            }
                        }
                    }
                    abstractC1624S = r22;
                }
                AbstractC1624S abstractC1624S3 = abstractC1624S;
                return interfaceC1618L.l(j6, abstractC1624S3 != null ? abstractC1624S3.f16035o : T0.a.i(j5), C1315w.f13648n, new J(1, arrayList));
            default:
                int size2 = list.size();
                C1315w c1315w = C1315w.f13648n;
                int i13 = 0;
                if (size2 == 0) {
                    return interfaceC1618L.l(0, 0, c1315w, b.f7556t);
                }
                if (size2 == 1) {
                    AbstractC1624S b5 = ((InterfaceC1615I) list.get(0)).b(j5);
                    return interfaceC1618L.l(b5.f16034n, b5.f16035o, c1315w, new P0(b5, 3));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    arrayList2.add(((InterfaceC1615I) list.get(i14)).b(j5));
                }
                int V6 = AbstractC1307o.V(arrayList2);
                if (V6 >= 0) {
                    int i15 = 0;
                    i5 = 0;
                    while (true) {
                        AbstractC1624S abstractC1624S4 = (AbstractC1624S) arrayList2.get(i13);
                        i15 = Math.max(i15, abstractC1624S4.f16034n);
                        i5 = Math.max(i5, abstractC1624S4.f16035o);
                        if (i13 != V6) {
                            i13++;
                        } else {
                            i13 = i15;
                        }
                    }
                } else {
                    i5 = 0;
                }
                return interfaceC1618L.l(i13, i5, c1315w, new J(2, arrayList2));
        }
    }
}
