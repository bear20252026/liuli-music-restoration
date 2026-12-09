package o;

import java.util.List;
import java.util.NoSuchElementException;
import p3.AbstractC1307o;
import p3.C1315w;
import w0.AbstractC1624S;
import w0.InterfaceC1615I;
import w0.InterfaceC1616J;
import w0.InterfaceC1617K;
import w0.InterfaceC1618L;
import w0.InterfaceC1647q;

/* renamed from: o.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1196j implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final C1201o f12933a;

    public C1196j(C1201o c1201o) {
        this.f12933a = c1201o;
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
        AbstractC1624S abstractC1624S;
        AbstractC1624S abstractC1624S2;
        int i5;
        int i6;
        int i7;
        int size = list.size();
        AbstractC1624S[] abstractC1624SArr = new AbstractC1624S[size];
        int size2 = list.size();
        long j6 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            abstractC1624S = null;
            if (i9 >= size2) {
                break;
            }
            InterfaceC1615I interfaceC1615I = (InterfaceC1615I) list.get(i9);
            Object h5 = interfaceC1615I.h();
            C1198l c1198l = h5 instanceof C1198l ? (C1198l) h5 : null;
            if (c1198l != null && ((Boolean) c1198l.f12934b.getValue()).booleanValue()) {
                AbstractC1624S b5 = interfaceC1615I.b(j5);
                long d5 = q0.c.d(b5.f16034n, b5.f16035o);
                abstractC1624SArr[i9] = b5;
                j6 = d5;
            }
            i9++;
        }
        int size3 = list.size();
        for (int i10 = 0; i10 < size3; i10++) {
            InterfaceC1615I interfaceC1615I2 = (InterfaceC1615I) list.get(i10);
            if (abstractC1624SArr[i10] == null) {
                abstractC1624SArr[i10] = interfaceC1615I2.b(j5);
            }
        }
        if (interfaceC1618L.x()) {
            i6 = (int) (j6 >> 32);
        } else {
            if (size == 0) {
                abstractC1624S2 = null;
            } else {
                abstractC1624S2 = abstractC1624SArr[0];
                int i11 = size - 1;
                if (i11 != 0) {
                    int i12 = abstractC1624S2 != null ? abstractC1624S2.f16034n : 0;
                    H3.b bVar = new H3.b(1, i11, 1);
                    int i13 = bVar.f3026p;
                    int i14 = bVar.f3025o;
                    boolean z4 = i13 <= 0 ? 1 >= i14 : 1 <= i14;
                    int i15 = z4 ? 1 : i14;
                    while (z4) {
                        if (i15 != i14) {
                            i5 = i15 + i13;
                            z4 = z4;
                        } else {
                            if (!z4) {
                                throw new NoSuchElementException();
                            }
                            z4 = false;
                            i5 = i15;
                        }
                        AbstractC1624S abstractC1624S3 = abstractC1624SArr[i15];
                        int i16 = abstractC1624S3 != null ? abstractC1624S3.f16034n : 0;
                        if (i12 < i16) {
                            abstractC1624S2 = abstractC1624S3;
                            i15 = i5;
                            i12 = i16;
                        } else {
                            i15 = i5;
                        }
                    }
                }
            }
            i6 = abstractC1624S2 != null ? abstractC1624S2.f16034n : 0;
        }
        if (interfaceC1618L.x()) {
            i8 = (int) (4294967295L & j6);
        } else {
            if (size != 0) {
                abstractC1624S = abstractC1624SArr[0];
                int i17 = size - 1;
                if (i17 != 0) {
                    int i18 = abstractC1624S != null ? abstractC1624S.f16035o : 0;
                    H3.b bVar2 = new H3.b(1, i17, 1);
                    int i19 = bVar2.f3026p;
                    int i20 = bVar2.f3025o;
                    boolean z5 = i19 <= 0 ? 1 >= i20 : 1 <= i20;
                    int i21 = z5 ? 1 : i20;
                    while (z5) {
                        if (i21 != i20) {
                            i7 = i21 + i19;
                            z5 = z5;
                        } else {
                            if (!z5) {
                                throw new NoSuchElementException();
                            }
                            z5 = false;
                            i7 = i21;
                        }
                        AbstractC1624S abstractC1624S4 = abstractC1624SArr[i21];
                        int i22 = abstractC1624S4 != null ? abstractC1624S4.f16035o : 0;
                        i21 = i7;
                        if (i18 < i22) {
                            abstractC1624S = abstractC1624S4;
                            i18 = i22;
                        }
                    }
                }
            }
            if (abstractC1624S != null) {
                i8 = abstractC1624S.f16035o;
            }
        }
        if (!interfaceC1618L.x()) {
            this.f12933a.f12943c.setValue(new T0.j(q0.c.d(i6, i8)));
        }
        return interfaceC1618L.l(i6, i8, C1315w.f13648n, new C1195i(abstractC1624SArr, this, i6, i8));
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
