package o;

import java.util.ArrayList;
import java.util.List;
import p3.AbstractC1307o;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;

/* renamed from: o.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1202p implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final C1208v f12945a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12946b;

    public C1202p(C1208v c1208v) {
        this.f12945a = c1208v;
    }

    @Override // w0.InterfaceC1616J
    public final int a(InterfaceC1647q interfaceC1647q, List list, int i5) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC1615I) list.get(0)).c(i5));
            int V4 = AbstractC1307o.V(list);
            int i6 = 1;
            if (1 <= V4) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC1615I) list.get(i6)).c(i5));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i6 == V4) {
                        break;
                    }
                    i6++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // w0.InterfaceC1616J
    public final InterfaceC1617K b(InterfaceC1618L interfaceC1618L, List list, long j5) {
        Object obj;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.add(((InterfaceC1615I) list.get(i5)).b(j5));
        }
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int i6 = ((AbstractC1624S) obj).f16034n;
            int V4 = AbstractC1307o.V(arrayList);
            if (1 <= V4) {
                int i7 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i7);
                    int i8 = ((AbstractC1624S) obj3).f16034n;
                    if (i6 < i8) {
                        obj = obj3;
                        i6 = i8;
                    }
                    if (i7 == V4) {
                        break;
                    }
                    i7++;
                }
            }
        }
        AbstractC1624S abstractC1624S = (AbstractC1624S) obj;
        int i9 = abstractC1624S != null ? abstractC1624S.f16034n : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i10 = ((AbstractC1624S) obj2).f16035o;
            int V5 = AbstractC1307o.V(arrayList);
            if (1 <= V5) {
                int i11 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i11);
                    int i12 = ((AbstractC1624S) obj4).f16035o;
                    if (i10 < i12) {
                        obj2 = obj4;
                        i10 = i12;
                    }
                    if (i11 == V5) {
                        break;
                    }
                    i11++;
                }
            }
        }
        AbstractC1624S abstractC1624S2 = (AbstractC1624S) obj2;
        int i13 = abstractC1624S2 != null ? abstractC1624S2.f16035o : 0;
        boolean x4 = interfaceC1618L.x();
        C1208v c1208v = this.f12945a;
        if (x4) {
            this.f12946b = true;
            c1208v.f12969a.setValue(new T0.j(q0.c.d(i9, i13)));
        } else if (!this.f12946b) {
            c1208v.f12969a.setValue(new T0.j(q0.c.d(i9, i13)));
        }
        return interfaceC1618L.l(i9, i13, C1315w.f13648n, new G.J(24, arrayList));
    }

    @Override // w0.InterfaceC1616J
    public final int d(InterfaceC1647q interfaceC1647q, List list, int i5) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC1615I) list.get(0)).e0(i5));
            int V4 = AbstractC1307o.V(list);
            int i6 = 1;
            if (1 <= V4) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC1615I) list.get(i6)).e0(i5));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i6 == V4) {
                        break;
                    }
                    i6++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // w0.InterfaceC1616J
    public final int g(InterfaceC1647q interfaceC1647q, List list, int i5) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC1615I) list.get(0)).a0(i5));
            int V4 = AbstractC1307o.V(list);
            int i6 = 1;
            if (1 <= V4) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC1615I) list.get(i6)).a0(i5));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i6 == V4) {
                        break;
                    }
                    i6++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }

    @Override // w0.InterfaceC1616J
    public final int h(InterfaceC1647q interfaceC1647q, List list, int i5) {
        Integer valueOf;
        if (list.isEmpty()) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(((InterfaceC1615I) list.get(0)).g0(i5));
            int V4 = AbstractC1307o.V(list);
            int i6 = 1;
            if (1 <= V4) {
                while (true) {
                    Integer valueOf2 = Integer.valueOf(((InterfaceC1615I) list.get(i6)).g0(i5));
                    if (valueOf2.compareTo(valueOf) > 0) {
                        valueOf = valueOf2;
                    }
                    if (i6 == V4) {
                        break;
                    }
                    i6++;
                }
            }
        }
        if (valueOf != null) {
            return valueOf.intValue();
        }
        return 0;
    }
}
